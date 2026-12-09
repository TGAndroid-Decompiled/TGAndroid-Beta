package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class qf0 extends LinearLayout implements zu7 {
    public final int a;
    public final iwb b;
    public final TextView c;
    public final ic6 d;
    public jk e;
    public final wo2[] f;
    public boolean h;
    public boolean n;

    public qf0(Context context, int i, jk jkVar, iwb iwbVar) {
        super(context);
        this.f = new wo2[1];
        this.a = i;
        this.b = iwbVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = nwb.uj;
        Drawable b0 = nwb.b0(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        setBackground(b0);
        lxb.j(this, b0, M2, null, iwbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        lxb.X(textView, nwb.wj, iwbVar);
        textView.setGravity(17);
        addView(textView, k1f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        ic6 ic6Var = new ic6(context, iwbVar);
        this.d = ic6Var;
        ic6Var.setTextSize(1, 12.0f);
        ic6Var.setText(bm.H2(bm.Q2(kh6.M0(2131750067, null), -1, 0, new pf0(context, iwbVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        ic6Var.setGravity(17);
        addView(ic6Var, k1f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = nwb.h5;
        iwb iwbVar = this.b;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        setBackground(b0);
        lxb.j(this, b0, M2, null, iwbVar);
        setElevation(bm.M(2.0f));
        int i2 = nwb.G6;
        TextView textView = this.c;
        lxb.X(textView, i2, iwbVar);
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
            j = s5b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.D(this.a).A(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.H2(y7b.b1(true, kh6.a0(null, null, 2131749555, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(y7b.b1(false, kh6.a0(null, null, 2131750068, kh6.E(j.a(), ',')), 0.6f, null));
            ic6 ic6Var = this.d;
            int i = nwb.vj;
            lxb.X(ic6Var, i, this.b);
            lxb.G(this.d, i, this.b);
            this.d.setText(bm.H2(bm.Q2(kh6.M0(2131750067, null), -1, 0, new bz(this, (byte) 11), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(y7b.b1(true, bm.V2(kh6.a0(null, null, 2131750066, b)), 0.6f, this.f));
            this.f[0].a(nwb.vj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            lj0.h();
            sb.append(lj0.f("USD", 2, (long) (j.c() * xi7.s1(this.a).n4.k.i * 100.0d), false));
            ic6 ic6Var2 = this.d;
            int i2 = nwb.wj;
            int i3 = nwb.uj;
            kxb kxbVar = lxb.a;
            lxb.m(ic6Var2, i2, i3, 3, 0.33f, this.b);
            lxb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != dv7.B3) {
            if (i == dv7.e4) {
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
        dv7.f(i).b(this, dv7.B3);
        dv7.f(i).b(this, dv7.F3);
        dv7.f(i).b(this, dv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        dv7.f(i).n(this, dv7.B3);
        dv7.f(i).n(this, dv7.F3);
        dv7.f(i).n(this, dv7.e4);
    }

    public qf0(int i, iwb iwbVar, Context context) {
        this(context, i, jk.a, iwbVar);
    }
}
