package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class se0 extends LinearLayout implements gr7 {
    public final int a;
    public final vsb b;
    public final TextView c;
    public final t96 d;
    public oj e;
    public final zn2[] f;
    public boolean h;
    public boolean n;

    public se0(Context context, int i, oj ojVar, vsb vsbVar) {
        super(context);
        this.f = new zn2[1];
        this.a = i;
        this.b = vsbVar;
        this.e = ojVar;
        setOrientation(1);
        setPadding(gl.M(18.0f), gl.M(9.0f), gl.M(18.0f), gl.M(9.0f));
        int M = gl.M(24.0f);
        int i2 = zsb.wj;
        Drawable b0 = zsb.b0(M, zsb.v0(i2, vsbVar));
        ttb M2 = xtb.M(i2);
        setBackground(b0);
        xtb.j(this, b0, M2, null, vsbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        xtb.X(textView, zsb.yj, vsbVar);
        textView.setGravity(17);
        addView(textView, rxe.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        t96 t96Var = new t96(context, vsbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 12.0f);
        t96Var.setText(gl.F2(gl.O2(ue6.M0(2131750066, null), -1, 0, new re0(context, vsbVar, (byte) 0), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        t96Var.setGravity(17);
        addView(t96Var, rxe.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = oj.b;
        setPadding(gl.M(14.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        int M = gl.M(18.0f);
        int i = zsb.h5;
        vsb vsbVar = this.b;
        ShapeDrawable b0 = zsb.b0(M, zsb.v0(i, vsbVar));
        ttb M2 = xtb.M(i);
        setBackground(b0);
        xtb.j(this, b0, M2, null, vsbVar);
        setElevation(gl.M(2.0f));
        int i2 = zsb.G6;
        TextView textView = this.c;
        xtb.X(textView, i2, vsbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        nj j;
        String b;
        oj ojVar = oj.b;
        if (!this.h && (!this.n || this.e != ojVar)) {
            j = f2b.u(this.a, this.e).p();
        } else {
            j = nj.j(c.D(this.a).A(), ojVar);
        }
        if (this.h) {
            this.c.setText(gl.F2(i4b.a1(true, ue6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, gl.M(2.0f), gl.M(0.5f)));
            return;
        }
        oj ojVar2 = this.e;
        if (ojVar2 == oj.a) {
            this.c.setText(i4b.a1(false, ue6.a0(null, null, 2131750067, ue6.E(j.a(), ',')), 0.6f, null));
            t96 t96Var = this.d;
            int i = zsb.xj;
            xtb.X(t96Var, i, this.b);
            xtb.G(this.d, i, this.b);
            this.d.setText(gl.F2(gl.O2(ue6.M0(2131750066, null), -1, 0, new rz(this, (byte) 9), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        } else if (ojVar2 == ojVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(i4b.a1(true, gl.T2(ue6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(zsb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (j.c() * fg7.s1(this.a).l4.k.i * 100.0d), false));
            t96 t96Var2 = this.d;
            int i2 = zsb.yj;
            int i3 = zsb.wj;
            wtb wtbVar = xtb.a;
            xtb.m(t96Var2, i2, i3, 3, 0.33f, this.b);
            xtb.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != kr7.z3) {
            if (i == kr7.c4) {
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
        kr7.f(i).b(this, kr7.z3);
        kr7.f(i).b(this, kr7.D3);
        kr7.f(i).b(this, kr7.c4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        kr7.f(i).n(this, kr7.z3);
        kr7.f(i).n(this, kr7.D3);
        kr7.f(i).n(this, kr7.c4);
    }

    public se0(int i, vsb vsbVar, Context context) {
        this(context, i, oj.a, vsbVar);
    }
}
