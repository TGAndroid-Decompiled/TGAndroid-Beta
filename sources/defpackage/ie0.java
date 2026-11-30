package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class ie0 extends LinearLayout implements ap7 {
    public final int a;
    public final kqb b;
    public final TextView c;
    public final s76 d;
    public oj e;
    public final fn2[] f;
    public boolean h;
    public boolean n;

    public ie0(Context context, int i, oj ojVar, kqb kqbVar) {
        super(context);
        this.f = new fn2[1];
        this.a = i;
        this.b = kqbVar;
        this.e = ojVar;
        setOrientation(1);
        setPadding(gl.M(18.0f), gl.M(9.0f), gl.M(18.0f), gl.M(9.0f));
        int M = gl.M(24.0f);
        int i2 = pqb.wj;
        Drawable b0 = pqb.b0(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        setBackground(b0);
        nrb.j(this, b0, M2, null, kqbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        nrb.X(textView, pqb.yj, kqbVar);
        textView.setGravity(17);
        addView(textView, que.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        s76 s76Var = new s76(context, kqbVar);
        this.d = s76Var;
        s76Var.setTextSize(1, 12.0f);
        s76Var.setText(gl.F2(gl.O2(sc6.M0(2131750066, null), -1, 0, new he0(context, kqbVar, (byte) 0), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        s76Var.setGravity(17);
        addView(s76Var, que.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = oj.b;
        setPadding(gl.M(14.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        int M = gl.M(18.0f);
        int i = pqb.h5;
        kqb kqbVar = this.b;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        setBackground(b0);
        nrb.j(this, b0, M2, null, kqbVar);
        setElevation(gl.M(2.0f));
        int i2 = pqb.G6;
        TextView textView = this.c;
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.C(i3).z() == 0) {
            c.C(i3).J();
        }
        b();
    }

    public final void b() {
        nj j;
        String b;
        oj ojVar = oj.b;
        if (!this.h && (!this.n || this.e != ojVar)) {
            j = wza.u(this.a, this.e).p();
        } else {
            j = nj.j(c.C(this.a).z(), ojVar);
        }
        if (this.h) {
            this.c.setText(gl.F2(b2b.a1(true, sc6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, gl.M(2.0f), gl.M(0.5f)));
            return;
        }
        oj ojVar2 = this.e;
        if (ojVar2 == oj.a) {
            this.c.setText(b2b.a1(false, sc6.a0(null, null, 2131750067, sc6.E(j.a(), ',')), 0.6f, null));
            s76 s76Var = this.d;
            int i = pqb.xj;
            nrb.X(s76Var, i, this.b);
            nrb.G(this.d, i, this.b);
            this.d.setText(gl.F2(gl.O2(sc6.M0(2131750066, null), -1, 0, new oz(this, (byte) 7), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        } else if (ojVar2 == ojVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(b2b.a1(true, gl.T2(sc6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(pqb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            di0.h();
            sb.append(di0.f("USD", 2, (long) (j.c() * ce7.s1(this.a).l4.k.i * 100.0d), false));
            s76 s76Var2 = this.d;
            int i2 = pqb.yj;
            int i3 = pqb.wj;
            mrb mrbVar = nrb.a;
            nrb.m(s76Var2, i2, i3, 3, 0.33f, this.b);
            nrb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ep7.A3) {
            if (i == ep7.d4) {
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
        ep7.f(i).b(this, ep7.A3);
        ep7.f(i).b(this, ep7.E3);
        ep7.f(i).b(this, ep7.d4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.A3);
        ep7.f(i).n(this, ep7.E3);
        ep7.f(i).n(this, ep7.d4);
    }

    public ie0(int i, kqb kqbVar, Context context) {
        this(context, i, oj.a, kqbVar);
    }
}
