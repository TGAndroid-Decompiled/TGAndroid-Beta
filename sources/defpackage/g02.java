package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class g02 extends View {
    public z99 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final z99 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    public g02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        z99 z99Var = new z99(2131623975, am.M(28.0f), am.M(28.0f), false, null);
        this.d = z99Var;
        z99Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        z99 z99Var = this.d;
        z99Var.P(true, 0.0f);
        if (this.b) {
            z99Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.I0(jwb.ag));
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
        return gwb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = jwb.ag;
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int I0 = chatActivityEnterView.I0(i);
        int I02 = chatActivityEnterView.I0(jwb.Je);
        int I03 = chatActivityEnterView.I0(jwb.Vf);
        chatActivityEnterView.l4.setColor(I0);
        z99 z99Var = this.d;
        z99Var.a0 = true;
        z99Var.M(I03, "Cup Red");
        z99Var.M(I03, "Box Red");
        z99Var.M(I03, "Cup Grey");
        z99Var.M(I03, "Box Grey");
        z99Var.M(I03, "Box_Grey 2");
        z99Var.M(I03, "Line 1");
        z99Var.M(I03, "Line 2");
        z99Var.M(I03, "Line 3");
        z99Var.M(I02, "Line 1 Dup");
        z99Var.M(I02, "Line 2 Dup");
        z99Var.M(I02, "Line 3 Dup");
        z99Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        z99Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final z99 g() {
        if (this.E == null) {
            z99 z99Var = new z99(2131623977, am.M(28.0f), am.M(28.0f), false, null);
            this.E = z99Var;
            z99Var.F(true);
            this.E.p0 = false;
            int i = jwb.Vf;
            int i2 = ChatActivityEnterView.W7;
            int I0 = this.K.I0(i);
            z99 z99Var2 = this.E;
            z99Var2.a0 = true;
            z99Var2.M(I0, "Cup Grey");
            this.E.M(I0, "Box_Grey 2");
            this.E.M(I0, "Box Grey");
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
        z99 z99Var = this.d;
        if (z) {
            z99Var.start();
        }
        z99Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        z99 z99Var = this.d;
        z99Var.stop();
        z99Var.N(null);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
