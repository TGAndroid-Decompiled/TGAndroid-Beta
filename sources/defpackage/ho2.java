package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ho2 extends sz0 {
    public final byte R1 = 1;
    public Object S1;
    public Object T1;

    public ho2(Context context, iqb iqbVar, Runnable runnable) {
        super(2, 0, (wue) null, context, false);
        int i;
        int i2;
        this.D1 = pm.M(30.0f);
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(130.0f) + pm.n);
        this.m1.setClipToPadding(false);
        k61 k61Var = new k61(this.K0, context, true);
        k61Var.setText(rf6.M0(2131752532, null));
        k61Var.e();
        k61Var.f();
        k61Var.setOnClickListener(new d81(this, (byte) 20));
        boolean V = gd2.V(iqbVar);
        k61 k61Var2 = new k61(this.K0, context, true);
        if (V) {
            i = 2131751847;
        } else {
            i = 2131751845;
        }
        k61Var2.setText(rf6.M0(i, null));
        k61Var2.f();
        k61Var2.setOnClickListener(new sc1(this, runnable, (byte) 22));
        ah2 ah2Var = new ah2(context, (byte) 3);
        TextView textView = (TextView) ah2Var.d;
        TextView textView2 = (TextView) ah2Var.c;
        this.S1 = ah2Var;
        ah2Var.setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(17.0f));
        ((wf0) ah2Var.b).g(iqbVar, new nd0(iqbVar));
        textView2.setText(nth.l(iqbVar));
        int i4 = ave.A6;
        bwe.X(textView2, i4, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new fn2(2131231955, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751848;
        } else {
            i2 = 2131751846;
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i2, null));
        bwe.X(textView, i4, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(k61Var2, g2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(70.0f) + pm.n));
        this.b.addView(k61Var, g2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
        ((kgf) this.T1).O(false);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        switch (this.R1) {
            case 0:
                kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new z82(this, (byte) 8), this.K0);
                this.T1 = kgfVar;
                kgfVar.r = false;
                return kgfVar;
            default:
                v84 v84Var = new v84(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 28), this.K0, (byte) 0);
                this.S1 = v84Var;
                return v84Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.R1) {
            case 0:
                return null;
            default:
                return rf6.M0(2131750783, null);
        }
    }

    public ho2(Context context) {
        super(context, (e) null, false, false, (wue) null);
        this.t1 = 0.1f;
        D();
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        t1b t1bVar = new t1b(context, 70, 0);
        frameLayout.addView(t1bVar, g2i.c(-1.0f, -1));
        vv4 vv4Var = new vv4(context, 1, 2);
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        vv4Var.setStarParticlesView(t1bVar);
        frameLayout.addView(vv4Var, g2i.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        vv4Var.setPaused(false);
        linearLayout.addView(frameLayout, g2i.c(150.0f, -1));
        TextView textView = new TextView(context);
        os2.t(textView, 1, 20.0f);
        int i2 = ave.d5;
        bwe.X(textView, i2, this.K0);
        dd8.o(textView, 17, null, 2131750783);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        bwe.X(l, i2, this.K0);
        dd8.o(l, 17, null, 2131750782);
        linearLayout.addView(l, g2i.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        k61 k61Var = new k61(this.K0, context, true);
        k61Var.i(rf6.M0(2131750792, null), false, true);
        k61Var.setOnClickListener(new dg3(this, (byte) 11));
        frameLayout2.addView(k61Var, g2i.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        bwe.h(ave.b5, null, frameLayout2);
        this.b.addView(frameLayout2, g2i.e(-1, -2, 87));
        ((v84) this.S1).O(false);
    }
}
