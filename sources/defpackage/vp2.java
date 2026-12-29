package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class vp2 extends d01 {
    public final byte R1 = 1;
    public Object S1;
    public Object T1;

    public vp2(Context context, bxb bxbVar, Runnable runnable) {
        super(2, 0, (ule) null, context, false);
        int i;
        int i2;
        this.D1 = nm.M(30.0f);
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(130.0f) + nm.n);
        this.m1.setClipToPadding(false);
        w61 w61Var = new w61(this.K0, context, true);
        w61Var.setText(fj6.M0(2131752532, null));
        w61Var.e();
        w61Var.f();
        w61Var.setOnClickListener(new p81(this, (byte) 20));
        boolean V = qe2.V(bxbVar);
        w61 w61Var2 = new w61(this.K0, context, true);
        if (V) {
            i = 2131751847;
        } else {
            i = 2131751845;
        }
        w61Var2.setText(fj6.M0(i, null));
        w61Var2.f();
        w61Var2.setOnClickListener(new hd1(this, runnable, (byte) 23));
        ni2 ni2Var = new ni2(context, (byte) 3);
        TextView textView = (TextView) ni2Var.d;
        TextView textView2 = (TextView) ni2Var.c;
        this.S1 = ni2Var;
        ni2Var.setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(17.0f));
        ((cg0) ni2Var.b).g(bxbVar, new sd0(bxbVar));
        textView2.setText(gj3.l(bxbVar));
        int i4 = yle.A6;
        ane.X(textView2, i4, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new to2(2131231955, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751848;
        } else {
            i2 = 2131751846;
        }
        spannableStringBuilder.append((CharSequence) fj6.M0(i2, null));
        ane.X(textView, i4, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(w61Var2, euh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(70.0f) + nm.n));
        this.b.addView(w61Var, euh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
        ((f8f) this.T1).O(false);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        switch (this.R1) {
            case 0:
                f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new ga2(this, (byte) 8), this.K0);
                this.T1 = f8fVar;
                f8fVar.r = false;
                return f8fVar;
            default:
                wa4 wa4Var = new wa4(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 28), this.K0, (byte) 0);
                this.S1 = wa4Var;
                return wa4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return null;
            default:
                return fj6.M0(2131750783, null);
        }
    }

    public vp2(Context context) {
        super(context, (e) null, false, false, (ule) null);
        this.t1 = 0.1f;
        D();
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        r8b r8bVar = new r8b(context, 70, 0);
        frameLayout.addView(r8bVar, euh.c(-1.0f, -1));
        ly4 ly4Var = new ly4(context, 1, 2);
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        ly4Var.setStarParticlesView(r8bVar);
        frameLayout.addView(ly4Var, euh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ly4Var.setPaused(false);
        linearLayout.addView(frameLayout, euh.c(150.0f, -1));
        TextView textView = new TextView(context);
        eu2.t(textView, 1, 20.0f);
        int i2 = yle.d5;
        ane.X(textView, i2, this.K0);
        y69.p(textView, 17, null, 2131750783);
        TextView l = y69.l(linearLayout, textView, euh.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        ane.X(l, i2, this.K0);
        y69.p(l, 17, null, 2131750782);
        linearLayout.addView(l, euh.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        w61 w61Var = new w61(this.K0, context, true);
        w61Var.i(fj6.M0(2131750792, null), false, true);
        w61Var.setOnClickListener(new uh3(this, (byte) 11));
        frameLayout2.addView(w61Var, euh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        ane.h(yle.b5, null, frameLayout2);
        this.b.addView(frameLayout2, euh.e(-1, -2, 87));
        ((wa4) this.S1).O(false);
    }
}
