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
public final class j06 extends jz0 implements r18 {
    public final TextView[] k1;
    public final TextView l1;
    public final kg6 m1;
    public final zw1 n1;
    public final ei9 o1;
    public final i06 p1;
    public boolean q1;
    public final bi9 r1;
    public final TextView[] s1;
    public final String t1;

    public j06(Context context, String str, zw1 zw1Var, f6c f6cVar) {
        super(1, f6cVar, context, false);
        this.k1 = new TextView[2];
        this.s1 = new TextView[2];
        ff5 ff5Var = new ff5(this, (byte) 20);
        this.x0 = false;
        this.w0 = false;
        this.n1 = zw1Var;
        this.t1 = str;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 20.0f);
        int i = j6c.d5;
        m7c.X(textView, i, f6cVar);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 17.0f, 20.0f, 17.0f, 0.0f));
        bi9 bi9Var = new bi9(2131624078, cm.M(120.0f), cm.M(120.0f), false, null);
        this.r1 = bi9Var;
        bi9Var.F(true);
        ?? imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setAutoRepeat(true);
        imageView.f(2131624079, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, zdf.d(160, 160.0f, 49, 17.0f, 79.0f, 17.0f, 0.0f));
        imageView.getAnimatedDrawable().O(178, ff5Var);
        TextView textView2 = new TextView(context);
        this.l1 = textView2;
        wz8.w(textView2, 1, 24.0f);
        m7c.X(textView2, i, f6cVar);
        frameLayout.addView(textView2, zdf.d(-2, -2.0f, 49, 17.0f, 262.0f, 17.0f, 0.0f));
        kg6 kg6Var = new kg6(getContext());
        this.m1 = kg6Var;
        int i2 = j6c.xi;
        kg6Var.setProgressColor(j6c.u0(i2, this.K0));
        kg6Var.setBackColor(j6c.u0(j6c.A5, this.K0));
        frameLayout.addView(kg6Var, zdf.d(-1, 4.0f, 51, 50.0f, 307.0f, 50.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        int M = cm.M(4.0f);
        int u0 = j6c.u0(i2, f6cVar);
        int i3 = j6c.zi;
        int u02 = j6c.u0(i3, f6cVar);
        w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
        i7c M2 = m7c.M(i2);
        i7c M3 = m7c.M(i3);
        view.setBackground(g0);
        m7c.j(view, g0, M2, M3, f6cVar);
        frameLayout2.addView(view, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout2.d = linearLayout;
        linearLayout.setOrientation(0);
        frameLayout2.addView(linearLayout, zdf.e(-2, -2, 17));
        ?? imageView2 = new ImageView(context);
        frameLayout2.c = imageView2;
        int M4 = cm.M(20.0f);
        int i4 = j6c.Bi;
        ShapeDrawable H = j6c.H(M4, j6c.u0(i4, f6cVar));
        i7c M5 = m7c.M(i4);
        imageView2.setBackground(H);
        m7c.j(imageView2, H, M5, null, f6cVar);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView2, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView2.f(2131624077, 26, 26, null);
        imageView2.setScaleX(0.8f);
        imageView2.setScaleY(0.8f);
        linearLayout.addView((View) imageView2, zdf.r(20, 20, 16));
        TextView textView3 = new TextView(context);
        frameLayout2.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(17);
        nk4.w(textView3, i4, f6cVar, 1, 14.0f);
        linearLayout.addView(textView3, zdf.t(-2, -2, 16, 10, 0, 0, 0));
        this.p1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(on6.M0(2131748947, null));
        frameLayout2.setVisibility(4);
        view.setOnClickListener(new ck5(this, (byte) 13));
        view.setPivotY(cm.M(48.0f));
        view.setScaleY(0.04f);
        frameLayout.addView((View) frameLayout2, zdf.d(-1, 50.0f, 51, 34.0f, 247.0f, 34.0f, 0.0f));
        for (int i5 = 0; i5 < 2; i5++) {
            this.k1[i5] = new TextView(context);
            this.k1[i5].setTextSize(1, 16.0f);
            this.k1[i5].setTypeface(cm.o());
            m7c.X(this.k1[i5], j6c.d5, f6cVar);
            frameLayout.addView(this.k1[i5], zdf.d(-2, -2.0f, 49, 17.0f, 340.0f, 17.0f, 0.0f));
            this.s1[i5] = new TextView(context);
            this.s1[i5].setTextSize(1, 14.0f);
            m7c.X(this.s1[i5], j6c.l5, f6cVar);
            this.s1[i5].setGravity(1);
            frameLayout.addView(this.s1[i5], zdf.d(-2, -2.0f, 49, 30.0f, 368.0f, 30.0f, 44.0f));
            TextView[] textViewArr = this.s1;
            if (i5 == 0) {
                textViewArr[i5].setText(on6.M0(2131748932, null));
            } else {
                textViewArr[i5].setAlpha(0.0f);
                this.s1[i5].setTranslationY(cm.M(10.0f));
                this.k1[i5].setAlpha(0.0f);
                this.k1[i5].setTranslationY(cm.M(10.0f));
            }
        }
        if (this.n1 != null) {
            textView.setText(on6.M0(2131748931, null));
            eoa A = this.n1.getSendMessagesHelper().A(this.n1.a());
            this.l1.setText(String.format("%d%%", Integer.valueOf(A.l)));
            this.m1.a(false, A.l / 100.0f);
            this.k1[0].setText(on6.a0("ImportCount", null, 2131748948, cm.j0(A.i, false, false), cm.j0(A.h, false, false)));
            this.s1[1].setText(on6.M0(2131748946, null));
            this.k1[1].setText(on6.M0(2131748945, null));
            this.n1.getNotificationCenter().b(this, v18.x1);
            return;
        }
        textView.setText(on6.M0(2131748921, null));
        ioa ioaVar = (ioa) noa.B(this.a).J.get(str);
        this.l1.setText(String.format("%d%%", Integer.valueOf(ioaVar.j)));
        this.m1.a(false, ioaVar.j / 100.0f);
        this.k1[0].setText(on6.a0("ImportCount", null, 2131748948, cm.j0(ioaVar.i, false, false), cm.j0(ioaVar.h, false, false)));
        this.s1[1].setText(on6.M0(2131748926, null));
        this.k1[1].setText(on6.M0(2131748925, null));
        v18.f(this.a).b(this, v18.y1);
    }

    @Override
    public final void C() {
        super.C();
        zw1 zw1Var = this.n1;
        if (zw1Var != null) {
            zw1Var.getNotificationCenter().n(this, v18.x1);
        } else {
            v18.f(this.a).n(this, v18.y1);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.x1;
        kg6 kg6Var = this.m1;
        TextView[] textViewArr = this.k1;
        TextView textView = this.l1;
        ei9 ei9Var = this.o1;
        if (i == i3) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            zw1 zw1Var = this.n1;
            eoa A = zw1Var.getSendMessagesHelper().A(zw1Var.a());
            if (A == null) {
                x0();
                return;
            }
            if (!this.q1 && ((180 - ei9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= A.p) {
                ei9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(A.l)));
            textViewArr[0].setText(on6.a0("ImportCount", null, 2131748948, cm.j0(A.i, false, false), cm.j0(A.h, false, false)));
            kg6Var.a(true, A.l / 100.0f);
        } else if (i == v18.y1) {
            if (objArr.length > 1) {
                dismiss();
                return;
            }
            ioa ioaVar = (ioa) noa.B(this.a).J.get(this.t1);
            if (ioaVar == null) {
                x0();
                return;
            }
            if (!this.q1 && ((180 - ei9Var.getAnimatedDrawable().e0) * 16.6d) + 3000.0d >= ioaVar.n) {
                ei9Var.setAutoRepeat(false);
                this.q1 = true;
            }
            textView.setText(String.format("%d%%", Integer.valueOf(ioaVar.j)));
            textViewArr[0].setText(on6.a0("ImportCount", null, 2131748948, cm.j0(ioaVar.i, false, false), cm.j0(ioaVar.h, false, false)));
            kg6Var.a(true, ioaVar.j / 100.0f);
        }
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            kg6 kg6Var = this.m1;
            if (kg6Var != null) {
                kg6Var.setProgressColor(j6c.u0(j6c.xi, this.K0));
                kg6Var.setBackColor(j6c.u0(j6c.A5, this.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void x0() {
        this.q1 = true;
        this.o1.setAutoRepeat(false);
        i06 i06Var = this.p1;
        i06Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(i83.g);
        Property property = View.ALPHA;
        TextView textView = this.l1;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, 0.0f);
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, -cm.M(10.0f));
        TextView[] textViewArr = this.s1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textViewArr[0], property, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textViewArr[0], property2, -cm.M(10.0f));
        TextView[] textViewArr2 = this.k1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textViewArr2[0], property, 0.0f), ObjectAnimator.ofFloat(textViewArr2[0], property2, -cm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, 0.0f), ObjectAnimator.ofFloat(textViewArr2[1], property, 1.0f), ObjectAnimator.ofFloat(textViewArr2[1], property2, 0.0f), ObjectAnimator.ofFloat(this.m1, property, 0.0f), ObjectAnimator.ofFloat(i06Var.d, property2, cm.M(8.0f), 0.0f));
        i06Var.a.animate().scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        i06Var.c.animate().scaleY(1.0f).scaleX(1.0f).setInterpolator(new OvershootInterpolator(1.02f)).setDuration(250L).start();
        i06Var.c.d();
        animatorSet.start();
    }
}
