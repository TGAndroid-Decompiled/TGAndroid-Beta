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
public final class up9 extends xo9 {
    public final aq9 Z;
    public final aq9[] a0;
    public int b0;
    public LinearGradient c0;
    public final Matrix d0;
    public final Paint e0;

    public up9(bq9 bq9Var, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(bq9Var, rect, i);
        this.d0 = new Matrix();
        this.e0 = new Paint(1);
        aq9 aq9Var = new aq9(bq9Var, spannableStringBuilder, this.c);
        this.Z = aq9Var;
        this.a0 = r2;
        aq9[] aq9VarArr = {aq9Var};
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
    public final qrb[] M() {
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
        aq9 aq9Var = this.Z;
        int i = aq9Var.f;
        bq9 bq9Var = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, bq9Var.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        aq9Var.d(canvas, aq9Var.T);
        if (bq9Var.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, aq9Var.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, bq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        aq9 aq9Var = this.Z;
        int i3 = aq9Var.f;
        bq9 bq9Var = this.a;
        int i4 = bq9Var.C;
        TextPaint textPaint = bq9Var.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            aq9Var.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (bq9Var.D()) {
            i2 = etb.Yc;
        } else {
            i2 = etb.Xc;
        }
        textPaint.linkColor = etb.v0(i2, bq9Var.D);
        gm7.b(canvas, aq9Var.b, i, f, new wc8(this, this.Y, (byte) 24));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.d0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.c0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, bq9Var.C, J(), this.e0);
        canvas.restore();
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        aq9 aq9Var = this.Z;
        if (j0 == 0) {
            return aq9Var.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = aq9Var.t(motionEvent);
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
            aq9 aq9Var = this.Z;
            aq9Var.c = (i + j0) - aq9Var.f;
        }
    }

    public final int j0() {
        bq9 bq9Var = this.a;
        if (!bq9Var.H()) {
            return 0;
        }
        int M = (bq9Var.C + bq9Var.T) - gl.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.Z.r();
    }

    public final void k0() {
        int i;
        bq9 bq9Var = this.a;
        if (bq9Var.D()) {
            i = etb.Wc;
        } else {
            i = etb.Vc;
        }
        int v0 = etb.v0(i, bq9Var.D);
        if (this.c0 != null && this.b0 == v0) {
            return;
        }
        this.b0 = v0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{etb.p1(0.7f, v0), etb.p1(0.25f, v0), etb.p1(0.7f, v0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.c0 = linearGradient;
        Paint paint = this.e0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void m(SpannableStringBuilder spannableStringBuilder) {
        xo9.n(spannableStringBuilder, this.Z, this.a0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, po9 po9Var) {
        aq9 aq9Var = this.Z;
        if (aq9Var.o(characterStyle, po9Var)) {
            Rect rect = this.b;
            po9Var.e = (j0() + rect.left) - aq9Var.f;
            po9Var.f = i + rect.top;
            return true;
        }
        return false;
    }
}
