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
public final class kq9 extends np9 {
    public final qq9 Z;
    public final qq9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public kq9(rq9 rq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(rq9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        qq9 qq9Var = new qq9(rq9Var, spannableStringBuilder, this.c);
        this.Z = qq9Var;
        this.a0 = r2;
        qq9[] qq9VarArr = {qq9Var};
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
    public final jsb[] M() {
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
        qq9 qq9Var = this.Z;
        int i = qq9Var.f;
        rq9 rq9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, rq9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            qq9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        qq9Var.d(canvas, qq9Var.T);
        if (rq9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            pm.drawAnimatedEmojis(canvas, qq9Var.b, qq9Var.F, 0.0f, qq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, rq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        qq9 qq9Var = this.Z;
        int i3 = qq9Var.f;
        rq9 rq9Var = this.a;
        int i4 = rq9Var.C;
        TextPaint textPaint = rq9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            qq9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (rq9Var.D()) {
            i2 = wtb.Yc;
        } else {
            i2 = wtb.Xc;
        }
        textPaint.linkColor = wtb.v0(i2, rq9Var.D);
        wm7.b(canvas, qq9Var.b, i, f, new md8(this, this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, rq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        qq9 qq9Var = this.Z;
        if (j0 == 0) {
            return qq9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = qq9Var.t(motionEvent);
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
            qq9 qq9Var = this.Z;
            qq9Var.c = (i + j0) - qq9Var.f;
        }
    }

    public final int j0() {
        rq9 rq9Var = this.a;
        if (!rq9Var.H()) {
            return 0;
        }
        int M = (rq9Var.C + rq9Var.T) - pl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        rq9 rq9Var = this.a;
        if (rq9Var.D()) {
            i = wtb.Wc;
        } else {
            i = wtb.Vc;
        }
        int v0 = wtb.v0(i, rq9Var.D);
        if (this.c0 != null && this.b0 == v0) {
            return;
        }
        this.b0 = v0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{wtb.p1(0.7f, v0), wtb.p1(0.25f, v0), wtb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        np9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, fp9 fp9Var) {
        qq9 qq9Var = this.Z;
        if (qq9Var.o(characterStyle, fp9Var)) {
            Rect rect = this.b;
            fp9Var.e = (j0() + rect.left) - qq9Var.f;
            fp9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
