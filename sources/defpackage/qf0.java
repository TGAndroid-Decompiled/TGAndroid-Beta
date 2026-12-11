package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class qf0 extends LinearLayout implements nu7 {
    public final int a;
    public final ewb b;
    public final TextView c;
    public final hc6 d;
    public ik e;
    public final wo2[] f;
    public boolean h;
    public boolean n;

    public qf0(Context context, int i, ik ikVar, ewb ewbVar) {
        super(context);
        this.f = new wo2[1];
        this.a = i;
        this.b = ewbVar;
        this.e = ikVar;
        setOrientation(1);
        setPadding(am.M(18.0f), am.M(9.0f), am.M(18.0f), am.M(9.0f));
        int M = am.M(24.0f);
        int i2 = jwb.uj;
        Drawable b0 = jwb.b0(M, jwb.w0(i2, ewbVar));
        dxb M2 = hxb.M(i2);
        setBackground(b0);
        hxb.j(this, b0, M2, null, ewbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        hxb.X(textView, jwb.wj, ewbVar);
        textView.setGravity(17);
        addView(textView, b1f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        hc6 hc6Var = new hc6(context, ewbVar);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 12.0f);
        hc6Var.setText(am.H2(am.Q2(jh6.M0(2131750068, null), -1, 0, new pf0(context, ewbVar, (byte) 0), null), true, am.M(2.6666667f), am.M(1.0f)));
        hc6Var.setGravity(17);
        addView(hc6Var, b1f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = ik.b;
        setPadding(am.M(14.0f), am.M(7.0f), am.M(12.0f), am.M(7.0f));
        int M = am.M(18.0f);
        int i = jwb.h5;
        ewb ewbVar = this.b;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        setBackground(b0);
        hxb.j(this, b0, M2, null, ewbVar);
        setElevation(am.M(2.0f));
        int i2 = jwb.G6;
        TextView textView = this.c;
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        hk j;
        String b;
        ik ikVar = ik.b;
        if (!this.h && (!this.n || this.e != ikVar)) {
            j = o5b.u(this.a, this.e).p();
        } else {
            j = hk.j(c.D(this.a).A(), ikVar);
        }
        if (this.h) {
            this.c.setText(am.H2(t7b.c1(true, jh6.a0(null, null, 2131749547, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, am.M(2.0f), am.M(0.5f)));
            return;
        }
        ik ikVar2 = this.e;
        if (ikVar2 == ik.a) {
            this.c.setText(t7b.c1(false, jh6.a0(null, null, 2131750069, jh6.E(j.a(), ',')), 0.6f, null));
            hc6 hc6Var = this.d;
            int i = jwb.vj;
            hxb.X(hc6Var, i, this.b);
            hxb.G(this.d, i, this.b);
            this.d.setText(am.H2(am.Q2(jh6.M0(2131750068, null), -1, 0, new tz(this, (byte) 10), null), true, am.M(2.6666667f), am.M(1.0f)));
        } else if (ikVar2 == ikVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(t7b.c1(true, am.V2(jh6.a0(null, null, 2131750067, b)), 0.6f, this.f));
            this.f[0].a(jwb.vj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * li7.s1(this.a).n4.k.i * 100.0d), false));
            hc6 hc6Var2 = this.d;
            int i2 = jwb.wj;
            int i3 = jwb.uj;
            gxb gxbVar = hxb.a;
            hxb.m(hc6Var2, i2, i3, 3, 0.33f, this.b);
            hxb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.B3) {
            if (i == ru7.e4) {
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
        ru7.f(i).b(this, ru7.B3);
        ru7.f(i).b(this, ru7.F3);
        ru7.f(i).b(this, ru7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.B3);
        ru7.f(i).n(this, ru7.F3);
        ru7.f(i).n(this, ru7.e4);
    }

    public qf0(int i, ewb ewbVar, Context context) {
        this(context, i, ik.a, ewbVar);
    }
}
