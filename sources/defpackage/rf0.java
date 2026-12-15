package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class rf0 extends LinearLayout implements ov7 {
    public final int a;
    public final ayb b;
    public final TextView c;
    public final gd6 d;
    public jk e;
    public final ip2[] f;
    public boolean h;
    public boolean n;

    public rf0(Context context, int i, jk jkVar, ayb aybVar) {
        super(context);
        this.f = new ip2[1];
        this.a = i;
        this.b = aybVar;
        this.e = jkVar;
        setOrientation(1);
        setPadding(bm.M(18.0f), bm.M(9.0f), bm.M(18.0f), bm.M(9.0f));
        int M = bm.M(24.0f);
        int i2 = eyb.oj;
        Drawable Y = eyb.Y(M, eyb.u0(i2, aybVar));
        czb M2 = gzb.M(i2);
        setBackground(Y);
        gzb.j(this, Y, M2, null, aybVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        gzb.X(textView, eyb.qj, aybVar);
        textView.setGravity(17);
        addView(textView, j3f.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        gd6 gd6Var = new gd6(context, aybVar);
        this.d = gd6Var;
        gd6Var.setTextSize(1, 12.0f);
        gd6Var.setText(bm.H2(bm.Q2(ii6.M0(2131750064, null), -1, 0, new qf0(context, aybVar, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        gd6Var.setGravity(17);
        addView(gd6Var, j3f.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = jk.b;
        setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(12.0f), bm.M(7.0f));
        int M = bm.M(18.0f);
        int i = eyb.b5;
        ayb aybVar = this.b;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        setBackground(Y);
        gzb.j(this, Y, M2, null, aybVar);
        setElevation(bm.M(2.0f));
        int i2 = eyb.A6;
        TextView textView = this.c;
        gzb.X(textView, i2, aybVar);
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
            j = e7b.u(this.a, this.e).p();
        } else {
            j = ik.j(c.D(this.a).A(), jkVar);
        }
        if (this.h) {
            this.c.setText(bm.H2(k9b.c1(true, ii6.a0(null, null, 2131749538, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, bm.M(2.0f), bm.M(0.5f)));
            return;
        }
        jk jkVar2 = this.e;
        if (jkVar2 == jk.a) {
            this.c.setText(k9b.c1(false, ii6.a0(null, null, 2131750065, ii6.E(j.a(), ',')), 0.6f, null));
            gd6 gd6Var = this.d;
            int i = eyb.pj;
            gzb.X(gd6Var, i, this.b);
            gzb.G(this.d, i, this.b);
            this.d.setText(bm.H2(bm.Q2(ii6.M0(2131750064, null), -1, 0, new uz(this, (byte) 10), null), true, bm.M(2.6666667f), bm.M(1.0f)));
        } else if (jkVar2 == jkVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(k9b.c1(true, bm.V2(ii6.a0(null, null, 2131750063, b)), 0.6f, this.f));
            this.f[0].a(eyb.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (j.c() * mj7.s1(this.a).n4.k.i * 100.0d), false));
            gd6 gd6Var2 = this.d;
            int i2 = eyb.qj;
            int i3 = eyb.oj;
            fzb fzbVar = gzb.a;
            gzb.m(gd6Var2, i2, i3, 3, 0.33f, this.b);
            gzb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != sv7.B3) {
            if (i == sv7.e4) {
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
        sv7.f(i).b(this, sv7.B3);
        sv7.f(i).b(this, sv7.F3);
        sv7.f(i).b(this, sv7.e4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        sv7.f(i).n(this, sv7.B3);
        sv7.f(i).n(this, sv7.F3);
        sv7.f(i).n(this, sv7.e4);
    }

    public rf0(int i, ayb aybVar, Context context) {
        this(context, i, jk.a, aybVar);
    }
}
