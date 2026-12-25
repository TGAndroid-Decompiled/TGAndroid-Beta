package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class dh0 extends LinearLayout implements r28 {
    public final int a;
    public final z6c b;
    public final TextView c;
    public final tj6 d;
    public kl e;
    public final nr2[] f;
    public boolean h;
    public boolean n;

    public dh0(Context context, int i, kl klVar, z6c z6cVar) {
        super(context);
        this.f = new nr2[1];
        this.a = i;
        this.b = z6cVar;
        this.e = klVar;
        setOrientation(1);
        setPadding(cn.M(18.0f), cn.M(9.0f), cn.M(18.0f), cn.M(9.0f));
        int M = cn.M(24.0f);
        int i2 = d7c.oj;
        Drawable Z = d7c.Z(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        setBackground(Z);
        f8c.j(this, Z, M2, null, z6cVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        f8c.X(textView, d7c.qj, z6cVar);
        textView.setGravity(17);
        addView(textView, eff.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.d = tj6Var;
        tj6Var.setTextSize(1, 12.0f);
        tj6Var.setText(cn.I2(cn.R2(uo6.M0(2131749993, null), -1, 0, new ch0(context, z6cVar, (byte) 0), null), true, cn.M(2.6666667f), cn.M(1.0f)));
        tj6Var.setGravity(17);
        addView(tj6Var, eff.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = kl.b;
        setPadding(cn.M(14.0f), cn.M(7.0f), cn.M(12.0f), cn.M(7.0f));
        int M = cn.M(18.0f);
        int i = d7c.b5;
        z6c z6cVar = this.b;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        setBackground(Z);
        f8c.j(this, Z, M2, null, z6cVar);
        setElevation(cn.M(2.0f));
        int i2 = d7c.A6;
        TextView textView = this.c;
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        jl j;
        String b;
        kl klVar = kl.b;
        if (!this.h && (!this.n || this.e != klVar)) {
            j = zfb.u(this.a, this.e).p();
        } else {
            j = jl.j(c.F(this.a).C(), klVar);
        }
        if (this.h) {
            this.c.setText(cn.I2(eib.j1(true, uo6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, cn.M(2.0f), cn.M(0.5f)));
            return;
        }
        kl klVar2 = this.e;
        if (klVar2 == kl.a) {
            this.c.setText(eib.j1(false, uo6.a0(null, null, 2131749994, uo6.E(j.a(), ',')), 0.6f, null));
            tj6 tj6Var = this.d;
            int i = d7c.pj;
            f8c.X(tj6Var, i, this.b);
            f8c.G(this.d, i, this.b);
            this.d.setText(cn.I2(cn.R2(uo6.M0(2131749993, null), -1, 0, new h00(this, (byte) 12), null), true, cn.M(2.6666667f), cn.M(1.0f)));
        } else if (klVar2 == klVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(eib.j1(true, cn.W2(uo6.a0(null, null, 2131749992, b)), 0.6f, this.f));
            this.f[0].a(d7c.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (j.c() * cq7.w1(this.a).r4.k.i * 100.0d), false));
            tj6 tj6Var2 = this.d;
            int i2 = d7c.qj;
            int i3 = d7c.oj;
            e8c e8cVar = f8c.a;
            f8c.m(tj6Var2, i2, i3, 3, 0.33f, this.b);
            f8c.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.E3) {
            if (i == v28.i4) {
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
        v28.f(i).b(this, v28.E3);
        v28.f(i).b(this, v28.I3);
        v28.f(i).b(this, v28.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.E3);
        v28.f(i).n(this, v28.I3);
        v28.f(i).n(this, v28.i4);
    }

    public dh0(int i, z6c z6cVar, Context context) {
        this(context, i, kl.a, z6cVar);
    }
}
