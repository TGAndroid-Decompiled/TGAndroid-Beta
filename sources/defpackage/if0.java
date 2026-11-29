package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class if0 extends LinearLayout implements kp7 {
    public final int a;
    public final wqb b;
    public final TextView c;
    public final n86 d;
    public pk e;
    public final do2[] f;
    public boolean h;
    public boolean n;

    public if0(Context context, int i, pk pkVar, wqb wqbVar) {
        super(context);
        this.f = new do2[1];
        this.a = i;
        this.b = wqbVar;
        this.e = pkVar;
        setOrientation(1);
        setPadding(hm.L(18.0f), hm.L(9.0f), hm.L(18.0f), hm.L(9.0f));
        int L = hm.L(24.0f);
        int i2 = brb.wj;
        Drawable b0 = brb.b0(L, brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        setBackground(b0);
        asb.j(this, b0, M, null, wqbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        asb.X(textView, brb.yj, wqbVar);
        textView.setGravity(17);
        addView(textView, dve.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        n86 n86Var = new n86(context, wqbVar);
        this.d = n86Var;
        n86Var.setTextSize(1, 12.0f);
        n86Var.setText(hm.E2(hm.N2(nd6.M0(2131750042, null), -1, 0, new hf0(context, wqbVar, (byte) 0), null), true, hm.L(2.6666667f), hm.L(1.0f)));
        n86Var.setGravity(17);
        addView(n86Var, dve.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = pk.b;
        setPadding(hm.L(14.0f), hm.L(7.0f), hm.L(12.0f), hm.L(7.0f));
        int L = hm.L(18.0f);
        int i = brb.h5;
        wqb wqbVar = this.b;
        ShapeDrawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        setBackground(b0);
        asb.j(this, b0, M, null, wqbVar);
        setElevation(hm.L(2.0f));
        int i2 = brb.G6;
        TextView textView = this.c;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.C(i3).z() == 0) {
            c.C(i3).J();
        }
        b();
    }

    public final void b() {
        ok j;
        String b;
        pk pkVar = pk.b;
        if (!this.h && (!this.n || this.e != pkVar)) {
            j = e0b.u(this.a, this.e).p();
        } else {
            j = ok.j(c.C(this.a).z(), pkVar);
        }
        if (this.h) {
            this.c.setText(hm.E2(h2b.b1(true, nd6.a0(null, null, 2131749539, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, hm.L(2.0f), hm.L(0.5f)));
            return;
        }
        pk pkVar2 = this.e;
        if (pkVar2 == pk.a) {
            this.c.setText(h2b.b1(false, nd6.a0(null, null, 2131750043, nd6.E(j.a(), ',')), 0.6f, null));
            n86 n86Var = this.d;
            int i = brb.xj;
            asb.X(n86Var, i, this.b);
            asb.G(this.d, i, this.b);
            this.d.setText(hm.E2(hm.N2(nd6.M0(2131750042, null), -1, 0, new f00(this, (byte) 9), null), true, hm.L(2.6666667f), hm.L(1.0f)));
        } else if (pkVar2 == pkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(h2b.b1(true, hm.S2(nd6.a0(null, null, 2131750041, b)), 0.6f, this.f));
            this.f[0].a(brb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dj0.h();
            sb.append(dj0.f("USD", 2, (long) (j.c() * ye7.t1(this.a).m4.k.i * 100.0d), false));
            n86 n86Var2 = this.d;
            int i2 = brb.yj;
            int i3 = brb.wj;
            zrb zrbVar = asb.a;
            asb.m(n86Var2, i2, i3, 3, 0.33f, this.b);
            asb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.z3) {
            if (i == op7.d4) {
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
        op7.f(i).b(this, op7.z3);
        op7.f(i).b(this, op7.D3);
        op7.f(i).b(this, op7.d4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.z3);
        op7.f(i).n(this, op7.D3);
        op7.f(i).n(this, op7.d4);
    }

    public if0(int i, wqb wqbVar, Context context) {
        this(context, i, pk.a, wqbVar);
    }
}
