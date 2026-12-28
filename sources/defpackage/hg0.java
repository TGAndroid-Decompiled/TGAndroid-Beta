package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class hg0 extends LinearLayout implements uv7 {
    public final int a;
    public final wie b;
    public final TextView c;
    public final kd6 d;
    public vk e;
    public final so2[] f;
    public boolean h;
    public boolean n;

    public hg0(Context context, int i, vk vkVar, wie wieVar) {
        super(context);
        this.f = new so2[1];
        this.a = i;
        this.b = wieVar;
        this.e = vkVar;
        setOrientation(1);
        setPadding(nm.M(18.0f), nm.M(9.0f), nm.M(18.0f), nm.M(9.0f));
        int M = nm.M(24.0f);
        int i2 = aje.oj;
        Drawable Z = aje.Z(M, aje.u0(i2, wieVar));
        yje M2 = cke.M(i2);
        setBackground(Z);
        cke.j(this, Z, M2, null, wieVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        cke.X(textView, aje.qj, wieVar);
        textView.setGravity(17);
        addView(textView, nqh.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        kd6 kd6Var = new kd6(context, wieVar);
        this.d = kd6Var;
        kd6Var.setTextSize(1, 12.0f);
        kd6Var.setText(nm.J2(nm.S2(ki6.M0(2131749993, null), -1, 0, new gg0(context, wieVar, (byte) 0), null), true, nm.M(2.6666667f), nm.M(1.0f)));
        kd6Var.setGravity(17);
        addView(kd6Var, nqh.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = vk.b;
        setPadding(nm.M(14.0f), nm.M(7.0f), nm.M(12.0f), nm.M(7.0f));
        int M = nm.M(18.0f);
        int i = aje.b5;
        wie wieVar = this.b;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        setBackground(Z);
        cke.j(this, Z, M2, null, wieVar);
        setElevation(nm.M(2.0f));
        int i2 = aje.A6;
        TextView textView = this.c;
        cke.X(textView, i2, wieVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        uk j;
        String b;
        vk vkVar = vk.b;
        if (!this.h && (!this.n || this.e != vkVar)) {
            j = o5b.u(this.a, this.e).p();
        } else {
            j = uk.j(c.F(this.a).C(), vkVar);
        }
        if (this.h) {
            this.c.setText(nm.J2(s7b.j1(true, ki6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, nm.M(2.0f), nm.M(0.5f)));
            return;
        }
        vk vkVar2 = this.e;
        if (vkVar2 == vk.a) {
            this.c.setText(s7b.j1(false, ki6.a0(null, null, 2131749994, ki6.E(j.a(), ',')), 0.6f, null));
            kd6 kd6Var = this.d;
            int i = aje.pj;
            cke.X(kd6Var, i, this.b);
            cke.G(this.d, i, this.b);
            this.d.setText(nm.J2(nm.S2(ki6.M0(2131749993, null), -1, 0, new qz(this, (byte) 12), null), true, nm.M(2.6666667f), nm.M(1.0f)));
        } else if (vkVar2 == vkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(s7b.j1(true, nm.X2(ki6.a0(null, null, 2131749992, b)), 0.6f, this.f));
            this.f[0].a(aje.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (j.c() * gj7.w1(this.a).r4.k.i * 100.0d), false));
            kd6 kd6Var2 = this.d;
            int i2 = aje.qj;
            int i3 = aje.oj;
            bke bkeVar = cke.a;
            cke.m(kd6Var2, i2, i3, 3, 0.33f, this.b);
            cke.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.E3) {
            if (i == yv7.i4) {
                if (!this.h && !this.n) {
                    return;
                }
            } else {
                return;
            }
        }
        b();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        int i = this.a;
        yv7.f(i).b(this, yv7.E3);
        yv7.f(i).b(this, yv7.I3);
        yv7.f(i).b(this, yv7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.E3);
        yv7.f(i).n(this, yv7.I3);
        yv7.f(i).n(this, yv7.i4);
    }

    public hg0(int i, wie wieVar, Context context) {
        this(context, i, vk.a, wieVar);
    }
}
