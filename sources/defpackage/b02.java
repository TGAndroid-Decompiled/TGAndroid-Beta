package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class b02 extends View {
    public k79 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final k79 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    public b02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        k79 k79Var = new k79(2131623975, ol.M(28.0f), ol.M(28.0f), false, null);
        this.d = k79Var;
        k79Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        k79 k79Var = this.d;
        k79Var.P(true, 0.0f);
        if (this.b) {
            k79Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.J0(wtb.ag));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.H = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        invalidate();
    }

    public final void d(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        if (z) {
            g();
        }
        invalidate();
    }

    public final float e() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return ttb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = wtb.ag;
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int J0 = chatActivityEnterView.J0(i);
        int J02 = chatActivityEnterView.J0(wtb.Je);
        int J03 = chatActivityEnterView.J0(wtb.Vf);
        chatActivityEnterView.l4.setColor(J0);
        k79 k79Var = this.d;
        k79Var.a0 = true;
        k79Var.M(J03, "Cup Red");
        k79Var.M(J03, "Box Red");
        k79Var.M(J03, "Cup Grey");
        k79Var.M(J03, "Box Grey");
        k79Var.M(J03, "Box_Grey 2");
        k79Var.M(J03, "Line 1");
        k79Var.M(J03, "Line 2");
        k79Var.M(J03, "Line 3");
        k79Var.M(J02, "Line 1 Dup");
        k79Var.M(J02, "Line 2 Dup");
        k79Var.M(J02, "Line 3 Dup");
        k79Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        k79Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final k79 g() {
        if (this.E == null) {
            k79 k79Var = new k79(2131623977, ol.M(28.0f), ol.M(28.0f), false, null);
            this.E = k79Var;
            k79Var.F(true);
            this.E.p0 = false;
            int i = wtb.Vf;
            int i2 = ChatActivityEnterView.Y7;
            int J0 = this.K.J0(i);
            k79 k79Var2 = this.E;
            k79Var2.a0 = true;
            k79Var2.M(J0, "Cup Grey");
            this.E.M(J0, "Box_Grey 2");
            this.E.M(J0, "Box Grey");
            this.E.j();
            this.E.N(this);
            this.E.P(true, 0.0f);
        }
        return this.E;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        k79 k79Var = this.d;
        if (z) {
            k79Var.start();
        }
        k79Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        k79 k79Var = this.d;
        k79Var.stop();
        k79Var.N(null);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
