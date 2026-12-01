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
public final class ds5 extends yx0 implements kr7 {
    public final TextView[] h1;
    public final TextView i1;
    public final q76 j1;
    public final ov1 k1;
    public final w69 l1;
    public final cs5 m1;
    public boolean n1;
    public final t69 o1;
    public final TextView[] p1;
    public final String q1;

    public ds5(Context context, String str, ov1 ov1Var, atb atbVar) {
        super(1, atbVar, context, false);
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
        zo8.v(textView, 1, 20.0f);
        int i = etb.j5;
        cub.X(textView, i, atbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        t69 t69Var = new t69(2131624063, gl.M(120.0f), gl.M(120.0f), false, null);
        this.o1 = t69Var;
        t69Var.E(true);
        ?? imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, vxe.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, tb5Var);
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        zo8.v(textView2, 1, 24.0f);
        cub.X(textView2, i, atbVar);
        frameLayout.addView(textView2, vxe.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        q76 q76Var = new q76(getContext());
        this.j1 = q76Var;
        int i2 = etb.Fi;
        q76Var.setProgressColor(etb.v0(i2, this.H0));
        q76Var.setBackColor(etb.v0(etb.G5, this.H0));
        frameLayout.addView(q76Var, vxe.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = gl.M(4.0f);
        int v0 = etb.v0(i2, atbVar);
        int i3 = etb.Hi;
        int v02 = etb.v0(i3, atbVar);
        rf0 i0 = etb.i0(M, M, M, M, v0, v02, v02);
        ytb M2 = cub.M(i2);
        ytb M3 = cub.M(i3);
        view.setBackground(i0);
        cub.j(view, i0, M2, M3, atbVar);
        frameLayout2.addView(view, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, vxe.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = gl.M(20.0f);
        int i4 = etb.Ji;
        ShapeDrawable K = etb.K(M4, etb.v0(i4, atbVar));
        ytb M5 = cub.M(i4);
        imageView2.setBackground(K);
        cub.j(imageView2, K, M5, null, atbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView2, i2, atbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, vxe.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        nf4.x(textView3, i4, atbVar, 1, 14.0f);
        linearLayout.addView(textView3, vxe.t(-2, -2, 16, 10, 0, 0, 0));
        this.m1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ue6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new sd5(this, (byte) 9));
        view.setPivotY(gl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, vxe.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.h1[i5] = new TextView(context);
            this.h1[i5].setTextSize(1, 16.0f);
            this.h1[i5].setTypeface(gl.o());
            cub.X(this.h1[i5], etb.j5, atbVar);
            frameLayout.addView(this.h1[i5], vxe.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.p1[i5] = new TextView(context);
            this.p1[i5].setTextSize(1, 14.0f);
            cub.X(this.p1[i5], etb.r5, atbVar);
            this.p1[i5].setGravity(1);
            frameLayout.addView(this.p1[i5], vxe.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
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
            fca A = this.k1.getSendMessagesHelper().A(this.k1.a());
            this.i1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.j1.a(false, A.l / 100.0f);
            this.h1[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            this.p1[1].setText(ue6.M0(2131749007, null));
            this.h1[1].setText(ue6.M0(2131749006, null));
            this.k1.getNotificationCenter().b(this, or7.v1);
            return;
        }
        textView.setText(ue6.M0(2131748982, null));
        jca jcaVar = (jca) oca.B(this.a).G.get(str);
        this.i1.setText(String.format("%d%%", Integer.valueOf(jcaVar.j)));
        this.j1.a(false, jcaVar.j / 100.0f);
        this.h1[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(jcaVar.i, false, false), gl.j0(jcaVar.h, false, false)));
        this.p1[1].setText(ue6.M0(2131748987, null));
        this.h1[1].setText(ue6.M0(2131748986, null));
        or7.f(this.a).b(this, or7.w1);
    }

    @Override
    public final void F() {
        super.F();
        ov1 ov1Var = this.k1;
        if (ov1Var != null) {
            ov1Var.getNotificationCenter().n(this, or7.v1);
        } else {
            or7.f(this.a).n(this, or7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.v1;
        q76 q76Var = this.j1;
        TextView[] textViewArr = this.h1;
        TextView textView = this.i1;
        w69 w69Var = this.l1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ov1 ov1Var = this.k1;
            fca A = ov1Var.getSendMessagesHelper().A(ov1Var.a());
            if (A == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - w69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                w69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            q76Var.a(true, A.l / 100.0f);
        } else if (i == or7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            jca jcaVar = (jca) oca.B(this.a).G.get(this.q1);
            if (jcaVar == null) {
                y0();
                return;
            }
            if (!this.n1 && ((180 - w69Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= jcaVar.n) {
                w69Var.setAutoRepeat(false);
                this.n1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(jcaVar.j)));
            textViewArr[0].setText(ue6.a0("ImportCount", null, 2131749009, gl.j0(jcaVar.i, false, false), gl.j0(jcaVar.h, false, false)));
            q76Var.a(true, jcaVar.j / 100.0f);
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            q76 q76Var = this.j1;
            if (q76Var != null) {
                q76Var.setProgressColor(etb.v0(etb.Fi, this.H0));
                q76Var.setBackColor(etb.v0(etb.G5, this.H0));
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
