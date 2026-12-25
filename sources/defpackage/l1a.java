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
public final class l1a extends o0a {
    public final r1a c0;
    public final r1a[] d0;
    public int e0;
    public LinearGradient f0;
    public final Matrix g0;
    public final Paint h0;

    public l1a(s1a s1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(s1aVar, rect, i);
        this.g0 = new Matrix();
        this.h0 = new Paint(1);
        r1a r1aVar = new r1a(s1aVar, spannableStringBuilder, this.c);
        this.c0 = r1aVar;
        this.d0 = r2;
        r1a[] r1aVarArr = {r1aVar};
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
    public final p5c[] M() {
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
        r1a r1aVar = this.c0;
        int i = r1aVar.f;
        s1a s1aVar = this.a;
        canvas.saveLayerAlpha(0.0f, 0.0f, s1aVar.C, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            r1aVar.c = (this.b.left + j0) - i;
            canvas.save();
            canvas.translate(j0, 0.0f);
        }
        r1aVar.d(canvas, r1aVar.W);
        if (s1aVar.E()) {
            canvas.save();
            canvas.translate(-i, 0.0f);
            co.drawAnimatedEmojis(canvas, r1aVar.b, r1aVar.I, 0.0f, r1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f);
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
        canvas.drawRect(0.0f, 0.0f, s1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void Y(Canvas canvas, int i, float f) {
        int i2;
        r1a r1aVar = this.c0;
        int i3 = r1aVar.f;
        s1a s1aVar = this.a;
        int i4 = s1aVar.C;
        TextPaint textPaint = s1aVar.w;
        canvas.saveLayerAlpha(0.0f, 0.0f, i4, J(), 255, 31);
        int j0 = j0();
        if (j0 != 0) {
            r1aVar.c = (this.b.left + j0) - i3;
        }
        canvas.save();
        canvas.translate(j0 - i3, 0.0f);
        int color = textPaint.getColor();
        textPaint.setColor(-1);
        if (s1aVar.D()) {
            i2 = d7c.Sc;
        } else {
            i2 = d7c.Rc;
        }
        textPaint.linkColor = d7c.u0(i2, s1aVar.D);
        bw7.b(canvas, r1aVar.b, i, f, new nk8(this, this.b0, (byte) 27));
        canvas.restore();
        textPaint.setColor(color);
        k0();
        Matrix matrix = this.g0;
        matrix.reset();
        matrix.postTranslate((((float) (System.currentTimeMillis() % 2000)) / 2000.0f) * this.c, 0.0f);
        this.f0.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, s1aVar.C, J(), this.h0);
        canvas.restore();
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        r1a r1aVar = this.c0;
        if (j0 == 0) {
            return r1aVar.t(motionEvent);
        }
        motionEvent.offsetLocation(-j0, 0.0f);
        boolean t = r1aVar.t(motionEvent);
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
            r1a r1aVar = this.c0;
            r1aVar.c = (i + j0) - r1aVar.f;
        }
    }

    public final int j0() {
        s1a s1aVar = this.a;
        if (!s1aVar.H()) {
            return 0;
        }
        int M = (s1aVar.C + s1aVar.T) - cn.M(14.0f);
        Rect rect = this.b;
        return ((M - rect.right) - rect.left) - this.c0.r();
    }

    public final void k0() {
        int i;
        s1a s1aVar = this.a;
        if (s1aVar.D()) {
            i = d7c.Qc;
        } else {
            i = d7c.Pc;
        }
        int u0 = d7c.u0(i, s1aVar.D);
        if (this.f0 != null && this.e0 == u0) {
            return;
        }
        this.e0 = u0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.c, 0.0f, new int[]{d7c.q1(0.7f, u0), d7c.q1(0.25f, u0), d7c.q1(0.7f, u0)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.REPEAT);
        this.f0 = linearGradient;
        Paint paint = this.h0;
        paint.setShader(linearGradient);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        o0a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override
    public final boolean t(Canvas canvas, ColorFilter colorFilter) {
        return false;
    }

    @Override
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        r1a r1aVar = this.c0;
        if (r1aVar.o(characterStyle, g0aVar)) {
            Rect rect = this.b;
            g0aVar.e = (j0() + rect.left) - r1aVar.f;
            g0aVar.f = i + rect.top;
            return true;
        }
        return false;
    }
}
