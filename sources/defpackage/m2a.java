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
public final class m2a extends p1a {
    public final s2a c0;
    public final s2a[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public m2a(t2a t2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(t2aVar, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        s2a s2aVar = new s2a(t2aVar, spannableStringBuilder, this.c);
        this.c0 = s2aVar;
        this.d0 = r2;
        s2a[] s2aVarArr = {s2aVar};
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + rect.bottom;
    }

    @Override
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override
    public final w6c[] M() {
        return this.d0;
    }

    @Override
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override
    public final void X(Canvas canvas) {
        s2a s2aVar = this.c0;
        int i = s2aVar.f;
        t2a t2aVar = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, t2aVar.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            s2aVar.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        s2aVar.d(canvas, s2aVar.W);
        if (t2aVar.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, s2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        if (j0 != 0) {
            canvas.restore();
        }
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, t2aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        s2a s2aVar = this.c0;
        int i3 = s2aVar.f;
        t2a t2aVar = this.a;
        int i4 = t2aVar.C;
        TextPaint textPaint = t2aVar.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            s2aVar.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (t2aVar.D()) {
            i2 = l8c.Sc;
        } else {
            i2 = l8c.Rc;
        }
        textPaint.linkColor = l8c.u0(i2, t2aVar.D);
        pw7.b(canvas, s2aVar.b, i, f, new ol8(this, this.b0, (byte) 27));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, t2aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        s2a s2aVar = this.c0;
        if (j0 == 0) {
            return s2aVar.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = s2aVar.t(motionEvent);
        motionEvent.offsetLocation(j0, 0.0f);
        return t;
    }

    @Override
    public final Layout a() {
        return this.c0.b;
    }

    @Override
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2, i3);
        int j0 = j0();
        if (j0 != 0) {
            s2a s2aVar = this.c0;
            s2aVar.c = (i + j0) - s2aVar.f;
        }
    }

    public final int j0() {
        t2a t2aVar = this.a;
        if (!t2aVar.H()) {
            return 0;
        }
        int M = (t2aVar.C + t2aVar.T) - cn.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        int i;
        t2a t2aVar = this.a;
        if (t2aVar.D()) {
            i = l8c.Qc;
        } else {
            i = l8c.Pc;
        }
        int u0 = l8c.u0(i, t2aVar.D);
        if (this.f0 != null && this.e0 == u0) {
            return;
        }
        this.e0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{l8c.q1(0.7f, u0), l8c.q1(0.25f, u0), l8c.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.f0 = linearGradient;
        Paint paint = this.h0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        p1a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        s2a s2aVar = this.c0;
        if (s2aVar.o(characterStyle, h1aVar)) {
            Rect rect = this.b;
            h1aVar.e = (j0() + rect.left) - s2aVar.f;
            h1aVar.f = i + rect.top;
            return true;
        }
        return false;
    }
}
