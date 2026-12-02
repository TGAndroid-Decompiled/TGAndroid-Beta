package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ff0 extends LinearLayout implements as7 {
    public final int a;
    public final stb b;
    public final TextView c;
    public final na6 d;
    public wj e;
    public final mo2[] f;
    public boolean h;
    public boolean n;

    public ff0(Context context, int i, wj wjVar, stb stbVar) {
        super(context);
        this.f = new mo2[1];
        this.a = i;
        this.b = stbVar;
        this.e = wjVar;
        setOrientation(1);
        setPadding(ol.M(18.0f), ol.M(9.0f), ol.M(18.0f), ol.M(9.0f));
        int M = ol.M(24.0f);
        int i2 = xtb.wj;
        Drawable b0 = xtb.b0(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        setBackground(b0);
        vub.j(this, b0, M2, null, stbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        vub.X(textView, xtb.yj, stbVar);
        textView.setGravity(17);
        addView(textView, tye.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        na6 na6Var = new na6(context, stbVar);
        this.d = na6Var;
        na6Var.setTextSize(1, 12.0f);
        na6Var.setText(ol.F2(ol.O2(pf6.M0(2131750066, null), -1, 0, new ef0(context, stbVar, (byte) 0), null), true, ol.M(2.6666667f), ol.M(1.0f)));
        na6Var.setGravity(17);
        addView(na6Var, tye.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = wj.b;
        setPadding(ol.M(14.0f), ol.M(7.0f), ol.M(12.0f), ol.M(7.0f));
        int M = ol.M(18.0f);
        int i = xtb.h5;
        stb stbVar = this.b;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        setBackground(b0);
        vub.j(this, b0, M2, null, stbVar);
        setElevation(ol.M(2.0f));
        int i2 = xtb.G6;
        TextView textView = this.c;
        vub.X(textView, i2, stbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        vj j;
        String b;
        wj wjVar = wj.b;
        if (!this.h && (!this.n || this.e != wjVar)) {
            j = c3b.u(this.a, this.e).p();
        } else {
            j = vj.j(c.D(this.a).A(), wjVar);
        }
        if (this.h) {
            this.c.setText(ol.F2(f5b.b1(true, pf6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, ol.M(2.0f), ol.M(0.5f)));
            return;
        }
        wj wjVar2 = this.e;
        if (wjVar2 == wj.a) {
            this.c.setText(f5b.b1(false, pf6.a0(null, null, 2131750067, pf6.E(j.a(), ',')), 0.6f, null));
            na6 na6Var = this.d;
            int i = xtb.xj;
            vub.X(na6Var, i, this.b);
            vub.G(this.d, i, this.b);
            this.d.setText(ol.F2(ol.O2(pf6.M0(2131750066, null), -1, 0, new e00(this, (byte) 9), null), true, ol.M(2.6666667f), ol.M(1.0f)));
        } else if (wjVar2 == wjVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(f5b.b1(true, ol.T2(pf6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(xtb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (j.c() * zg7.s1(this.a).l4.k.i * 100.0d), false));
            na6 na6Var2 = this.d;
            int i2 = xtb.yj;
            int i3 = xtb.wj;
            uub uubVar = vub.a;
            vub.m(na6Var2, i2, i3, 3, 0.33f, this.b);
            vub.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.z3) {
            if (i == es7.c4) {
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
        es7.f(i).b(this, es7.z3);
        es7.f(i).b(this, es7.D3);
        es7.f(i).b(this, es7.c4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        es7.f(i).n(this, es7.z3);
        es7.f(i).n(this, es7.D3);
        es7.f(i).n(this, es7.c4);
    }

    public ff0(int i, stb stbVar, Context context) {
        this(context, i, wj.a, stbVar);
    }
}
