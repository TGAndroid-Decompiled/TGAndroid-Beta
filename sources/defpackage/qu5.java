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
public final class qu5 extends vy0 implements nu7 {
    public final TextView[] h1;
    public final TextView i1;
    public final fa6 j1;
    public final hw1 k1;
    public final ca9 l1;
    public final pu5 m1;
    public boolean n1;
    public final z99 o1;
    public final TextView[] p1;
    public final String q1;

    public qu5(Context context, String str, hw1 hw1Var, ewb ewbVar) {
        super(1, ewbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        cb5 cb5Var = new cb5(this, (byte) 19);
        this.u0 = false;
        this.t0 = false;
        this.k1 = hw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 20.0f);
        int i = jwb.j5;
        hxb.X(textView, i, ewbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        z99 z99Var = new z99(2131624064, am.M(120.0f), am.M(120.0f), false, null);
        this.o1 = z99Var;
        z99Var.F(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624065, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, b1f.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, cb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        zr8.v(textView2, 1, 24.0f);
        hxb.X(textView2, i, ewbVar);
        frameLayout.addView(textView2, b1f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        fa6 fa6Var = new fa6(getContext());
        this.j1 = fa6Var;
        int i2 = jwb.Di;
        fa6Var.setProgressColor(jwb.w0(i2, this.H0));
        fa6Var.setBackColor(jwb.w0(jwb.G5, this.H0));
        frameLayout.addView(fa6Var, b1f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = am.M(4.0f);
        int w0 = jwb.w0(i2, ewbVar);
        int i3 = jwb.Fi;
        int w02 = jwb.w0(i3, ewbVar);
        pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
        dxb M2 = hxb.M(i2);
        dxb M3 = hxb.M(i3);
        view.setBackground(i0);
        hxb.j(view, i0, M2, M3, ewbVar);
        frameLayout2.addView(view, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, b1f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = am.M(20.0f);
        int i4 = jwb.Hi;
        ShapeDrawable K = jwb.K(M4, jwb.w0(i4, ewbVar));
        dxb M5 = hxb.M(i4);
        imageView2.setBackground(K);
        hxb.j(imageView2, K, M5, null, ewbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView2, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624063, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, b1f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        ah4.w(textView3, i4, ewbVar, 1, 14.0f);
        linearLayout.addView(textView3, b1f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(jh6.M0(2131748992, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new tf5(this, (byte) 12));
        view.setPivotY(am.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, b1f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(am.o());
            hxb.X(this.h1[i5], jwb.j5, ewbVar);
            frameLayout.addView(this.h1[i5], b1f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            hxb.X(this.p1[i5], jwb.r5, ewbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], b1f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(jh6.M0(2131748977, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(am.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(am.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(jh6.M0(2131748976, null));
            zea A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(A.i, false, false), am.j0(A.h, false, false)));
            this.p1[1].setText(jh6.M0(2131748991, null));
            this.h1[1].setText(jh6.M0(2131748990, null));
            this.k1.getNotificationCenter().b(this, ru7.x1);
            return;
        }
        textView.setText(jh6.M0(2131748966, null));
        dfa dfaVar = (dfa) ifa.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(dfaVar.j)));
        this.j1.a(false, dfaVar.j / 100.0f);
        this.h1[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(dfaVar.i, false, false), am.j0(dfaVar.h, false, false)));
        this.p1[1].setText(jh6.M0(2131748971, null));
        this.h1[1].setText(jh6.M0(2131748970, null));
        ru7.f(this.a).b(this, ru7.y1);
    }

    @Override
    public final void E() {
        super.E();
        hw1 hw1Var = this.k1;
        if (hw1Var != null) {
            hw1Var.getNotificationCenter().n(this, ru7.x1);
        } else {
            ru7.f(this.a).n(this, ru7.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.x1;
        fa6 fa6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        ca9 ca9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            hw1 hw1Var = this.k1;
            zea A = hw1Var.getSendMessagesHelper().A(hw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - ca9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                ca9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(A.i, false, false), am.j0(A.h, false, false)));
            fa6Var.a(true, A.l / 100.0f);
        } else if (i == ru7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            dfa dfaVar = (dfa) ifa.B(this.a).G.get(this.q1);
            if (dfaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - ca9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= dfaVar.n) {
                ca9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(dfaVar.j)));
            textViewArr[0].setText(jh6.a0("ImportCount", null, 2131748993, am.j0(dfaVar.i, false, false), am.j0(dfaVar.h, false, false)));
            fa6Var.a(true, dfaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            fa6 fa6Var = this.j1;
            if (fa6Var != null) {
                fa6Var.setProgressColor(jwb.w0(jwb.Di, this.H0));
                fa6Var.setBackColor(jwb.w0(jwb.G5, this.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        pu5 pu5Var = this.m1;
        pu5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(r63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -am.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -am.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -am.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(pu5Var.d, property2, am.M(8.0f), 0.0f));
        pu5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pu5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        pu5Var.c.d();
        animatorSet.start();
    }
}
