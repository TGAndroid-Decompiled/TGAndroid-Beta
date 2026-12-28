package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class up2 extends d01 {
    public final byte R1 = 1;
    public Object S1;
    public Object T1;

    public up2(Context context, tub tubVar, Runnable runnable) {
        super(2, 0, (wie) null, context, false);
        int i;
        int i2;
        this.D1 = nm.M(30.0f);
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(130.0f) + nm.n);
        this.m1.setClipToPadding(false);
        v61 v61Var = new v61(this.K0, context, true);
        v61Var.setText(ki6.M0(2131752532, null));
        v61Var.e();
        v61Var.f();
        v61Var.setOnClickListener(new o81(this, (byte) 20));
        boolean V = pe2.V(tubVar);
        v61 v61Var2 = new v61(this.K0, context, true);
        if (V) {
            i = 2131751847;
        } else {
            i = 2131751845;
        }
        v61Var2.setText(ki6.M0(i, null));
        v61Var2.f();
        v61Var2.setOnClickListener(new gd1(this, runnable, (byte) 23));
        mi2 mi2Var = new mi2(context, (byte) 3);
        TextView textView = (TextView) mi2Var.d;
        TextView textView2 = (TextView) mi2Var.c;
        this.S1 = mi2Var;
        mi2Var.setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(17.0f));
        ((cg0) mi2Var.b).g(tubVar, new sd0(tubVar));
        textView2.setText(fj3.l(tubVar));
        int i4 = aje.A6;
        cke.X(textView2, i4, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new so2(2131231955, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751848;
        } else {
            i2 = 2131751846;
        }
        spannableStringBuilder.append((CharSequence) ki6.M0(i2, null));
        cke.X(textView, i4, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(v61Var2, nqh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(70.0f) + nm.n));
        this.b.addView(v61Var, nqh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
        ((o4f) this.T1).O(false);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        switch (this.R1) {
            case 0:
                o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new fa2(this, (byte) 8), this.K0);
                this.T1 = o4fVar;
                o4fVar.r = false;
                return o4fVar;
            default:
                va4 va4Var = new va4(kf9Var, getContext(), this.a, 0, true, new fa2(this, (byte) 28), this.K0, (byte) 0);
                this.S1 = va4Var;
                return va4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return null;
            default:
                return ki6.M0(2131750783, null);
        }
    }

    public up2(Context context) {
        super(context, (e) null, false, false, (wie) null);
        this.t1 = 0.1f;
        D();
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        y6b y6bVar = new y6b(context, 70, 0);
        frameLayout.addView(y6bVar, nqh.c(-1.0f, -1));
        ky4 ky4Var = new ky4(context, 1, 2);
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        ky4Var.setStarParticlesView(y6bVar);
        frameLayout.addView(ky4Var, nqh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ky4Var.setPaused(false);
        linearLayout.addView(frameLayout, nqh.c(150.0f, -1));
        TextView textView = new TextView(context);
        du2.t(textView, 1, 20.0f);
        int i2 = aje.d5;
        cke.X(textView, i2, this.K0);
        g59.p(textView, 17, null, 2131750783);
        TextView l = g59.l(linearLayout, textView, nqh.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        cke.X(l, i2, this.K0);
        g59.p(l, 17, null, 2131750782);
        linearLayout.addView(l, nqh.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        v61 v61Var = new v61(this.K0, context, true);
        v61Var.i(ki6.M0(2131750792, null), false, true);
        v61Var.setOnClickListener(new th3(this, (byte) 11));
        frameLayout2.addView(v61Var, nqh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        cke.h(aje.b5, null, frameLayout2);
        this.b.addView(frameLayout2, nqh.e(-1, -2, 87));
        ((va4) this.S1).O(false);
    }
}
