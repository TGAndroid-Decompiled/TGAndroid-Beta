package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class gf0 extends LinearLayout implements nt7 {
    public final int a;
    public final hvb b;
    public final TextView c;
    public final ya6 d;
    public xj e;
    public final no2[] f;
    public boolean h;
    public boolean n;

    public gf0(Context context, int i, xj xjVar, hvb hvbVar) {
        super(context);
        this.f = new no2[1];
        this.a = i;
        this.b = hvbVar;
        this.e = xjVar;
        setOrientation(1);
        setPadding(pl.M(18.0f), pl.M(9.0f), pl.M(18.0f), pl.M(9.0f));
        int M = pl.M(24.0f);
        int i2 = lvb.wj;
        Drawable b0 = lvb.b0(M, lvb.v0(i2, hvbVar));
        fwb M2 = jwb.M(i2);
        setBackground(b0);
        jwb.j(this, b0, M2, null, hvbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        jwb.X(textView, lvb.yj, hvbVar);
        textView.setGravity(17);
        addView(textView, j0f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        ya6 ya6Var = new ya6(context, hvbVar);
        this.d = ya6Var;
        ya6Var.setTextSize(1, 12.0f);
        ya6Var.setText(pl.G2(pl.P2(ag6.M0(2131750066, null), -1, 0, new ff0(context, hvbVar, (byte) 0), null), true, pl.M(2.6666667f), pl.M(1.0f)));
        ya6Var.setGravity(17);
        addView(ya6Var, j0f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = xj.b;
        setPadding(pl.M(14.0f), pl.M(7.0f), pl.M(12.0f), pl.M(7.0f));
        int M = pl.M(18.0f);
        int i = lvb.h5;
        hvb hvbVar = this.b;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        setBackground(b0);
        jwb.j(this, b0, M2, null, hvbVar);
        setElevation(pl.M(2.0f));
        int i2 = lvb.G6;
        TextView textView = this.c;
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        wj j;
        String b;
        xj xjVar = xj.b;
        if (!this.h && (!this.n || this.e != xjVar)) {
            j = o4b.u(this.a, this.e).p();
        } else {
            j = wj.j(c.D(this.a).A(), xjVar);
        }
        if (this.h) {
            this.c.setText(pl.G2(t6b.b1(true, ag6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, pl.M(2.0f), pl.M(0.5f)));
            return;
        }
        xj xjVar2 = this.e;
        if (xjVar2 == xj.a) {
            this.c.setText(t6b.b1(false, ag6.a0(null, null, 2131750067, ag6.E(j.a(), ',')), 0.6f, null));
            ya6 ya6Var = this.d;
            int i = lvb.xj;
            jwb.X(ya6Var, i, this.b);
            jwb.G(this.d, i, this.b);
            this.d.setText(pl.G2(pl.P2(ag6.M0(2131750066, null), -1, 0, new f00(this, (byte) 9), null), true, pl.M(2.6666667f), pl.M(1.0f)));
        } else if (xjVar2 == xjVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(t6b.b1(true, pl.U2(ag6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(lvb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (j.c() * kh7.s1(this.a).n4.k.i * 100.0d), false));
            ya6 ya6Var2 = this.d;
            int i2 = lvb.yj;
            int i3 = lvb.wj;
            iwb iwbVar = jwb.a;
            jwb.m(ya6Var2, i2, i3, 3, 0.33f, this.b);
            jwb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.B3) {
            if (i == rt7.e4) {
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
        rt7.f(i).b(this, rt7.B3);
        rt7.f(i).b(this, rt7.F3);
        rt7.f(i).b(this, rt7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rt7.f(i).n(this, rt7.B3);
        rt7.f(i).n(this, rt7.F3);
        rt7.f(i).n(this, rt7.e4);
    }

    public gf0(int i, hvb hvbVar, Context context) {
        this(context, i, xj.a, hvbVar);
    }
}
