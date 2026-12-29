package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class hg0 extends LinearLayout implements ax7 {
    public final int a;
    public final ule b;
    public final TextView c;
    public final od6 d;
    public vk e;
    public final to2[] f;
    public boolean h;
    public boolean n;

    public hg0(Context context, int i, vk vkVar, ule uleVar) {
        super(context);
        this.f = new to2[1];
        this.a = i;
        this.b = uleVar;
        this.e = vkVar;
        setOrientation(1);
        setPadding(nm.M(18.0f), nm.M(9.0f), nm.M(18.0f), nm.M(9.0f));
        int M = nm.M(24.0f);
        int i2 = yle.oj;
        Drawable Z = yle.Z(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        setBackground(Z);
        ane.j(this, Z, M2, null, uleVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        ane.X(textView, yle.qj, uleVar);
        textView.setGravity(17);
        addView(textView, euh.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        od6 od6Var = new od6(context, uleVar);
        this.d = od6Var;
        od6Var.setTextSize(1, 12.0f);
        od6Var.setText(nm.J2(nm.S2(fj6.M0(2131749993, null), -1, 0, new gg0(context, uleVar, (byte) 0), null), true, nm.M(2.6666667f), nm.M(1.0f)));
        od6Var.setGravity(17);
        addView(od6Var, euh.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = vk.b;
        setPadding(nm.M(14.0f), nm.M(7.0f), nm.M(12.0f), nm.M(7.0f));
        int M = nm.M(18.0f);
        int i = yle.b5;
        ule uleVar = this.b;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        setBackground(Z);
        ane.j(this, Z, M2, null, uleVar);
        setElevation(nm.M(2.0f));
        int i2 = yle.A6;
        TextView textView = this.c;
        ane.X(textView, i2, uleVar);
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
            j = h7b.u(this.a, this.e).p();
        } else {
            j = uk.j(c.F(this.a).C(), vkVar);
        }
        if (this.h) {
            this.c.setText(nm.J2(l9b.j1(true, fj6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, nm.M(2.0f), nm.M(0.5f)));
            return;
        }
        vk vkVar2 = this.e;
        if (vkVar2 == vk.a) {
            this.c.setText(l9b.j1(false, fj6.a0(null, null, 2131749994, fj6.E(j.a(), ',')), 0.6f, null));
            od6 od6Var = this.d;
            int i = yle.pj;
            ane.X(od6Var, i, this.b);
            ane.G(this.d, i, this.b);
            this.d.setText(nm.J2(nm.S2(fj6.M0(2131749993, null), -1, 0, new qz(this, (byte) 12), null), true, nm.M(2.6666667f), nm.M(1.0f)));
        } else if (vkVar2 == vkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(l9b.j1(true, nm.X2(fj6.a0(null, null, 2131749992, b)), 0.6f, this.f));
            this.f[0].a(yle.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (j.c() * mk7.w1(this.a).r4.k.i * 100.0d), false));
            od6 od6Var2 = this.d;
            int i2 = yle.qj;
            int i3 = yle.oj;
            zme zmeVar = ane.a;
            ane.m(od6Var2, i2, i3, 3, 0.33f, this.b);
            ane.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.E3) {
            if (i == ex7.i4) {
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
        ex7.f(i).b(this, ex7.E3);
        ex7.f(i).b(this, ex7.I3);
        ex7.f(i).b(this, ex7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.E3);
        ex7.f(i).n(this, ex7.I3);
        ex7.f(i).n(this, ex7.i4);
    }

    public hg0(int i, ule uleVar, Context context) {
        this(context, i, vk.a, uleVar);
    }
}
