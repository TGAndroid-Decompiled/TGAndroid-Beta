package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class bg0 extends LinearLayout implements ss7 {
    public final int a;
    public final wue b;
    public final TextView c;
    public final aa6 d;
    public xk e;
    public final fn2[] f;
    public boolean h;
    public boolean n;

    public bg0(Context context, int i, xk xkVar, wue wueVar) {
        super(context);
        this.f = new fn2[1];
        this.a = i;
        this.b = wueVar;
        this.e = xkVar;
        setOrientation(1);
        setPadding(pm.M(18.0f), pm.M(9.0f), pm.M(18.0f), pm.M(9.0f));
        int M = pm.M(24.0f);
        int i2 = ave.oj;
        Drawable Z = ave.Z(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        setBackground(Z);
        bwe.j(this, Z, M2, null, wueVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        bwe.X(textView, ave.qj, wueVar);
        textView.setGravity(17);
        addView(textView, g2i.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        aa6 aa6Var = new aa6(context, wueVar);
        this.d = aa6Var;
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131749993, null), -1, 0, new ag0(context, wueVar, (byte) 0), null), true, pm.M(2.6666667f), pm.M(1.0f)));
        aa6Var.setGravity(17);
        addView(aa6Var, g2i.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = xk.b;
        setPadding(pm.M(14.0f), pm.M(7.0f), pm.M(12.0f), pm.M(7.0f));
        int M = pm.M(18.0f);
        int i = ave.b5;
        wue wueVar = this.b;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        setBackground(Z);
        bwe.j(this, Z, M2, null, wueVar);
        setElevation(pm.M(2.0f));
        int i2 = ave.A6;
        TextView textView = this.c;
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        wk j;
        String b;
        xk xkVar = xk.b;
        if (!this.h && (!this.n || this.e != xkVar)) {
            j = l0b.u(this.a, this.e).p();
        } else {
            j = wk.j(c.F(this.a).C(), xkVar);
        }
        if (this.h) {
            this.c.setText(pm.J2(n2b.j1(true, rf6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, pm.M(2.0f), pm.M(0.5f)));
            return;
        }
        xk xkVar2 = this.e;
        if (xkVar2 == xk.a) {
            this.c.setText(n2b.j1(false, rf6.a0(null, null, 2131749994, rf6.E(j.a(), ',')), 0.6f, null));
            aa6 aa6Var = this.d;
            int i = ave.pj;
            bwe.X(aa6Var, i, this.b);
            bwe.G(this.d, i, this.b);
            this.d.setText(pm.J2(pm.S2(rf6.M0(2131749993, null), -1, 0, new mz(this, (byte) 12), null), true, pm.M(2.6666667f), pm.M(1.0f)));
        } else if (xkVar2 == xkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(n2b.j1(true, pm.X2(rf6.a0(null, null, 2131749992, b)), 0.6f, this.f));
            this.f[0].a(ave.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (j.c() * gg7.w1(this.a).r4.k.i * 100.0d), false));
            aa6 aa6Var2 = this.d;
            int i2 = ave.qj;
            int i3 = ave.oj;
            awe aweVar = bwe.a;
            bwe.m(aa6Var2, i2, i3, 3, 0.33f, this.b);
            bwe.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.E3) {
            if (i == ws7.i4) {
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
        ws7.f(i).b(this, ws7.E3);
        ws7.f(i).b(this, ws7.I3);
        ws7.f(i).b(this, ws7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.E3);
        ws7.f(i).n(this, ws7.I3);
        ws7.f(i).n(this, ws7.i4);
    }

    public bg0(int i, wue wueVar, Context context) {
        this(context, i, xk.a, wueVar);
    }
}
