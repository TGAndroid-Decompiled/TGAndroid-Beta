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
public final class ov5 extends vy0 implements ov7 {
    public final TextView[] h1;
    public final TextView i1;
    public final eb6 j1;
    public final gw1 k1;
    public final hb9 l1;
    public final nv5 m1;
    public boolean n1;
    public final eb9 o1;
    public final TextView[] p1;
    public final String q1;

    public ov5(Context context, String str, gw1 gw1Var, ayb aybVar) {
        super(1, aybVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        xb5 xb5Var = new xb5(this, (byte) 20);
        this.u0 = false;
        this.t0 = false;
        this.k1 = gw1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        dt8.w(textView, 1, 20.0f);
        int i = eyb.d5;
        gzb.X(textView, i, aybVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        eb9 eb9Var = new eb9(2131624064, bm.M(120.0f), bm.M(120.0f), false, null);
        this.o1 = eb9Var;
        eb9Var.F(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624065, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, j3f.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, xb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        dt8.w(textView2, 1, 24.0f);
        gzb.X(textView2, i, aybVar);
        frameLayout.addView(textView2, j3f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        eb6 eb6Var = new eb6(getContext());
        this.j1 = eb6Var;
        int i2 = eyb.xi;
        eb6Var.setProgressColor(eyb.u0(i2, this.H0));
        eb6Var.setBackColor(eyb.u0(eyb.A5, this.H0));
        frameLayout.addView(eb6Var, j3f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = bm.M(4.0f);
        int u0 = eyb.u0(i2, aybVar);
        int i3 = eyb.zi;
        int u02 = eyb.u0(i3, aybVar);
        xv9 g0 = eyb.g0(M, M, M, M, u0, u02, u02);
        czb M2 = gzb.M(i2);
        czb M3 = gzb.M(i3);
        view.setBackground(g0);
        gzb.j(view, g0, M2, M3, aybVar);
        frameLayout2.addView(view, j3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, j3f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = bm.M(20.0f);
        int i4 = eyb.Bi;
        ShapeDrawable H = eyb.H(M4, eyb.u0(i4, aybVar));
        czb M5 = gzb.M(i4);
        imageView2.setBackground(H);
        gzb.j(imageView2, H, M5, null, aybVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView2, i2, aybVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624063, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, j3f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        zu2.s(textView3, i4, aybVar, 1, 14.0f);
        linearLayout.addView(textView3, j3f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ii6.M0(2131748983, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new rg5(this, (byte) 12));
        view.setPivotY(bm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, j3f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(bm.o());
            gzb.X(this.h1[i5], eyb.d5, aybVar);
            frameLayout.addView(this.h1[i5], j3f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            gzb.X(this.p1[i5], eyb.l5, aybVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], j3f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(ii6.M0(2131748968, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(bm.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(bm.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(ii6.M0(2131748967, null));
            iga A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ii6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            this.p1[1].setText(ii6.M0(2131748982, null));
            this.h1[1].setText(ii6.M0(2131748981, null));
            this.k1.getNotificationCenter().b(this, sv7.x1);
            return;
        }
        textView.setText(ii6.M0(2131748957, null));
        mga mgaVar = (mga) rga.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(mgaVar.j)));
        this.j1.a(false, mgaVar.j / 100.0f);
        this.h1[0].setText(ii6.a0("ImportCount", null, 2131748984, bm.j0(mgaVar.i, false, false), bm.j0(mgaVar.h, false, false)));
        this.p1[1].setText(ii6.M0(2131748962, null));
        this.h1[1].setText(ii6.M0(2131748961, null));
        sv7.f(this.a).b(this, sv7.y1);
    }

    @Override
    public final void F() {
        super.F();
        gw1 gw1Var = this.k1;
        if (gw1Var != null) {
            gw1Var.getNotificationCenter().n(this, sv7.x1);
        } else {
            sv7.f(this.a).n(this, sv7.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.x1;
        eb6 eb6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        hb9 hb9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            gw1 gw1Var = this.k1;
            iga A = gw1Var.getSendMessagesHelper().A(gw1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - hb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                hb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ii6.a0("ImportCount", null, 2131748984, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            eb6Var.a(true, A.l / 100.0f);
        } else if (i == sv7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            mga mgaVar = (mga) rga.B(this.a).G.get(this.q1);
            if (mgaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - hb9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= mgaVar.n) {
                hb9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(mgaVar.j)));
            textViewArr[0].setText(ii6.a0("ImportCount", null, 2131748984, bm.j0(mgaVar.i, false, false), bm.j0(mgaVar.h, false, false)));
            eb6Var.a(true, mgaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            eb6 eb6Var = this.j1;
            if (eb6Var != null) {
                eb6Var.setProgressColor(eyb.u0(eyb.xi, this.H0));
                eb6Var.setBackColor(eyb.u0(eyb.A5, this.H0));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void y0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        nv5 nv5Var = this.m1;
        nv5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(f73.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -bm.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -bm.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -bm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(nv5Var.d, property2, bm.M(8.0f), 0.0f));
        nv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        nv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        nv5Var.c.d();
        animatorSet.start();
    }
}
