package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class dh0 extends LinearLayout implements f38 {
    public final int a;
    public final h8c b;
    public final TextView c;
    public final vj6 d;
    public kl e;
    public final pr2[] f;
    public boolean h;
    public boolean n;

    public dh0(Context context, int i, kl klVar, h8c h8cVar) {
        super(context);
        this.f = new pr2[1];
        this.a = i;
        this.b = h8cVar;
        this.e = klVar;
        setOrientation(1);
        setPadding(cn.M(18.0f), cn.M(9.0f), cn.M(18.0f), cn.M(9.0f));
        int M = cn.M(24.0f);
        int i2 = l8c.oj;
        Drawable Z = l8c.Z(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        setBackground(Z);
        n9c.j(this, Z, M2, null, h8cVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        n9c.X(textView, l8c.qj, h8cVar);
        textView.setGravity(17);
        addView(textView, mgf.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.d = vj6Var;
        vj6Var.setTextSize(1, 12.0f);
        vj6Var.setText(cn.I2(cn.R2(xo6.M0(2131749994, null), -1, 0, new ch0(context, h8cVar, (byte) 0), null), true, cn.M(2.6666667f), cn.M(1.0f)));
        vj6Var.setGravity(17);
        addView(vj6Var, mgf.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = kl.b;
        setPadding(cn.M(14.0f), cn.M(7.0f), cn.M(12.0f), cn.M(7.0f));
        int M = cn.M(18.0f);
        int i = l8c.b5;
        h8c h8cVar = this.b;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        setBackground(Z);
        n9c.j(this, Z, M2, null, h8cVar);
        setElevation(cn.M(2.0f));
        int i2 = l8c.A6;
        TextView textView = this.c;
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        jl j;
        String b;
        kl klVar = kl.b;
        if (!this.h && (!this.n || this.e != klVar)) {
            j = ygb.u(this.a, this.e).p();
        } else {
            j = jl.j(c.F(this.a).C(), klVar);
        }
        if (this.h) {
            this.c.setText(cn.I2(djb.j1(true, xo6.a0(null, null, 2131749468, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, cn.M(2.0f), cn.M(0.5f)));
            return;
        }
        kl klVar2 = this.e;
        if (klVar2 == kl.a) {
            this.c.setText(djb.j1(false, xo6.a0(null, null, 2131749995, xo6.E(j.a(), ',')), 0.6f, null));
            vj6 vj6Var = this.d;
            int i = l8c.pj;
            n9c.X(vj6Var, i, this.b);
            n9c.G(this.d, i, this.b);
            this.d.setText(cn.I2(cn.R2(xo6.M0(2131749994, null), -1, 0, new h00(this, (byte) 12), null), true, cn.M(2.6666667f), cn.M(1.0f)));
        } else if (klVar2 == klVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(djb.j1(true, cn.W2(xo6.a0(null, null, 2131749993, b)), 0.6f, this.f));
            this.f[0].a(l8c.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (j.c() * pq7.v1(this.a).r4.k.i * 100.0d), false));
            vj6 vj6Var2 = this.d;
            int i2 = l8c.qj;
            int i3 = l8c.oj;
            m9c m9cVar = n9c.a;
            n9c.m(vj6Var2, i2, i3, 3, 0.33f, this.b);
            n9c.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.E3) {
            if (i == j38.i4) {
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
        j38.f(i).b(this, j38.E3);
        j38.f(i).b(this, j38.I3);
        j38.f(i).b(this, j38.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.E3);
        j38.f(i).n(this, j38.I3);
        j38.f(i).n(this, j38.i4);
    }

    public dh0(int i, h8c h8cVar, Context context) {
        this(context, i, kl.a, h8cVar);
    }
}
