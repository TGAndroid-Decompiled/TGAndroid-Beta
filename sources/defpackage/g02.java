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
    public gb9 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final gb9 d;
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
        gb9 gb9Var = new gb9(2131623975, bm.M(28.0f), bm.M(28.0f), false, null);
        this.d = gb9Var;
        gb9Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos((((float) (j % 1300)) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        gb9 gb9Var = this.d;
        gb9Var.P(true, 0.0f);
        if (this.b) {
            gb9Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.I0(gyb.Uf));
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
        return n4c.z(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = gyb.Uf;
        int i2 = ChatActivityEnterView.U7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int I0 = chatActivityEnterView.I0(i);
        int I02 = chatActivityEnterView.I0(gyb.De);
        int I03 = chatActivityEnterView.I0(gyb.Pf);
        chatActivityEnterView.l4.setColor(I0);
        gb9 gb9Var = this.d;
        gb9Var.a0 = true;
        gb9Var.M(I03, "Cup Red");
        gb9Var.M(I03, "Box Red");
        gb9Var.M(I03, "Cup Grey");
        gb9Var.M(I03, "Box Grey");
        gb9Var.M(I03, "Box_Grey 2");
        gb9Var.M(I03, "Line 1");
        gb9Var.M(I03, "Line 2");
        gb9Var.M(I03, "Line 3");
        gb9Var.M(I02, "Line 1 Dup");
        gb9Var.M(I02, "Line 2 Dup");
        gb9Var.M(I02, "Line 3 Dup");
        gb9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        gb9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final gb9 g() {
        if (this.E == null) {
            gb9 gb9Var = new gb9(2131623977, bm.M(28.0f), bm.M(28.0f), false, null);
            this.E = gb9Var;
            gb9Var.F(true);
            this.E.p0 = false;
            int i = gyb.Pf;
            int i2 = ChatActivityEnterView.U7;
            int I0 = this.K.I0(i);
            gb9 gb9Var2 = this.E;
            gb9Var2.a0 = true;
            gb9Var2.M(I0, "Cup Grey");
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
        gb9 gb9Var = this.d;
        if (z) {
            gb9Var.start();
        }
        gb9Var.N(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        gb9 gb9Var = this.d;
        gb9Var.stop();
        gb9Var.N(null);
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
