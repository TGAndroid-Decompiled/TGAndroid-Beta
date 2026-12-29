package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class cbf extends dz0 {
    public boolean A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public final ni4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final le8 m1;
    public bh9 n1;
    public bh9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final scb s1;
    public final lp4 t1;
    public final bbf u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new bo("colorProgress", (byte) 20);
    }

    public cbf(int i, ule uleVar, Context context) {
        super(1, uleVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = yle.rj;
        this.C1 = yle.c6;
        int i2 = yle.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = yle.A6;
        int i3 = yle.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = yle.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = uleVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = h50.e(context, 2131232760);
        abf z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        bbf bbfVar = new bbf(this, context, uleVar);
        this.u1 = bbfVar;
        bbfVar.y = true;
        bbfVar.updateColors();
        bbfVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        frameLayout.addView(bbfVar, euh.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        lp4 lp4Var = new lp4(context, null);
        this.t1 = lp4Var;
        lp4Var.setViewType(6);
        lp4Var.x = false;
        lp4Var.setUseHeaderOffset(true);
        scb scbVar = new scb(context, lp4Var, 1, null);
        this.s1 = scbVar;
        scbVar.addView(lp4Var, 0, euh.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = fj6.M0(2131747703, null);
        qza qzaVar = scbVar.d;
        qzaVar.setText(M0);
        String M02 = fj6.M0(2131745336, null);
        od6 od6Var = scbVar.e;
        od6Var.setText(M02);
        scbVar.setVisibility(8);
        scbVar.setAnimateLayoutChange(true);
        scbVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        qzaVar.setTag(Integer.valueOf(i6));
        ule uleVar2 = scbVar.n;
        ane.X(qzaVar, i6, uleVar2);
        od6Var.setTag(Integer.valueOf(i7));
        ane.X(od6Var, i7, uleVar2);
        scbVar.K = i8;
        this.b.addView(scbVar, euh.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        le8 le8Var = new le8(this, context, uleVar, (byte) 10);
        this.m1 = le8Var;
        le8Var.setOverScrollMode(2);
        le8Var.setTag(13);
        le8Var.setPadding(0, 0, 0, nm.M(48.0f));
        le8Var.setClipToPadding(false);
        le8Var.setHideIfEmpty(false);
        ane.l(le8Var, 20, this.C1, uleVar);
        getContext();
        ni4 ni4Var = new ni4(nm.M(8.0f), 0, le8Var);
        this.K1 = ni4Var;
        ni4Var.P = false;
        le8Var.setLayoutManager(ni4Var);
        le8Var.setHorizontalScrollBarEnabled(false);
        le8Var.setVerticalScrollBarEnabled(false);
        this.b.addView(le8Var, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        le8Var.setOnScrollListener(new aua(this, (byte) 19));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, euh.e(-1, 58, 51));
        D0(0.0f);
        le8Var.setEmptyView(scbVar);
        le8Var.a2 = true;
        le8Var.b2 = false;
    }

    public abstract void A0(MotionEvent motionEvent, l7 l7Var);

    public final void B0(boolean z) {
        Integer num;
        float f;
        View view = this.q1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        if (z) {
            view.setVisibility(0);
        }
        AnimatorSet animatorSet = this.r1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.r1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.r1.setDuration(150L);
        this.r1.addListener(new uqa(this, z, (byte) 11));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        int i;
        this.x1 = f;
        this.y1 = nm.U0(f, 1.0f, yle.u0(this.D1, this.K0), yle.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        le8 le8Var = this.m1;
        le8Var.setGlowColor(i2);
        int U0 = nm.U0(f, 1.0f, yle.v0(null, this.H1, false), yle.v0(null, this.G1, false));
        int U02 = nm.U0(f, 1.0f, yle.v0(null, this.J1, false), yle.v0(null, this.I1, false));
        int childCount = le8Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = le8Var.getChildAt(i3);
            if (childAt instanceof oi5) {
                ((oi5) childAt).a(U0, U0);
            } else if (childAt instanceof ui5) {
                ui5 ui5Var = (ui5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                ui5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        le8Var.invalidate();
        this.c.invalidate();
    }

    public void E0(int i) {
        this.m1.setTopGlowOffset(i);
        float f = i;
        this.l1.setTranslationY(f);
        this.s1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void F0(int i) {
        if (!isShowing()) {
            return;
        }
        this.m1.getViewTreeObserver().addOnPreDrawListener(new xqa(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        le8 le8Var = this.m1;
        if (le8Var.getChildCount() > 0) {
            ci9 N = le8Var.N(0);
            if (N != null) {
                i = N.a.getTop() - nm.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && N != null && N.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && N != null && N.b() == 0) {
                B0(false);
            } else {
                B0(true);
                i = i2;
            }
            if (this.w1 != i) {
                this.w1 = i;
                E0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        nm.x1(this.u1.O);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            ane.X(textView, yle.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(nm.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = euh.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = nm.M(30.0f);
            frameLayout.getLayoutParams().height = nm.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public abf z0(Context context) {
        return new abf(this, context);
    }

    public void G0() {
    }
}
