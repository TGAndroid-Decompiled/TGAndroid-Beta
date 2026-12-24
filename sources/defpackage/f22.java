package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class f22 extends View {
    public vj9 H;
    public final float[] I;
    public boolean J;
    public ValueAnimator K;
    public long L;
    public final Paint M;
    public long N;
    public final ChatActivityEnterView O;
    public float a;
    public boolean b;
    public boolean c;
    public final vj9 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    public f22(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.O = chatActivityEnterView;
        this.h = -1L;
        this.I = new float[3];
        this.L = -1L;
        this.M = new Paint(1);
        vj9 vj9Var = new vj9(2131623975, cn.M(28.0f), cn.M(28.0f), false, null);
        this.d = vj9Var;
        vj9Var.q0 = true;
        h();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.N = SystemClock.uptimeMillis();
        vj9 vj9Var = this.d;
        vj9Var.P(true, 0.0f);
        if (this.b) {
            vj9Var.start();
        }
    }

    public final void c() {
        f();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 900.0f);
        this.K = ofFloat;
        ofFloat.setDuration(900L);
        this.K.setInterpolator(new LinearInterpolator());
        this.K.addUpdateListener(new cv1(this, (byte) 1));
        this.K.start();
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = this.O;
        chatActivityEnterView.o4.setColor(chatActivityEnterView.M0(l8c.Uf));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.L = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        invalidate();
    }

    public final void e(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        if (z) {
            i();
        }
        invalidate();
    }

    public final void f() {
        float f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!this.c && !this.e) {
            if (this.f) {
                f = this.a;
            } else {
                long j = this.L;
                if (j < 0) {
                    j = uptimeMillis;
                }
                f = a(uptimeMillis - j);
            }
        } else {
            f = 1.0f;
        }
        this.s = cn.V1(0.85f, 1.0f, f) * cn.M(5.0f);
        this.n = true;
        if (this.J) {
            uptimeMillis -= 240;
        }
        this.r = uptimeMillis;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        this.c = false;
        this.d.stop();
        i().P(true, 0.0f);
        invalidate();
    }

    public final float g() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return xyb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void h() {
        int i = l8c.Uf;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.O;
        int M0 = chatActivityEnterView.M0(i);
        int M02 = chatActivityEnterView.M0(l8c.De);
        int M03 = chatActivityEnterView.M0(l8c.Pf);
        chatActivityEnterView.o4.setColor(M0);
        vj9 vj9Var = this.d;
        vj9Var.d0 = true;
        vj9Var.M(M03, "Cup Red");
        vj9Var.M(M03, "Box Red");
        vj9Var.M(M03, "Cup Grey");
        vj9Var.M(M03, "Box Grey");
        vj9Var.M(M03, "Box_Grey 2");
        vj9Var.M(M03, "Line 1");
        vj9Var.M(M03, "Line 2");
        vj9Var.M(M03, "Line 3");
        vj9Var.M(M02, "Line 1 Dup");
        vj9Var.M(M02, "Line 2 Dup");
        vj9Var.M(M02, "Line 3 Dup");
        vj9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        vj9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final vj9 i() {
        if (this.H == null) {
            vj9 vj9Var = new vj9(2131623977, cn.M(28.0f), cn.M(28.0f), false, null);
            this.H = vj9Var;
            vj9Var.F(true);
            this.H.q0 = false;
            int i = l8c.Pf;
            float f = ChatActivityEnterView.s9;
            int M0 = this.O.M0(i);
            vj9 vj9Var2 = this.H;
            vj9Var2.d0 = true;
            vj9Var2.M(M0, "Cup Grey");
            this.H.M(M0, "Box_Grey 2");
            this.H.M(M0, "Box Grey");
            this.H.j();
            this.H.N(this);
            this.H.P(true, 0.0f);
        }
        return this.H;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        vj9 vj9Var = this.d;
        if (z) {
            vj9Var.start();
        }
        vj9Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        vj9 vj9Var = this.d;
        vj9Var.stop();
        vj9Var.N(null);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f22.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
