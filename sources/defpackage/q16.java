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
public final class q16 extends i01 implements f38 {
    public final TextView[] k1;
    public final TextView l1;
    public final th6 m1;
    public final yx1 n1;
    public final yj9 o1;
    public final p16 p1;
    public boolean q1;
    public final vj9 r1;
    public final TextView[] s1;
    public final String t1;

    public q16(Context context, String str, yx1 yx1Var, h8c h8cVar) {
        super(1, h8cVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        rb5 rb5Var = new rb5(this, (byte) 26);
        this.x0 = false;
        this.w0 = false;
        this.n1 = yx1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        j19.w(textView, 1, 20.0f);
        int i = l8c.d5;
        n9c.X(textView, i, h8cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        vj9 vj9Var = new vj9(2131624079, cn.M(120.0f), cn.M(120.0f), false, null);
        this.r1 = vj9Var;
        vj9Var.F(true);
        ?? imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624080, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, mgf.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, rb5Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        j19.w(textView2, 1, 24.0f);
        n9c.X(textView2, i, h8cVar);
        frameLayout.addView(textView2, mgf.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        th6 th6Var = new th6(getContext());
        this.m1 = th6Var;
        int i2 = l8c.xi;
        th6Var.setProgressColor(l8c.u0(i2, this.K0));
        th6Var.setBackColor(l8c.u0(l8c.A5, this.K0));
        frameLayout.addView(th6Var, mgf.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = cn.M(4.0f);
        int u0 = l8c.u0(i2, h8cVar);
        int i3 = l8c.zi;
        int u02 = l8c.u0(i3, h8cVar);
        l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
        j9c M2 = n9c.M(i2);
        j9c M3 = n9c.M(i3);
        view.setBackground(h0);
        n9c.j(view, h0, M2, M3, h8cVar);
        frameLayout2.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, mgf.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = cn.M(20.0f);
        int i4 = l8c.Bi;
        ShapeDrawable I = l8c.I(M4, l8c.u0(i4, h8cVar));
        j9c M5 = n9c.M(i4);
        imageView2.setBackground(I);
        n9c.j(imageView2, I, M5, null, h8cVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView2, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624078, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, mgf.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        rl4.w(textView3, i4, h8cVar, 1, 14.0f);
        linearLayout.addView(textView3, mgf.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(xo6.M0(2131748901, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new e95(this, (byte) 14));
        view.setPivotY(cn.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, mgf.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(cn.o());
            n9c.X(this.k1[i5], l8c.d5, h8cVar);
            frameLayout.addView(this.k1[i5], mgf.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            n9c.X(this.s1[i5], l8c.l5, h8cVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], mgf.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(xo6.M0(2131748886, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(cn.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(cn.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(xo6.M0(2131748885, null));
            vpa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(xo6.a0("ImportCount", null, 2131748902, cn.j0(A.i, false, false), cn.j0(A.h, false, false)));
            this.s1[1].setText(xo6.M0(2131748900, null));
            this.k1[1].setText(xo6.M0(2131748899, null));
            this.n1.getNotificationCenter().b(this, j38.x1);
            return;
        }
        textView.setText(xo6.M0(2131748875, null));
        zpa zpaVar = (zpa) eqa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(zpaVar.j)));
        this.m1.a(false, zpaVar.j / 100.0f);
        this.k1[0].setText(xo6.a0("ImportCount", null, 2131748902, cn.j0(zpaVar.i, false, false), cn.j0(zpaVar.h, false, false)));
        this.s1[1].setText(xo6.M0(2131748880, null));
        this.k1[1].setText(xo6.M0(2131748879, null));
        j38.f(this.a).b(this, j38.y1);
    }

    @Override
    public final void D() {
        super.D();
        yx1 yx1Var = this.n1;
        if (yx1Var != null) {
            yx1Var.getNotificationCenter().n(this, j38.x1);
        } else {
            j38.f(this.a).n(this, j38.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.x1;
        th6 th6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        yj9 yj9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            yx1 yx1Var = this.n1;
            vpa A = yx1Var.getSendMessagesHelper().A(yx1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - yj9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                yj9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(xo6.a0("ImportCount", null, 2131748902, cn.j0(A.i, false, false), cn.j0(A.h, false, false)));
            th6Var.a(true, A.l / 100.0f);
        } else if (i == j38.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            zpa zpaVar = (zpa) eqa.B(this.a).J.get(this.t1);
            if (zpaVar == null) {
                z0();
                return;
            }
            if (!this.q1 && ((180 - yj9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= zpaVar.n) {
                yj9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(zpaVar.j)));
            textViewArr[0].setText(xo6.a0("ImportCount", null, 2131748902, cn.j0(zpaVar.i, false, false), cn.j0(zpaVar.h, false, false)));
            th6Var.a(true, zpaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            th6 th6Var = this.m1;
            if (th6Var != null) {
                th6Var.setProgressColor(l8c.u0(l8c.xi, this.K0));
                th6Var.setBackColor(l8c.u0(l8c.A5, this.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void z0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        p16 p16Var = this.p1;
        p16Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(m93.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -cn.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -cn.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -cn.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.m1, property, 0.0f), ObjectAnimator.ofFloat(p16Var.d, property2, cn.M(8.0f), 0.0f));
        p16Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        p16Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        p16Var.c.d();
        animatorSet.start();
    }
}
