package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class rf0 extends LinearLayout implements qv7 {
    public final int a;
    public final cyb b;
    public final TextView c;
    public final id6 d;
    public jk e;
    public final ip2[] f;
    public boolean h;
    public boolean n;

    public rf0(Context context, int i, jk jkVar, cyb cybVar) {
        super(context);
        this.f = new ip2[1];
        this.a = i;
        this.b = cybVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = gyb.oj;
        Drawable Y = gyb.Y(M, gyb.u0(i2, cybVar));
        ezb M2 = izb.M(i2);
        setBackground(Y);
        izb.j(this, Y, M2, null, cybVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        izb.X(textView, gyb.qj, cybVar);
        textView.setGravity(17);
        addView(textView, l3f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        id6 id6Var = new id6(context, cybVar);
        this.d = id6Var;
        id6Var.setTextSize(1, 12.0f);
        id6Var.setText(bm.H2(bm.Q2(ki6.M0(2131750064, null), -1, 0, new qf0(context, cybVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        id6Var.setGravity(17);
        addView(id6Var, l3f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = gyb.b5;
        cyb cybVar = this.b;
        ShapeDrawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        setBackground(Y);
        izb.j(this, Y, M2, null, cybVar);
        setElevation(bm.M(2.0f));
        int i2 = gyb.A6;
        TextView textView = this.c;
        izb.X(textView, i2, cybVar);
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
            j = g7b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.D(this.a).A(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.H2(m9b.c1(true, ki6.a0(null, null, 2131749538, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(m9b.c1(false, ki6.a0(null, null, 2131750065, ki6.E(j.a(), ',')), 0.6f, null));
            id6 id6Var = this.d;
            int i = gyb.pj;
            izb.X(id6Var, i, this.b);
            izb.G(this.d, i, this.b);
            this.d.setText(bm.H2(bm.Q2(ki6.M0(2131750064, null), -1, 0, new uz(this, (byte) 10), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(m9b.c1(true, bm.V2(ki6.a0(null, null, 2131750063, b)), 0.6f, this.f));
            this.f[0].a(gyb.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * oj7.s1(this.a).n4.k.i * 100.0d), false));
            id6 id6Var2 = this.d;
            int i2 = gyb.qj;
            int i3 = gyb.oj;
            hzb hzbVar = izb.a;
            izb.m(id6Var2, i2, i3, 3, 0.33f, this.b);
            izb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.B3) {
            if (i == uv7.e4) {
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
        uv7.f(i).b(this, uv7.B3);
        uv7.f(i).b(this, uv7.F3);
        uv7.f(i).b(this, uv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        uv7.f(i).n(this, uv7.B3);
        uv7.f(i).n(this, uv7.F3);
        uv7.f(i).n(this, uv7.e4);
    }

    public rf0(int i, cyb cybVar, Context context) {
        this(context, i, jk.a, cybVar);
    }
}
