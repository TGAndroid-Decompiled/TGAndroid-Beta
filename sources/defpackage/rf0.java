package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class rf0 extends LinearLayout implements nv7 {
    public final int a;
    public final yxb b;
    public final TextView c;
    public final fd6 d;
    public jk e;
    public final ip2[] f;
    public boolean h;
    public boolean n;

    public rf0(Context context, int i, jk jkVar, yxb yxbVar) {
        super(context);
        this.f = new ip2[1];
        this.a = i;
        this.b = yxbVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = cyb.oj;
        Drawable Y = cyb.Y(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        setBackground(Y);
        ezb.j(this, Y, M2, null, yxbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        ezb.X(textView, cyb.qj, yxbVar);
        textView.setGravity(17);
        addView(textView, h3f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        fd6 fd6Var = new fd6(context, yxbVar);
        this.d = fd6Var;
        fd6Var.setTextSize(1, 12.0f);
        fd6Var.setText(bm.H2(bm.Q2(hi6.M0(2131750064, null), -1, 0, new qf0(context, yxbVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        fd6Var.setGravity(17);
        addView(fd6Var, h3f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = cyb.b5;
        yxb yxbVar = this.b;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        setBackground(Y);
        ezb.j(this, Y, M2, null, yxbVar);
        setElevation(bm.M(2.0f));
        int i2 = cyb.A6;
        TextView textView = this.c;
        ezb.X(textView, i2, yxbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        ik j;
        String b;
        jk jkVar = jk.b;
        if (!this.h && (!this.n || this.e != jkVar)) {
            j = d7b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.D(this.a).A(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.H2(j9b.c1(true, hi6.a0(null, null, 2131749538, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(j9b.c1(false, hi6.a0(null, null, 2131750065, hi6.E(j.a(), ',')), 0.6f, null));
            fd6 fd6Var = this.d;
            int i = cyb.pj;
            ezb.X(fd6Var, i, this.b);
            ezb.G(this.d, i, this.b);
            this.d.setText(bm.H2(bm.Q2(hi6.M0(2131750064, null), -1, 0, new uz(this, (byte) 10), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(j9b.c1(true, bm.V2(hi6.a0(null, null, 2131750063, b)), 0.6f, this.f));
            this.f[0].a(cyb.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * lj7.s1(this.a).n4.k.i * 100.0d), false));
            fd6 fd6Var2 = this.d;
            int i2 = cyb.qj;
            int i3 = cyb.oj;
            dzb dzbVar = ezb.a;
            ezb.m(fd6Var2, i2, i3, 3, 0.33f, this.b);
            ezb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.B3) {
            if (i == rv7.e4) {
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
        rv7.f(i).b(this, rv7.B3);
        rv7.f(i).b(this, rv7.F3);
        rv7.f(i).b(this, rv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rv7.f(i).n(this, rv7.B3);
        rv7.f(i).n(this, rv7.F3);
        rv7.f(i).n(this, rv7.e4);
    }

    public rf0(int i, yxb yxbVar, Context context) {
        this(context, i, jk.a, yxbVar);
    }
}
