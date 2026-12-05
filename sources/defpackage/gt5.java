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
public final class gt5 extends ly0 implements nt7 {
    public final TextView[] h1;
    public final TextView i1;
    public final w86 j1;
    public final bw1 k1;
    public final x89 l1;
    public final ft5 m1;
    public boolean n1;
    public final u89 o1;
    public final TextView[] p1;
    public final String q1;

    public gt5(Context context, String str, bw1 bw1Var, hvb hvbVar) {
        super(1, hvbVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        xc5 xc5Var = new xc5(this, (byte) 17);
        this.u0 = false;
        this.t0 = false;
        this.k1 = bw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 20.0f);
        int i = lvb.j5;
        jwb.X(textView, i, hvbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, j0f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        u89 u89Var = new u89(2131624063, pl.M(120.0f), pl.M(120.0f), false, null);
        this.o1 = u89Var;
        u89Var.F(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, j0f.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, xc5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        xq8.v(textView2, 1, 24.0f);
        jwb.X(textView2, i, hvbVar);
        frameLayout.addView(textView2, j0f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        w86 w86Var = new w86(getContext());
        this.j1 = w86Var;
        int i2 = lvb.Fi;
        w86Var.setProgressColor(lvb.v0(i2, this.H0));
        w86Var.setBackColor(lvb.v0(lvb.G5, this.H0));
        frameLayout.addView(w86Var, j0f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = pl.M(4.0f);
        int v0 = lvb.v0(i2, hvbVar);
        int i3 = lvb.Hi;
        int v02 = lvb.v0(i3, hvbVar);
        fg0 i0 = lvb.i0(M, M, M, M, v0, v02, v02);
        fwb M2 = jwb.M(i2);
        fwb M3 = jwb.M(i3);
        view.setBackground(i0);
        jwb.j(view, i0, M2, M3, hvbVar);
        frameLayout2.addView(view, j0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, j0f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = pl.M(20.0f);
        int i4 = lvb.Ji;
        ShapeDrawable K = lvb.K(M4, lvb.v0(i4, hvbVar));
        fwb M5 = jwb.M(i4);
        imageView2.setBackground(K);
        jwb.j(imageView2, K, M5, null, hvbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView2, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, j0f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        tg4.x(textView3, i4, hvbVar, 1, 14.0f);
        linearLayout.addView(textView3, j0f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ag6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new ve5(this, (byte) 9));
        view.setPivotY(pl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, j0f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(pl.o());
            jwb.X(this.h1[i5], lvb.j5, hvbVar);
            frameLayout.addView(this.h1[i5], j0f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            jwb.X(this.p1[i5], lvb.r5, hvbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], j0f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(ag6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(pl.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(pl.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(ag6.M0(2131748992, null));
            bea A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ag6.a0("ImportCount", null, 2131749009, pl.j0(A.i, false, false), pl.j0(A.h, false, false)));
            this.p1[1].setText(ag6.M0(2131749007, null));
            this.h1[1].setText(ag6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, rt7.x1);
            return;
        }
        textView.setText(ag6.M0(2131748982, null));
        fea feaVar = (fea) kea.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(feaVar.j)));
        this.j1.a(false, feaVar.j / 100.0f);
        this.h1[0].setText(ag6.a0("ImportCount", null, 2131749009, pl.j0(feaVar.i, false, false), pl.j0(feaVar.h, false, false)));
        this.p1[1].setText(ag6.M0(2131748987, null));
        this.h1[1].setText(ag6.M0(2131748986, null));
        rt7.f(this.a).b(this, rt7.y1);
    }

    @Override
    public final void E() {
        super.E();
        bw1 bw1Var = this.k1;
        if (bw1Var != null) {
            bw1Var.getNotificationCenter().n(this, rt7.x1);
        } else {
            rt7.f(this.a).n(this, rt7.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.x1;
        w86 w86Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        x89 x89Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            bw1 bw1Var = this.k1;
            bea A = bw1Var.getSendMessagesHelper().A(bw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - x89Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                x89Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ag6.a0("ImportCount", null, 2131749009, pl.j0(A.i, false, false), pl.j0(A.h, false, false)));
            w86Var.a(true, A.l / 100.0f);
        } else if (i == rt7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            fea feaVar = (fea) kea.B(this.a).G.get(this.q1);
            if (feaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - x89Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= feaVar.n) {
                x89Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(feaVar.j)));
            textViewArr[0].setText(ag6.a0("ImportCount", null, 2131749009, pl.j0(feaVar.i, false, false), pl.j0(feaVar.h, false, false)));
            w86Var.a(true, feaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            w86 w86Var = this.j1;
            if (w86Var != null) {
                w86Var.setProgressColor(lvb.v0(lvb.Fi, this.H0));
                w86Var.setBackColor(lvb.v0(lvb.G5, this.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        ft5 ft5Var = this.m1;
        ft5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(j63.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -pl.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -pl.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -pl.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(ft5Var.d, property2, pl.M(8.0f), 0.0f));
        ft5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ft5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        ft5Var.c.d();
        animatorSet.start();
    }
}
