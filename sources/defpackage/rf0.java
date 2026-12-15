package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class rf0 extends LinearLayout implements kv7 {
    public final int a;
    public final rxb b;
    public final TextView c;
    public final dd6 d;
    public jk e;
    public final ip2[] f;
    public boolean h;
    public boolean n;

    public rf0(Context context, int i, jk jkVar, rxb rxbVar) {
        super(context);
        this.f = new ip2[1];
        this.a = i;
        this.b = rxbVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = vxb.oj;
        Drawable Y = vxb.Y(M, vxb.u0(i2, rxbVar));
        tyb M2 = xyb.M(i2);
        setBackground(Y);
        xyb.j(this, Y, M2, null, rxbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        xyb.X(textView, vxb.qj, rxbVar);
        textView.setGravity(17);
        addView(textView, x2f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        dd6 dd6Var = new dd6(context, rxbVar);
        this.d = dd6Var;
        dd6Var.setTextSize(1, 12.0f);
        dd6Var.setText(bm.H2(bm.Q2(fi6.M0(2131750064, null), -1, 0, new qf0(context, rxbVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        dd6Var.setGravity(17);
        addView(dd6Var, x2f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = vxb.b5;
        rxb rxbVar = this.b;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        setBackground(Y);
        xyb.j(this, Y, M2, null, rxbVar);
        setElevation(bm.M(2.0f));
        int i2 = vxb.A6;
        TextView textView = this.c;
        xyb.X(textView, i2, rxbVar);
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
            j = a7b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.D(this.a).A(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.H2(g9b.c1(true, fi6.a0(null, null, 2131749538, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(g9b.c1(false, fi6.a0(null, null, 2131750065, fi6.E(j.a(), ',')), 0.6f, null));
            dd6 dd6Var = this.d;
            int i = vxb.pj;
            xyb.X(dd6Var, i, this.b);
            xyb.G(this.d, i, this.b);
            this.d.setText(bm.H2(bm.Q2(fi6.M0(2131750064, null), -1, 0, new uz(this, (byte) 10), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(g9b.c1(true, bm.V2(fi6.a0(null, null, 2131750063, b)), 0.6f, this.f));
            this.f[0].a(vxb.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * ij7.s1(this.a).n4.k.i * 100.0d), false));
            dd6 dd6Var2 = this.d;
            int i2 = vxb.qj;
            int i3 = vxb.oj;
            wyb wybVar = xyb.a;
            xyb.m(dd6Var2, i2, i3, 3, 0.33f, this.b);
            xyb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.B3) {
            if (i == ov7.e4) {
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
        ov7.f(i).b(this, ov7.B3);
        ov7.f(i).b(this, ov7.F3);
        ov7.f(i).b(this, ov7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ov7.f(i).n(this, ov7.B3);
        ov7.f(i).n(this, ov7.F3);
        ov7.f(i).n(this, ov7.e4);
    }

    public rf0(int i, rxb rxbVar, Context context) {
        this(context, i, jk.a, rxbVar);
    }
}
