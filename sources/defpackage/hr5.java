package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hr5 extends nx0 implements hq7 {
    public final TextView[] l1;
    public final TextView m1;
    public final u66 n1;
    public final cv1 o1;
    public final s59 p1;
    public final gr5 q1;
    public boolean r1;
    public final p59 s1;
    public final TextView[] t1;
    public final String u1;

    public hr5(Context context, String str, cv1 cv1Var, trb trbVar) {
        super(1, trbVar, context, false);
        this.l1 = new TextView[2];
        this.t1 = new TextView[2];
        ub5 ub5Var = new ub5(this, (byte) 14);
        this.w0 = false;
        this.v0 = false;
        this.o1 = cv1Var;
        this.u1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 20.0f);
        int i = xrb.j5;
        vsb.X(textView, i, trbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        p59 p59Var = new p59(2131624063, hl.M(120.0f), hl.M(120.0f), false, null);
        this.s1 = p59Var;
        p59Var.E(true);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, rwe.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, ub5Var);
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        tn8.v(textView2, 1, 24.0f);
        vsb.X(textView2, i, trbVar);
        frameLayout.addView(textView2, rwe.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        u66 u66Var = new u66(getContext());
        this.n1 = u66Var;
        int i2 = xrb.Fi;
        u66Var.setProgressColor(xrb.v0(i2, this.J0));
        u66Var.setBackColor(xrb.v0(xrb.G5, this.J0));
        frameLayout.addView(u66Var, rwe.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = hl.M(4.0f);
        int v0 = xrb.v0(i2, trbVar);
        int i3 = xrb.Hi;
        int v02 = xrb.v0(i3, trbVar);
        hf0 i0 = xrb.i0(M, M, M, M, v0, v02, v02);
        rsb M2 = vsb.M(i2);
        rsb M3 = vsb.M(i3);
        view.setBackground(i0);
        vsb.j(view, i0, M2, M3, trbVar);
        frameLayout2.addView(view, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, rwe.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = hl.M(20.0f);
        int i4 = xrb.Ji;
        ShapeDrawable K = xrb.K(M4, xrb.v0(i4, trbVar));
        rsb M5 = vsb.M(i4);
        imageView2.setBackground(K);
        vsb.j(imageView2, K, M5, null, trbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView2, i2, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, rwe.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        se4.x(textView3, i4, trbVar, 1, 14.0f);
        linearLayout.addView(textView3, rwe.t(-2, -2, 16, 10, 0, 0, 0));
        this.q1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(xd6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new uc5(this, (byte) 9));
        view.setPivotY(hl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, rwe.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.l1[i5] = new TextView(context);
            this.l1[i5].setTextSize(1, 16.0f);
            this.l1[i5].setTypeface(hl.o());
            vsb.X(this.l1[i5], xrb.j5, trbVar);
            frameLayout.addView(this.l1[i5], rwe.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.t1[i5] = new TextView(context);
            this.t1[i5].setTextSize(1, 14.0f);
            vsb.X(this.t1[i5], xrb.r5, trbVar);
            this.t1[i5].setGravity(1);
            frameLayout.addView(this.t1[i5], rwe.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.t1;
            if (i5 == 0) {
                textViewArr[i5].setText(xd6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.t1[i5].setTranslationY(hl.M(10.0f));
                this.l1[i5].setAlpha(0.0f);
                this.l1[i5].setTranslationY(hl.M(10.0f));
            }
        }
        if (this.o1 != null) {
            textView.setText(xd6.M0(2131748992, null));
            bba A = this.o1.getSendMessagesHelper().A(this.o1.a());
            this.m1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.n1.a(false, A.l / 100.0f);
            this.l1[0].setText(xd6.a0("ImportCount", null, 2131749009, hl.j0(A.i, false, false), hl.j0(A.h, false, false)));
            this.t1[1].setText(xd6.M0(2131749007, null));
            this.l1[1].setText(xd6.M0(2131749006, null));
            this.o1.getNotificationCenter().b(this, lq7.v1);
            return;
        }
        textView.setText(xd6.M0(2131748982, null));
        fba fbaVar = (fba) kba.B(this.a).G.get(str);
        this.m1.setText(String.format("%d%%", Integer.valueOf(fbaVar.j)));
        this.n1.a(false, fbaVar.j / 100.0f);
        this.l1[0].setText(xd6.a0("ImportCount", null, 2131749009, hl.j0(fbaVar.i, false, false), hl.j0(fbaVar.h, false, false)));
        this.t1[1].setText(xd6.M0(2131748987, null));
        this.l1[1].setText(xd6.M0(2131748986, null));
        lq7.f(this.a).b(this, lq7.w1);
    }

    public final void E0() {
        this.r1 = true;
        this.p1.setAutoRepeat(false);
        gr5 gr5Var = this.q1;
        gr5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(v43.g);
        Property property = View.ALPHA;
        TextView textView = this.m1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -hl.M(10.0f));
        TextView[] textViewArr = this.t1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -hl.M(10.0f));
        TextView[] textViewArr2 = this.l1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -hl.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.n1, property, 0.0f), ObjectAnimator.ofFloat(gr5Var.d, property2, hl.M(8.0f), 0.0f));
        gr5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        gr5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        gr5Var.c.d();
        animatorSet.start();
    }

    @Override
    public final void H() {
        super.H();
        cv1 cv1Var = this.o1;
        if (cv1Var != null) {
            cv1Var.getNotificationCenter().n(this, lq7.v1);
        } else {
            lq7.f(this.a).n(this, lq7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.v1;
        u66 u66Var = this.n1;
        TextView[] textViewArr = this.l1;
        TextView textView = this.m1;
        s59 s59Var = this.p1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            cv1 cv1Var = this.o1;
            bba A = cv1Var.getSendMessagesHelper().A(cv1Var.a());
            if (A == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - s59Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                s59Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(xd6.a0("ImportCount", null, 2131749009, hl.j0(A.i, false, false), hl.j0(A.h, false, false)));
            u66Var.a(true, A.l / 100.0f);
        } else if (i == lq7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            fba fbaVar = (fba) kba.B(this.a).G.get(this.u1);
            if (fbaVar == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - s59Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= fbaVar.n) {
                s59Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(fbaVar.j)));
            textViewArr[0].setText(xd6.a0("ImportCount", null, 2131749009, hl.j0(fbaVar.i, false, false), hl.j0(fbaVar.h, false, false)));
            u66Var.a(true, fbaVar.j / 100.0f);
        }
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            u66 u66Var = this.n1;
            if (u66Var != null) {
                u66Var.setProgressColor(xrb.v0(xrb.Fi, this.J0));
                u66Var.setBackColor(xrb.v0(xrb.G5, this.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
