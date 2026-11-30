package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ie0 extends LinearLayout implements hq7 {
    public final int a;
    public final trb b;
    public final TextView c;
    public final v86 d;
    public pj e;
    public final gn2[] f;
    public boolean h;
    public boolean n;

    public ie0(Context context, int i, pj pjVar, trb trbVar) {
        super(context);
        this.f = new gn2[1];
        this.a = i;
        this.b = trbVar;
        this.e = pjVar;
        setOrientation(1);
        setPadding(hl.M(18.0f), hl.M(9.0f), hl.M(18.0f), hl.M(9.0f));
        int M = hl.M(24.0f);
        int i2 = xrb.wj;
        Drawable b0 = xrb.b0(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        setBackground(b0);
        vsb.j(this, b0, M2, null, trbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        vsb.X(textView, xrb.yj, trbVar);
        textView.setGravity(17);
        addView(textView, rwe.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        v86 v86Var = new v86(context, trbVar);
        this.d = v86Var;
        v86Var.setTextSize(1, 12.0f);
        v86Var.setText(hl.F2(hl.O2(xd6.M0(2131750066, null), -1, 0, new he0(context, trbVar, (byte) 0), null), true, hl.M(2.6666667f), hl.M(1.0f)));
        v86Var.setGravity(17);
        addView(v86Var, rwe.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = pj.b;
        setPadding(hl.M(14.0f), hl.M(7.0f), hl.M(12.0f), hl.M(7.0f));
        int M = hl.M(18.0f);
        int i = xrb.h5;
        trb trbVar = this.b;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        setBackground(b0);
        vsb.j(this, b0, M2, null, trbVar);
        setElevation(hl.M(2.0f));
        int i2 = xrb.G6;
        TextView textView = this.c;
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        oj j;
        String b;
        pj pjVar = pj.b;
        if (!this.h && (!this.n || this.e != pjVar)) {
            j = e1b.u(this.a, this.e).p();
        } else {
            j = oj.j(c.D(this.a).A(), pjVar);
        }
        if (this.h) {
            this.c.setText(hl.F2(h3b.a1(true, xd6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, hl.M(2.0f), hl.M(0.5f)));
            return;
        }
        pj pjVar2 = this.e;
        if (pjVar2 == pj.a) {
            this.c.setText(h3b.a1(false, xd6.a0(null, null, 2131750067, xd6.E(j.a(), ',')), 0.6f, null));
            v86 v86Var = this.d;
            int i = xrb.xj;
            vsb.X(v86Var, i, this.b);
            vsb.G(this.d, i, this.b);
            this.d.setText(hl.F2(hl.O2(xd6.M0(2131750066, null), -1, 0, new oz(this, (byte) 7), null), true, hl.M(2.6666667f), hl.M(1.0f)));
        } else if (pjVar2 == pjVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(h3b.a1(true, hl.T2(xd6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(xrb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            di0.h();
            sb.append(di0.f("USD", 2, (long) (j.c() * ef7.s1(this.a).l4.k.i * 100.0d), false));
            v86 v86Var2 = this.d;
            int i2 = xrb.yj;
            int i3 = xrb.wj;
            usb usbVar = vsb.a;
            vsb.m(v86Var2, i2, i3, 3, 0.33f, this.b);
            vsb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.z3) {
            if (i == lq7.c4) {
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
        lq7.f(i).b(this, lq7.z3);
        lq7.f(i).b(this, lq7.D3);
        lq7.f(i).b(this, lq7.c4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.z3);
        lq7.f(i).n(this, lq7.D3);
        lq7.f(i).n(this, lq7.c4);
    }

    public ie0(int i, trb trbVar, Context context) {
        this(context, i, pj.a, trbVar);
    }
}
