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
public final class dq5 extends nx0 implements ap7 {
    public final TextView[] l1;
    public final TextView m1;
    public final q56 n1;
    public final cv1 o1;
    public final m49 p1;
    public final cq5 q1;
    public boolean r1;
    public final j49 s1;
    public final TextView[] t1;
    public final String u1;

    public dq5(Context context, String str, cv1 cv1Var, kqb kqbVar) {
        super(1, kqbVar, context, false);
        this.l1 = new TextView[2];
        this.t1 = new TextView[2];
        ib5 ib5Var = new ib5(this, (byte) 12);
        this.w0 = false;
        this.v0 = false;
        this.o1 = cv1Var;
        this.u1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        TextView textView = new TextView(context);
        km8.v(textView, 1, 20.0f);
        int i = pqb.j5;
        nrb.X(textView, i, kqbVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        j49 j49Var = new j49(2131624063, gl.M(120.0f), gl.M(120.0f), false, null);
        this.s1 = j49Var;
        j49Var.E(true);
        ?? imageView = new ImageView(context);
        this.p1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624064, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, que.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().N(178, ib5Var);
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        km8.v(textView2, 1, 24.0f);
        nrb.X(textView2, i, kqbVar);
        frameLayout.addView(textView2, que.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        q56 q56Var = new q56(getContext());
        this.n1 = q56Var;
        int i2 = pqb.Fi;
        q56Var.setProgressColor(pqb.v0(i2, this.J0));
        q56Var.setBackColor(pqb.v0(pqb.G5, this.J0));
        frameLayout.addView(q56Var, que.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = gl.M(4.0f);
        int v0 = pqb.v0(i2, kqbVar);
        int i3 = pqb.Hi;
        int v02 = pqb.v0(i3, kqbVar);
        hf0 i0 = pqb.i0(M, M, M, M, v0, v02, v02);
        jrb M2 = nrb.M(i2);
        jrb M3 = nrb.M(i3);
        view.setBackground(i0);
        nrb.j(view, i0, M2, M3, kqbVar);
        frameLayout2.addView(view, que.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, que.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = gl.M(20.0f);
        int i4 = pqb.Ji;
        ShapeDrawable K = pqb.K(M4, pqb.v0(i4, kqbVar));
        jrb M5 = nrb.M(i4);
        imageView2.setBackground(K);
        nrb.j(imageView2, K, M5, null, kqbVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView2, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624062, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, que.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        me4.w(textView3, i4, kqbVar, 1, 14.0f);
        linearLayout.addView(textView3, que.t(-2, -2, 16, 10, 0, 0, 0));
        this.q1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(sc6.M0(2131749008, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new qb5(this, (byte) 9));
        view.setPivotY(gl.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, que.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.l1[i5] = new TextView(context);
            this.l1[i5].setTextSize(1, 16.0f);
            this.l1[i5].setTypeface(gl.o());
            nrb.X(this.l1[i5], pqb.j5, kqbVar);
            frameLayout.addView(this.l1[i5], que.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.t1[i5] = new TextView(context);
            this.t1[i5].setTextSize(1, 14.0f);
            nrb.X(this.t1[i5], pqb.r5, kqbVar);
            this.t1[i5].setGravity(1);
            frameLayout.addView(this.t1[i5], que.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.t1;
            if (i5 == 0) {
                textViewArr[i5].setText(sc6.M0(2131748993, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.t1[i5].setTranslationY(gl.M(10.0f));
                this.l1[i5].setAlpha(0.0f);
                this.l1[i5].setTranslationY(gl.M(10.0f));
            }
        }
        if (this.o1 != null) {
            textView.setText(sc6.M0(2131748992, null));
            u9a A = this.o1.getSendMessagesHelper().A(this.o1.a());
            this.m1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.n1.a(false, A.l / 100.0f);
            this.l1[0].setText(sc6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            this.t1[1].setText(sc6.M0(2131749007, null));
            this.l1[1].setText(sc6.M0(2131749006, null));
            this.o1.getNotificationCenter().b(this, ep7.v1);
            return;
        }
        textView.setText(sc6.M0(2131748982, null));
        z9a z9aVar = (z9a) eaa.B(this.a).G.get(str);
        this.m1.setText(String.format("%d%%", Integer.valueOf(z9aVar.j)));
        this.n1.a(false, z9aVar.j / 100.0f);
        this.l1[0].setText(sc6.a0("ImportCount", null, 2131749009, gl.j0(z9aVar.i, false, false), gl.j0(z9aVar.h, false, false)));
        this.t1[1].setText(sc6.M0(2131748987, null));
        this.l1[1].setText(sc6.M0(2131748986, null));
        ep7.f(this.a).b(this, ep7.w1);
    }

    public final void E0() {
        this.r1 = true;
        this.p1.setAutoRepeat(false);
        cq5 cq5Var = this.q1;
        cq5Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(t43.g);
        Property property = View.ALPHA;
        TextView textView = this.m1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -gl.M(10.0f));
        TextView[] textViewArr = this.t1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -gl.M(10.0f));
        TextView[] textViewArr2 = this.l1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -gl.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.n1, property, 0.0f), ObjectAnimator.ofFloat(cq5Var.d, property2, gl.M(8.0f), 0.0f));
        cq5Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        cq5Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        cq5Var.c.d();
        animatorSet.start();
    }

    @Override
    public final void H() {
        super.H();
        cv1 cv1Var = this.o1;
        if (cv1Var != null) {
            cv1Var.getNotificationCenter().n(this, ep7.v1);
        } else {
            ep7.f(this.a).n(this, ep7.w1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.v1;
        q56 q56Var = this.n1;
        TextView[] textViewArr = this.l1;
        TextView textView = this.m1;
        m49 m49Var = this.p1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            cv1 cv1Var = this.o1;
            u9a A = cv1Var.getSendMessagesHelper().A(cv1Var.a());
            if (A == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - m49Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= A.p) {
                m49Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(sc6.a0("ImportCount", null, 2131749009, gl.j0(A.i, false, false), gl.j0(A.h, false, false)));
            q56Var.a(true, A.l / 100.0f);
        } else if (i == ep7.w1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            z9a z9aVar = (z9a) eaa.B(this.a).G.get(this.u1);
            if (z9aVar == null) {
                E0();
                return;
            }
            if (!this.r1 && ((180 - m49Var.getAnimatedDrawable().b0) * 16.6d) + 3000.0d >= z9aVar.n) {
                m49Var.setAutoRepeat(false);
                this.r1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(z9aVar.j)));
            textViewArr[0].setText(sc6.a0("ImportCount", null, 2131749009, gl.j0(z9aVar.i, false, false), gl.j0(z9aVar.h, false, false)));
            q56Var.a(true, z9aVar.j / 100.0f);
        }
    }

    @Override
    public final void p0() {
        try {
            super.p0();
            q56 q56Var = this.n1;
            if (q56Var != null) {
                q56Var.setProgressColor(pqb.v0(pqb.Fi, this.J0));
                q56Var.setBackColor(pqb.v0(pqb.G5, this.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
