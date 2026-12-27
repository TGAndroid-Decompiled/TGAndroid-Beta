package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ah0 extends LinearLayout implements a38 {
    public final int a;
    public final krd b;
    public final TextView c;
    public final pj6 d;
    public il e;
    public final hr2[] f;
    public boolean h;
    public boolean n;

    public ah0(Context context, int i, il ilVar, krd krdVar) {
        super(context);
        this.f = new hr2[1];
        this.a = i;
        this.b = krdVar;
        this.e = ilVar;
        setOrientation(1);
        setPadding(an.M(18.0f), an.M(9.0f), an.M(18.0f), an.M(9.0f));
        int M = an.M(24.0f);
        int i2 = ord.oj;
        Drawable Z = ord.Z(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        setBackground(Z);
        qsd.j(this, Z, M2, null, krdVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, ord.qj, krdVar);
        textView.setGravity(17);
        addView(textView, tzg.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        pj6 pj6Var = new pj6(context, krdVar);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 12.0f);
        pj6Var.setText(an.J2(an.S2(qo6.M0(2131749993, null), -1, 0, new zg0(context, krdVar, (byte) 0), null), true, an.M(2.6666667f), an.M(1.0f)));
        pj6Var.setGravity(17);
        addView(pj6Var, tzg.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = il.b;
        setPadding(an.M(14.0f), an.M(7.0f), an.M(12.0f), an.M(7.0f));
        int M = an.M(18.0f);
        int i = ord.b5;
        krd krdVar = this.b;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        setBackground(Z);
        qsd.j(this, Z, M2, null, krdVar);
        setElevation(an.M(2.0f));
        int i2 = ord.A6;
        TextView textView = this.c;
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        hl j;
        String b;
        il ilVar = il.b;
        if (!this.h && (!this.n || this.e != ilVar)) {
            j = sgb.u(this.a, this.e).p();
        } else {
            j = hl.j(c.F(this.a).C(), ilVar);
        }
        if (this.h) {
            this.c.setText(an.J2(wib.j1(true, qo6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, an.M(2.0f), an.M(0.5f)));
            return;
        }
        il ilVar2 = this.e;
        if (ilVar2 == il.a) {
            this.c.setText(wib.j1(false, qo6.a0(null, null, 2131749994, qo6.E(j.a(), ',')), 0.6f, null));
            pj6 pj6Var = this.d;
            int i = ord.pj;
            qsd.X(pj6Var, i, this.b);
            qsd.G(this.d, i, this.b);
            this.d.setText(an.J2(an.S2(qo6.M0(2131749993, null), -1, 0, new f00(this, (byte) 12), null), true, an.M(2.6666667f), an.M(1.0f)));
        } else if (ilVar2 == ilVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(wib.j1(true, an.X2(qo6.a0(null, null, 2131749992, b)), 0.6f, this.f));
            this.f[0].a(ord.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (j.c() * kq7.w1(this.a).r4.k.i * 100.0d), false));
            pj6 pj6Var2 = this.d;
            int i2 = ord.qj;
            int i3 = ord.oj;
            psd psdVar = qsd.a;
            qsd.m(pj6Var2, i2, i3, 3, 0.33f, this.b);
            qsd.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.E3) {
            if (i == e38.i4) {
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
        e38.f(i).b(this, e38.E3);
        e38.f(i).b(this, e38.I3);
        e38.f(i).b(this, e38.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        e38.f(i).n(this, e38.E3);
        e38.f(i).n(this, e38.I3);
        e38.f(i).n(this, e38.i4);
    }

    public ah0(int i, krd krdVar, Context context) {
        this(context, i, il.a, krdVar);
    }
}
