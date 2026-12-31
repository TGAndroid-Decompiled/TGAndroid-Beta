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
public final class ks5 extends sy0 implements ss7 {
    public final TextView[] k1;
    public final TextView l1;
    public final b86 m1;
    public final wu1 n1;
    public final d79 o1;
    public final js5 p1;
    public boolean q1;
    public final a79 r1;
    public final TextView[] s1;
    public final String t1;

    public ks5(Context context, String str, wu1 wu1Var, wue wueVar) {
        super(1, wueVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        u65 u65Var = new u65(this, (byte) 25);
        this.x0 = false;
        this.w0 = false;
        this.n1 = wu1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 20.0f);
        int i = ave.d5;
        bwe.X(textView, i, wueVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        a79 a79Var = new a79(2131624079, pm.M(120.0f), pm.M(120.0f), false, null);
        this.r1 = a79Var;
        a79Var.F(true);
        ?? imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624080, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, g2i.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, u65Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        qp8.w(textView2, 1, 24.0f);
        bwe.X(textView2, i, wueVar);
        frameLayout.addView(textView2, g2i.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        b86 b86Var = new b86(getContext());
        this.m1 = b86Var;
        int i2 = ave.xi;
        b86Var.setProgressColor(ave.u0(i2, this.K0));
        b86Var.setBackColor(ave.u0(ave.A5, this.K0));
        frameLayout.addView(b86Var, g2i.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = pm.M(4.0f);
        int u0 = ave.u0(i2, wueVar);
        int i3 = ave.zi;
        int u02 = ave.u0(i3, wueVar);
        rq9 h0 = ave.h0(M, M, M, M, u0, u02, u02);
        xve M2 = bwe.M(i2);
        xve M3 = bwe.M(i3);
        view.setBackground(h0);
        bwe.j(view, h0, M2, M3, wueVar);
        frameLayout2.addView(view, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, g2i.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = pm.M(20.0f);
        int i4 = ave.Bi;
        ShapeDrawable I = ave.I(M4, ave.u0(i4, wueVar));
        xve M5 = bwe.M(i4);
        imageView2.setBackground(I);
        bwe.j(imageView2, I, M5, null, wueVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView2, i2, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624078, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, g2i.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        of4.x(textView3, i4, wueVar, 1, 14.0f);
        linearLayout.addView(textView3, g2i.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(rf6.M0(2131748904, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new c15(this, (byte) 15));
        view.setPivotY(pm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, g2i.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(pm.o());
            bwe.X(this.k1[i5], ave.d5, wueVar);
            frameLayout.addView(this.k1[i5], g2i.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            bwe.X(this.s1[i5], ave.l5, wueVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], g2i.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(rf6.M0(2131748889, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(pm.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(pm.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(rf6.M0(2131748888, null));
            zaa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(rf6.a0("ImportCount", null, 2131748905, pm.j0(A.i, false, false), pm.j0(A.h, false, false)));
            this.s1[1].setText(rf6.M0(2131748903, null));
            this.k1[1].setText(rf6.M0(2131748902, null));
            this.n1.getNotificationCenter().b(this, ws7.x1);
            return;
        }
        textView.setText(rf6.M0(2131748878, null));
        cba cbaVar = (cba) hba.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(cbaVar.j)));
        this.m1.a(false, cbaVar.j / 100.0f);
        this.k1[0].setText(rf6.a0("ImportCount", null, 2131748905, pm.j0(cbaVar.i, false, false), pm.j0(cbaVar.h, false, false)));
        this.s1[1].setText(rf6.M0(2131748883, null));
        this.k1[1].setText(rf6.M0(2131748882, null));
        ws7.f(this.a).b(this, ws7.y1);
    }

    @Override
    public final void C() {
        super.C();
        wu1 wu1Var = this.n1;
        if (wu1Var != null) {
            wu1Var.getNotificationCenter().n(this, ws7.x1);
        } else {
            ws7.f(this.a).n(this, ws7.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.x1;
        b86 b86Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        d79 d79Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            wu1 wu1Var = this.n1;
            zaa A = wu1Var.getSendMessagesHelper().A(wu1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.q1 && ((180 - d79Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                d79Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(rf6.a0("ImportCount", null, 2131748905, pm.j0(A.i, false, false), pm.j0(A.h, false, false)));
            b86Var.a(true, A.l / 100.0f);
        } else if (i == ws7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            cba cbaVar = (cba) hba.B(this.a).J.get(this.t1);
            if (cbaVar == null) {
                y0();
                return;
            }
            if (!this.q1 && ((180 - d79Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= cbaVar.n) {
                d79Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(cbaVar.j)));
            textViewArr[0].setText(rf6.a0("ImportCount", null, 2131748905, pm.j0(cbaVar.i, false, false), pm.j0(cbaVar.h, false, false)));
            b86Var.a(true, cbaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            b86 b86Var = this.m1;
            if (b86Var != null) {
                b86Var.setProgressColor(ave.u0(ave.xi, this.K0));
                b86Var.setBackColor(ave.u0(ave.A5, this.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void y0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        js5 js5Var = this.p1;
        js5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(t43.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -pm.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -pm.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -pm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.m1, property, 0.0f), ObjectAnimator.ofFloat(js5Var.d, property2, pm.M(8.0f), 0.0f));
        js5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        js5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        js5Var.c.d();
        animatorSet.start();
    }
}
