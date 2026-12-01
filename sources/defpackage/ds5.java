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
public final class ds5 extends yx0 implements gr7 {
    public final TextView[] h1;
    public final TextView i1;
    public final q76 j1;
    public final ov1 k1;
    public final r69 l1;
    public final cs5 m1;
    public boolean n1;
    public final o69 o1;
    public final TextView[] p1;
    public final String q1;

    public ds5(Context context, String str, ov1 ov1Var, vsb vsbVar) {
        super(1, vsbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        tb5 tb5Var = new tb5(this, (byte) 17);
        this.u0 = false;
        this.t0 = false;
        this.k1 = ov1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        vo8.v(textView, 1, 20.0f);
        int i = zsb.j5;
        xtb.X(textView, i, vsbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, rxe.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        o69 o69Var = new o69(2131624063, gl.M(120.0f), gl.M(120.0f), false, null);
        this.o1 = o69Var;
        o69Var.E(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, rxe.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, tb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        vo8.v(textView2, 1, 24.0f);
        xtb.X(textView2, i, vsbVar);
        frameLayout.addView(textView2, rxe.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        q76 q76Var = new q76(getContext());
        this.j1 = q76Var;
        int i2 = zsb.Fi;
        q76Var.setProgressColor(zsb.v0(i2, this.H0));
        q76Var.setBackColor(zsb.v0(zsb.G5, this.H0));
        frameLayout.addView(q76Var, rxe.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = gl.M(4.0f);
        int v0 = zsb.v0(i2, vsbVar);
        int i3 = zsb.Hi;
        int v02 = zsb.v0(i3, vsbVar);
        rf0 i0 = zsb.i0(M, M, M, M, v0, v02, v02);
        ttb M2 = xtb.M(i2);
        ttb M3 = xtb.M(i3);
        view.setBackground(i0);
        xtb.j(view, i0, M2, M3, vsbVar);
        frameLayout2.addView(view, rxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, rxe.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = gl.M(20.0f);
        int i4 = zsb.Ji;
        ShapeDrawable K = zsb.K(M4, zsb.v0(i4, vsbVar));
        ttb M5 = xtb.M(i4);
        imageView2.setBackground(K);
        xtb.j(imageView2, K, M5, null, vsbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        xtb.s(imageView2, i2, vsbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, rxe.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        nf4.x(textView3, i4, vsbVar, 1, 14.0f);
        linearLayout.addView(textView3, rxe.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ue6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new sd5(this, (byte) 9));
        view.setPivotY(gl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, rxe.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(gl.o());
            xtb.X(this.h1[i5], zsb.j5, vsbVar);
            frameLayout.addView(this.h1[i5], rxe.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            xtb.X(this.p1[i5], zsb.r5, vsbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], rxe.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(ue6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(gl.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(gl.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(ue6.M0(2131748992, null));
            bca A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            this.p1[1].setText(ue6.M0(2131749007, null));
            this.h1[1].setText(ue6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, kr7.v1);
            return;
        }
        textView.setText(ue6.M0(2131748982, null));
        fca fcaVar = (fca) kca.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(fcaVar.j)));
        this.j1.a(false, fcaVar.j / 100.0f);
        this.h1[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(fcaVar.i, false, false), gl.j0(fcaVar.h, false, false)));
        this.p1[1].setText(ue6.M0(2131748987, null));
        this.h1[1].setText(ue6.M0(2131748986, null));
        kr7.f(this.a).b(this, kr7.w1);
    }

    @Override
    public final void F() {
        super.F();
        ov1 ov1Var = this.k1;
        if (ov1Var != null) {
            ov1Var.getNotificationCenter().n(this, kr7.v1);
        } else {
            kr7.f(this.a).n(this, kr7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.v1;
        q76 q76Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        r69 r69Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ov1 ov1Var = this.k1;
            bca A = ov1Var.getSendMessagesHelper().A(ov1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - r69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                r69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            q76Var.a(true, A.l / 100.0f);
        } else if (i == kr7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            fca fcaVar = (fca) kca.B(this.a).G.get(this.q1);
            if (fcaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - r69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= fcaVar.n) {
                r69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(fcaVar.j)));
            textViewArr[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(fcaVar.i, false, false), gl.j0(fcaVar.h, false, false)));
            q76Var.a(true, fcaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            q76 q76Var = this.j1;
            if (q76Var != null) {
                q76Var.setProgressColor(zsb.v0(zsb.Fi, this.H0));
                q76Var.setBackColor(zsb.v0(zsb.G5, this.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        cs5 cs5Var = this.m1;
        cs5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(q53.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -gl.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -gl.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -gl.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(cs5Var.d, property2, gl.M(8.0f), 0.0f));
        cs5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        cs5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        cs5Var.c.d();
        animatorSet.start();
    }
}
