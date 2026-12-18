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
public final class i12 extends View {
    public bi9 H;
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
    public final bi9 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    public i12(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.O = chatActivityEnterView;
        this.h = -1L;
        this.I = new float[3];
        this.L = -1L;
        this.M = new Paint(1);
        bi9 bi9Var = new bi9(2131623975, cm.M(28.0f), cm.M(28.0f), false, null);
        this.d = bi9Var;
        bi9Var.q0 = true;
        h();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.N = SystemClock.uptimeMillis();
        bi9 bi9Var = this.d;
        bi9Var.P(true, 0.0f);
        if (this.b) {
            bi9Var.start();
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
        this.K.addUpdateListener(new h12(this, (byte) 0));
        this.K.start();
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = this.O;
        chatActivityEnterView.o4.setColor(chatActivityEnterView.L0(j6c.Uf));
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
        this.s = cm.U1(0.85f, 1.0f, f) * cm.M(5.0f);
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
        return cyb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void h() {
        int i = j6c.Uf;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.O;
        int L0 = chatActivityEnterView.L0(i);
        int L02 = chatActivityEnterView.L0(j6c.De);
        int L03 = chatActivityEnterView.L0(j6c.Pf);
        chatActivityEnterView.o4.setColor(L0);
        bi9 bi9Var = this.d;
        bi9Var.d0 = true;
        bi9Var.M(L03, "Cup Red");
        bi9Var.M(L03, "Box Red");
        bi9Var.M(L03, "Cup Grey");
        bi9Var.M(L03, "Box Grey");
        bi9Var.M(L03, "Box_Grey 2");
        bi9Var.M(L03, "Line 1");
        bi9Var.M(L03, "Line 2");
        bi9Var.M(L03, "Line 3");
        bi9Var.M(L02, "Line 1 Dup");
        bi9Var.M(L02, "Line 2 Dup");
        bi9Var.M(L02, "Line 3 Dup");
        bi9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        bi9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final bi9 i() {
        if (this.H == null) {
            bi9 bi9Var = new bi9(2131623977, cm.M(28.0f), cm.M(28.0f), false, null);
            this.H = bi9Var;
            bi9Var.F(true);
            this.H.q0 = false;
            int i = j6c.Pf;
            float f = ChatActivityEnterView.j9;
            int L0 = this.O.L0(i);
            bi9 bi9Var2 = this.H;
            bi9Var2.d0 = true;
            bi9Var2.M(L0, "Cup Grey");
            this.H.M(L0, "Box_Grey 2");
            this.H.M(L0, "Box Grey");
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
        bi9 bi9Var = this.d;
        if (z) {
            bi9Var.start();
        }
        bi9Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        bi9 bi9Var = this.d;
        bi9Var.stop();
        bi9Var.N(null);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i12.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
