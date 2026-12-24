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
public final class aw5 extends ry0 implements tw7 {
    public final TextView[] h1;
    public final TextView i1;
    public final sb6 j1;
    public final zv1 k1;
    public final fd9 l1;
    public final zv5 m1;
    public boolean n1;
    public final cd9 o1;
    public final TextView[] p1;
    public final String q1;

    public aw5(Context context, String str, zv1 zv1Var, k0c k0cVar) {
        super(1, k0cVar, context, false);
        this.h1 = new TextView[2];
        this.p1 = new TextView[2];
        ya5 ya5Var = new ya5(this, (byte) 20);
        this.u0 = false;
        this.t0 = false;
        this.k1 = zv1Var;
        this.q1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 20.0f);
        int i = p0c.d5;
        r1c.X(textView, i, k0cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, o6f.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        cd9 cd9Var = new cd9(2131624065, bm.M(120.0f), bm.M(120.0f), false, null);
        this.o1 = cd9Var;
        cd9Var.F(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624066, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, o6f.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, ya5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        vu8.w(textView2, 1, 24.0f);
        r1c.X(textView2, i, k0cVar);
        frameLayout.addView(textView2, o6f.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        sb6 sb6Var = new sb6(getContext());
        this.j1 = sb6Var;
        int i2 = p0c.xi;
        sb6Var.setProgressColor(p0c.u0(i2, this.H0));
        sb6Var.setBackColor(p0c.u0(p0c.A5, this.H0));
        frameLayout.addView(sb6Var, o6f.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = bm.M(4.0f);
        int u0 = p0c.u0(i2, k0cVar);
        int i3 = p0c.zi;
        int u02 = p0c.u0(i3, k0cVar);
        tx9 h0 = p0c.h0(M, M, M, M, u0, u02, u02);
        n1c M2 = r1c.M(i2);
        n1c M3 = r1c.M(i3);
        view.setBackground(h0);
        r1c.j(view, h0, M2, M3, k0cVar);
        frameLayout2.addView(view, o6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, o6f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = bm.M(20.0f);
        int i4 = p0c.Bi;
        ShapeDrawable I = p0c.I(M4, p0c.u0(i4, k0cVar));
        n1c M5 = r1c.M(i4);
        imageView2.setBackground(I);
        r1c.j(imageView2, I, M5, null, k0cVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView2, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624064, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, o6f.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        xu2.s(textView3, i4, k0cVar, 1, 14.0f);
        linearLayout.addView(textView3, o6f.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(wi6.M0(2131748934, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new uf5(this, (byte) 13));
        view.setPivotY(bm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, o6f.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(bm.o());
            r1c.X(this.h1[i5], p0c.d5, k0cVar);
            frameLayout.addView(this.h1[i5], o6f.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            r1c.X(this.p1[i5], p0c.l5, k0cVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], o6f.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.p1;
            if (i5 == 0) {
                textViewArr[i5].setText(wi6.M0(2131748919, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.p1[i5].setTranslationY(bm.M(10.0f));
                this.h1[i5].setAlpha(0.0f);
                this.h1[i5].setTranslationY(bm.M(10.0f));
            }
        }
        if (this.k1 != null) {
            textView.setText(wi6.M0(2131748918, null));
            gia A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(wi6.a0("ImportCount", null, 2131748935, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            this.p1[1].setText(wi6.M0(2131748933, null));
            this.h1[1].setText(wi6.M0(2131748932, null));
            this.k1.getNotificationCenter().b(this, xw7.x1);
            return;
        }
        textView.setText(wi6.M0(2131748908, null));
        kia kiaVar = (kia) pia.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(kiaVar.j)));
        this.j1.a(false, kiaVar.j / 100.0f);
        this.h1[0].setText(wi6.a0("ImportCount", null, 2131748935, bm.j0(kiaVar.i, false, false), bm.j0(kiaVar.h, false, false)));
        this.p1[1].setText(wi6.M0(2131748913, null));
        this.h1[1].setText(wi6.M0(2131748912, null));
        xw7.f(this.a).b(this, xw7.y1);
    }

    @Override
    public final void E() {
        super.E();
        zv1 zv1Var = this.k1;
        if (zv1Var != null) {
            zv1Var.getNotificationCenter().n(this, xw7.x1);
        } else {
            xw7.f(this.a).n(this, xw7.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.x1;
        sb6 sb6Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        fd9 fd9Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            zv1 zv1Var = this.k1;
            gia A = zv1Var.getSendMessagesHelper().A(zv1Var.a());
            if (A == null) {
                z0();
                return;
            }
            if (!this.n1 && ((180 - fd9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                fd9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(wi6.a0("ImportCount", null, 2131748935, bm.j0(A.i, false, false), bm.j0(A.h, false, false)));
            sb6Var.a(true, A.l / 100.0f);
        } else if (i == xw7.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            kia kiaVar = (kia) pia.B(this.a).G.get(this.q1);
            if (kiaVar == null) {
                z0();
                return;
            }
            if (!this.n1 && ((180 - fd9Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= kiaVar.n) {
                fd9Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(kiaVar.j)));
            textViewArr[0].setText(wi6.a0("ImportCount", null, 2131748935, bm.j0(kiaVar.i, false, false), bm.j0(kiaVar.h, false, false)));
            sb6Var.a(true, kiaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            sb6 sb6Var = this.j1;
            if (sb6Var != null) {
                sb6Var.setProgressColor(p0c.u0(p0c.xi, this.H0));
                sb6Var.setBackColor(p0c.u0(p0c.A5, this.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void z0() {
        this.n1 = true;
        this.l1.setAutoRepeat(false);
        zv5 zv5Var = this.m1;
        zv5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(a73.g);
        Property property = View.ALPHA;
        TextView textView = this.i1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -bm.M(10.0f));
        TextView[] textViewArr = this.p1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -bm.M(10.0f));
        TextView[] textViewArr2 = this.h1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -bm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.j1, property, 0.0f), ObjectAnimator.ofFloat(zv5Var.d, property2, bm.M(8.0f), 0.0f));
        zv5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        zv5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        zv5Var.c.d();
        animatorSet.start();
    }
}
