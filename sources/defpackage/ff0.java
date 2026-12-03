package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ff0 extends LinearLayout implements zr7 {
    public final int a;
    public final rtb b;
    public final TextView c;
    public final ma6 d;
    public wj e;
    public final mo2[] f;
    public boolean h;
    public boolean n;

    public ff0(Context context, int i, wj wjVar, rtb rtbVar) {
        super(context);
        this.f = new mo2[1];
        this.a = i;
        this.b = rtbVar;
        this.e = wjVar;
        setOrientation(1);
        setPadding(ol.M(18.0f), ol.M(9.0f), ol.M(18.0f), ol.M(9.0f));
        int M = ol.M(24.0f);
        int i2 = wtb.wj;
        Drawable b0 = wtb.b0(M, wtb.v0(i2, rtbVar));
        qub M2 = uub.M(i2);
        setBackground(b0);
        uub.j(this, b0, M2, null, rtbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.yj, rtbVar);
        textView.setGravity(17);
        addView(textView, sye.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        ma6 ma6Var = new ma6(context, rtbVar);
        this.d = ma6Var;
        ma6Var.setTextSize(1, 12.0f);
        ma6Var.setText(ol.F2(ol.O2(of6.M0(2131750066, null), -1, 0, new ef0(context, rtbVar, (byte) 0), null), true, ol.M(2.6666667f), ol.M(1.0f)));
        ma6Var.setGravity(17);
        addView(ma6Var, sye.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = wj.b;
        setPadding(ol.M(14.0f), ol.M(7.0f), ol.M(12.0f), ol.M(7.0f));
        int M = ol.M(18.0f);
        int i = wtb.h5;
        rtb rtbVar = this.b;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        setBackground(b0);
        uub.j(this, b0, M2, null, rtbVar);
        setElevation(ol.M(2.0f));
        int i2 = wtb.G6;
        TextView textView = this.c;
        uub.X(textView, i2, rtbVar);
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
            j = b3b.u(this.a, this.e).p();
        } else {
            j = vj.j(c.D(this.a).A(), wjVar);
        }
        if (this.h) {
            this.c.setText(ol.F2(e5b.b1(true, of6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, ol.M(2.0f), ol.M(0.5f)));
            return;
        }
        wj wjVar2 = this.e;
        if (wjVar2 == wj.a) {
            this.c.setText(e5b.b1(false, of6.a0(null, null, 2131750067, of6.E(j.a(), ',')), 0.6f, null));
            ma6 ma6Var = this.d;
            int i = wtb.xj;
            uub.X(ma6Var, i, this.b);
            uub.G(this.d, i, this.b);
            this.d.setText(ol.F2(ol.O2(of6.M0(2131750066, null), -1, 0, new e00(this, (byte) 9), null), true, ol.M(2.6666667f), ol.M(1.0f)));
        } else if (wjVar2 == wjVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(e5b.b1(true, ol.T2(of6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(wtb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (j.c() * yg7.s1(this.a).l4.k.i * 100.0d), false));
            ma6 ma6Var2 = this.d;
            int i2 = wtb.yj;
            int i3 = wtb.wj;
            tub tubVar = uub.a;
            uub.m(ma6Var2, i2, i3, 3, 0.33f, this.b);
            uub.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.z3) {
            if (i == ds7.c4) {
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
        ds7.f(i).b(this, ds7.z3);
        ds7.f(i).b(this, ds7.D3);
        ds7.f(i).b(this, ds7.c4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.z3);
        ds7.f(i).n(this, ds7.D3);
        ds7.f(i).n(this, ds7.c4);
    }

    public ff0(int i, rtb rtbVar, Context context) {
        this(context, i, wj.a, rtbVar);
    }
}
