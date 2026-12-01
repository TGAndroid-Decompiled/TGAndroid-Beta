package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;
public final class se0 extends LinearLayout implements kr7 {
    public final int a;
    public final atb b;
    public final TextView c;
    public final t96 d;
    public oj e;
    public final zn2[] f;
    public boolean h;
    public boolean n;

    public se0(Context context, int i, oj ojVar, atb atbVar) {
        super(context);
        this.f = new zn2[1];
        this.a = i;
        this.b = atbVar;
        this.e = ojVar;
        setOrientation(1);
        setPadding(gl.M(18.0f), gl.M(9.0f), gl.M(18.0f), gl.M(9.0f));
        int M = gl.M(24.0f);
        int i2 = etb.wj;
        Drawable b0 = etb.b0(M, etb.v0(i2, atbVar));
        ytb M2 = cub.M(i2);
        setBackground(b0);
        cub.j(this, b0, M2, null, atbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        cub.X(textView, etb.yj, atbVar);
        textView.setGravity(17);
        addView(textView, vxe.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        t96 t96Var = new t96(context, atbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 12.0f);
        t96Var.setText(gl.F2(gl.O2(ue6.M0(2131750066, null), -1, 0, new re0(context, atbVar, (byte) 0), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        t96Var.setGravity(17);
        addView(t96Var, vxe.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = oj.b;
        setPadding(gl.M(14.0f), gl.M(7.0f), gl.M(12.0f), gl.M(7.0f));
        int M = gl.M(18.0f);
        int i = etb.h5;
        atb atbVar = this.b;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        setBackground(b0);
        cub.j(this, b0, M2, null, atbVar);
        setElevation(gl.M(2.0f));
        int i2 = etb.G6;
        TextView textView = this.c;
        cub.X(textView, i2, atbVar);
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
            j = j2b.u(this.a, this.e).p();
        } else {
            j = nj.j(c.D(this.a).A(), ojVar);
        }
        if (this.h) {
            this.c.setText(gl.F2(m4b.b1(true, ue6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, gl.M(2.0f), gl.M(0.5f)));
            return;
        }
        oj ojVar2 = this.e;
        if (ojVar2 == oj.a) {
            this.c.setText(m4b.b1(false, ue6.a0(null, null, 2131750067, ue6.E(j.a(), ',')), 0.6f, null));
            t96 t96Var = this.d;
            int i = etb.xj;
            cub.X(t96Var, i, this.b);
            cub.G(this.d, i, this.b);
            this.d.setText(gl.F2(gl.O2(ue6.M0(2131750066, null), -1, 0, new rz(this, (byte) 9), null), true, gl.M(2.6666667f), gl.M(1.0f)));
        } else if (ojVar2 == ojVar) {
            TextView textView = this.c;
            if (this.n) {
                b = j.o(2).d();
            } else {
                b = j.b();
            }
            textView.setText(m4b.b1(true, gl.T2(ue6.a0(null, null, 2131750065, b)), 0.6f, this.f));
            this.f[0].a(etb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (j.c() * fg7.s1(this.a).l4.k.i * 100.0d), false));
            t96 t96Var2 = this.d;
            int i2 = etb.yj;
            int i3 = etb.wj;
            bub bubVar = cub.a;
            cub.m(t96Var2, i2, i3, 3, 0.33f, this.b);
            cub.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.z3) {
            if (i == or7.c4) {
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
        or7.f(i).b(this, or7.z3);
        or7.f(i).b(this, or7.D3);
        or7.f(i).b(this, or7.c4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        or7.f(i).n(this, or7.z3);
        or7.f(i).n(this, or7.D3);
        or7.f(i).n(this, or7.c4);
    }

    public se0(int i, atb atbVar, Context context) {
        this(context, i, oj.a, atbVar);
    }
}
