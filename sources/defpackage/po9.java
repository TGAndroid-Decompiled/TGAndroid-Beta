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
public final class po9 extends sn9 {
    public final vo9 Z;
    public final vo9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public po9(wo9 wo9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(wo9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        vo9 vo9Var = new vo9(wo9Var, spannableStringBuilder, this.c);
        this.Z = vo9Var;
        this.a0 = r2;
        vo9[] vo9VarArr = {vo9Var};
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
    public final iqb[] N() {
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
        vo9 vo9Var = this.Z;
        int i = vo9Var.f;
        wo9 wo9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, wo9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        vo9Var.d(canvas, vo9Var.T);
        if (wo9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, vo9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, wo9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        vo9 vo9Var = this.Z;
        int i3 = vo9Var.f;
        wo9 wo9Var = this.a;
        int i4 = wo9Var.C;
        TextPaint textPaint = wo9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            vo9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (wo9Var.D()) {
            i2 = xrb.Yc;
        } else {
            i2 = xrb.Xc;
        }
        textPaint.linkColor = xrb.v0(i2, wo9Var.D);
        gl7.b(canvas, vo9Var.b, i, f, new rb8(this, this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, wo9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        vo9 vo9Var = this.Z;
        if (j0 == 0) {
            return vo9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = vo9Var.t(motionEvent);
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
            vo9 vo9Var = this.Z;
            vo9Var.c = (i + j0) - vo9Var.f;
        }
    }

    public final int j0() {
        wo9 wo9Var = this.a;
        if (!wo9Var.H()) {
            return 0;
        }
        int M = (wo9Var.C + wo9Var.T) - hl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        wo9 wo9Var = this.a;
        if (wo9Var.D()) {
            i = xrb.Wc;
        } else {
            i = xrb.Vc;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        if (this.c0 != null && this.b0 == v0) {
            return;
        }
        this.b0 = v0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{xrb.p1(0.7f, v0), xrb.p1(0.25f, v0), xrb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        sn9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        vo9 vo9Var = this.Z;
        if (vo9Var.o(characterStyle, kn9Var)) {
            Rect rect = this.b;
            kn9Var.e = (j0() + rect.left) - vo9Var.f;
            kn9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
