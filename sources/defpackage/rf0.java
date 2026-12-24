package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class rf0 extends LinearLayout implements tw7 {
    public final int a;
    public final k0c b;
    public final TextView c;
    public final ud6 d;
    public jk e;
    public final gp2[] f;
    public boolean h;
    public boolean n;

    public rf0(Context context, int i, jk jkVar, k0c k0cVar) {
        super(context);
        this.f = new gp2[1];
        this.a = i;
        this.b = k0cVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = p0c.oj;
        Drawable Z = p0c.Z(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        setBackground(Z);
        r1c.j(this, Z, M2, null, k0cVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        r1c.X(textView, p0c.qj, k0cVar);
        textView.setGravity(17);
        addView(textView, o6f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.d = ud6Var;
        ud6Var.setTextSize(1, 12.0f);
        ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131750027, null), -1, 0, new qf0(context, k0cVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        ud6Var.setGravity(17);
        addView(ud6Var, o6f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = p0c.b5;
        k0c k0cVar = this.b;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        setBackground(Z);
        r1c.j(this, Z, M2, null, k0cVar);
        setElevation(bm.M(2.0f));
        int i2 = p0c.A6;
        TextView textView = this.c;
        r1c.X(textView, i2, k0cVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        ik j;
        String b;
        jk jkVar = jk.b;
        if (!this.h && (!this.n || this.e != jkVar)) {
            j = a9b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.F(this.a).C(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.I2(fbb.c1(true, wi6.a0(null, null, 2131749501, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(fbb.c1(false, wi6.a0(null, null, 2131750028, wi6.E(j.a(), ',')), 0.6f, null));
            ud6 ud6Var = this.d;
            int i = p0c.pj;
            r1c.X(ud6Var, i, this.b);
            r1c.G(this.d, i, this.b);
            this.d.setText(bm.I2(bm.R2(wi6.M0(2131750027, null), -1, 0, new vz(this, (byte) 10), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(fbb.c1(true, bm.W2(wi6.a0(null, null, 2131750026, b)), 0.6f, this.f));
            this.f[0].a(p0c.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * pk7.u1(this.a).n4.k.i * 100.0d), false));
            ud6 ud6Var2 = this.d;
            int i2 = p0c.qj;
            int i3 = p0c.oj;
            q1c q1cVar = r1c.a;
            r1c.m(ud6Var2, i2, i3, 3, 0.33f, this.b);
            r1c.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.E3) {
            if (i == xw7.h4) {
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
        xw7.f(i).b(this, xw7.E3);
        xw7.f(i).b(this, xw7.I3);
        xw7.f(i).b(this, xw7.h4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        xw7.f(i).n(this, xw7.E3);
        xw7.f(i).n(this, xw7.I3);
        xw7.f(i).n(this, xw7.h4);
    }

    public rf0(int i, k0c k0cVar, Context context) {
        this(context, i, jk.a, k0cVar);
    }
}
