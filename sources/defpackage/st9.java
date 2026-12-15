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
public final class st9 extends vs9 {
    public final yt9 Z;
    public final yt9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public st9(zt9 zt9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(zt9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        yt9 yt9Var = new yt9(zt9Var, spannableStringBuilder, this.c);
        this.Z = yt9Var;
        this.a0 = r2;
        yt9[] yt9VarArr = {yt9Var};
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
    public final iwb[] M() {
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
        yt9 yt9Var = this.Z;
        int i = yt9Var.f;
        zt9 zt9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, zt9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            yt9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        yt9Var.d(canvas, yt9Var.T);
        if (zt9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            bn.drawAnimatedEmojis(canvas, yt9Var.b, yt9Var.F, 0.0f, yt9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, zt9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        yt9 yt9Var = this.Z;
        int i3 = yt9Var.f;
        zt9 zt9Var = this.a;
        int i4 = zt9Var.C;
        TextPaint textPaint = zt9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            yt9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (zt9Var.D()) {
            i2 = vxb.Sc;
        } else {
            i2 = vxb.Rc;
        }
        textPaint.linkColor = vxb.u0(i2, zt9Var.D);
        dp7.b(canvas, yt9Var.b, i, f, new me8(this, this.Y, (byte) 25));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, zt9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        yt9 yt9Var = this.Z;
        if (j0 == 0) {
            return yt9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = yt9Var.t(motionEvent);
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
            yt9 yt9Var = this.Z;
            yt9Var.c = (i + j0) - yt9Var.f;
        }
    }

    public final int j0() {
        zt9 zt9Var = this.a;
        if (!zt9Var.H()) {
            return 0;
        }
        int M = (zt9Var.C + zt9Var.T) - bm.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        zt9 zt9Var = this.a;
        if (zt9Var.D()) {
            i = vxb.Qc;
        } else {
            i = vxb.Pc;
        }
        int u0 = vxb.u0(i, zt9Var.D);
        if (this.c0 != null && this.b0 == u0) {
            return;
        }
        this.b0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{vxb.p1(0.7f, u0), vxb.p1(0.25f, u0), vxb.p1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        vs9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, ns9 ns9Var) {
        yt9 yt9Var = this.Z;
        if (yt9Var.o(characterStyle, ns9Var)) {
            Rect rect = this.b;
            ns9Var.e = (j0() + rect.left) - yt9Var.f;
            ns9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
