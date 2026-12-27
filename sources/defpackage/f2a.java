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
public final class f2a extends i1a {
    public final l2a c0;
    public final l2a[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public f2a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(m2aVar, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        l2a l2aVar = new l2a(m2aVar, spannableStringBuilder, this.c);
        this.c0 = l2aVar;
        this.d0 = r2;
        l2a[] l2aVarArr = {l2aVar};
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
    public final aqd[] M() {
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
        l2a l2aVar = this.c0;
        int i = l2aVar.f;
        m2a m2aVar = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, m2aVar.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            l2aVar.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        l2aVar.d(canvas, l2aVar.W);
        if (m2aVar.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            ao.drawAnimatedEmojis(canvas, l2aVar.b, l2aVar.I, 0.0f, l2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, m2aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        l2a l2aVar = this.c0;
        int i3 = l2aVar.f;
        m2a m2aVar = this.a;
        int i4 = m2aVar.C;
        TextPaint textPaint = m2aVar.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            l2aVar.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (m2aVar.D()) {
            i2 = ord.Sc;
        } else {
            i2 = ord.Rc;
        }
        textPaint.linkColor = ord.u0(i2, m2aVar.D);
        lw7.b(canvas, l2aVar.b, i, f, new il8(this, this.b0, (byte) 28));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, m2aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        l2a l2aVar = this.c0;
        if (j0 == 0) {
            return l2aVar.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = l2aVar.t(motionEvent);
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
            l2a l2aVar = this.c0;
            l2aVar.c = (i + j0) - l2aVar.f;
        }
    }

    public final int j0() {
        m2a m2aVar = this.a;
        if (!m2aVar.H()) {
            return 0;
        }
        int M = (m2aVar.C + m2aVar.T) - an.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        int i;
        m2a m2aVar = this.a;
        if (m2aVar.D()) {
            i = ord.Qc;
        } else {
            i = ord.Pc;
        }
        int u0 = ord.u0(i, m2aVar.D);
        if (this.f0 != null && this.e0 == u0) {
            return;
        }
        this.e0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{ord.q1(0.7f, u0), ord.q1(0.25f, u0), ord.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.f0 = linearGradient;
        Paint paint = this.h0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        l2a l2aVar = this.c0;
        if (l2aVar.o(characterStyle, a1aVar)) {
            Rect rect = this.b;
            a1aVar.e = (j0() + rect.left) - l2aVar.f;
            a1aVar.f = i + rect.top;
            return true;
        }
        return false;
    }
}
