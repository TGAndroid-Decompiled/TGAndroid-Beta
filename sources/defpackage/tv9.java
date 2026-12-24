package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
public final class tv9 extends wu9 {
    public final zv9 Z;
    public final zv9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public tv9(aw9 aw9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(aw9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        zv9 zv9Var = new zv9(aw9Var, spannableStringBuilder, this.c);
        this.Z = zv9Var;
        this.a0 = r2;
        zv9[] zv9VarArr = {zv9Var};
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return this.Z.b.getHeight() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.Z.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.Z.r() + rect.left + rect.right;
    }

    @Override
    public final azb[] M() {
        return this.a0;
    }

    @Override
    public final void U() {
        this.Z.k(this.Y);
    }

    @Override
    public final void W() {
        this.Z.h(this.Y);
    }

    @Override
    public final void X(Canvas canvas) {
        zv9 zv9Var = this.Z;
        int i = zv9Var.f;
        aw9 aw9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, aw9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        zv9Var.d(canvas, zv9Var.T);
        if (aw9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, zv9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, aw9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        zv9 zv9Var = this.Z;
        int i3 = zv9Var.f;
        aw9 aw9Var = this.a;
        int i4 = aw9Var.C;
        TextPaint textPaint = aw9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            zv9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (aw9Var.D()) {
            i2 = p0c.Sc;
        } else {
            i2 = p0c.Rc;
        }
        textPaint.linkColor = p0c.u0(i2, aw9Var.D);
        lq7.b(canvas, zv9Var.b, i, f, new if8(this, this.Y, (byte) 26));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, aw9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        zv9 zv9Var = this.Z;
        if (j0 == 0) {
            return zv9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = zv9Var.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override
    public final Layout a() {
        return this.Z.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            zv9 zv9Var = this.Z;
            zv9Var.c = (i + j0) - zv9Var.f;
        }
    }

    public final int j0() {
        aw9 aw9Var = this.a;
        if (!aw9Var.H()) {
            return 0;
        }
        int M = (aw9Var.C + aw9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        aw9 aw9Var = this.a;
        if (aw9Var.D()) {
            i = p0c.Qc;
        } else {
            i = p0c.Pc;
        }
        int u0 = p0c.u0(i, aw9Var.D);
        if (this.c0 != null && this.b0 == u0) {
            return;
        }
        this.b0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{p0c.p1(0.7f, u0), p0c.p1(0.25f, u0), p0c.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        wu9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ou9 ou9Var) {
        zv9 zv9Var = this.Z;
        if (zv9Var.o(characterStyle, ou9Var)) {
            Rect rect = this.b;
            ou9Var.e = (j0() + rect.left) - zv9Var.f;
            ou9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
