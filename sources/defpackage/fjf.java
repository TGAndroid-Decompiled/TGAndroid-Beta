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
public abstract class fjf extends sy0 {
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
    public final jg4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final u98 m1;
    public qb9 n1;
    public qb9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final r5b s1;
    public final zm4 t1;
    public final ejf u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new eo("colorProgress", (byte) 20);
    }

    public fjf(int i, wue wueVar, Context context) {
        super(1, wueVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = ave.rj;
        this.C1 = ave.c6;
        int i2 = ave.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = ave.A6;
        int i3 = ave.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = ave.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = wueVar;
        F0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = c50.e(context, 2131232760);
        djf y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        ejf ejfVar = new ejf(this, context, wueVar);
        this.u1 = ejfVar;
        ejfVar.y = true;
        ejfVar.updateColors();
        ejfVar.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        frameLayout.addView(ejfVar, g2i.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        zm4 zm4Var = new zm4(context, null);
        this.t1 = zm4Var;
        zm4Var.setViewType(6);
        zm4Var.x = false;
        zm4Var.setUseHeaderOffset(true);
        r5b r5bVar = new r5b(context, zm4Var, 1, null);
        this.s1 = r5bVar;
        r5bVar.addView(zm4Var, 0, g2i.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = rf6.M0(2131747703, null);
        ysa ysaVar = r5bVar.d;
        ysaVar.setText(M0);
        String M02 = rf6.M0(2131745336, null);
        aa6 aa6Var = r5bVar.e;
        aa6Var.setText(M02);
        r5bVar.setVisibility(8);
        r5bVar.setAnimateLayoutChange(true);
        r5bVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        ysaVar.setTag(Integer.valueOf(i6));
        wue wueVar2 = r5bVar.n;
        bwe.X(ysaVar, i6, wueVar2);
        aa6Var.setTag(Integer.valueOf(i7));
        bwe.X(aa6Var, i7, wueVar2);
        r5bVar.K = i8;
        this.b.addView(r5bVar, g2i.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        u98 u98Var = new u98(this, context, wueVar, (byte) 11);
        this.m1 = u98Var;
        u98Var.setOverScrollMode(2);
        u98Var.setTag(13);
        u98Var.setPadding(0, 0, 0, pm.M(48.0f));
        u98Var.setClipToPadding(false);
        u98Var.setHideIfEmpty(false);
        bwe.l(u98Var, 20, this.C1, wueVar);
        getContext();
        jg4 jg4Var = new jg4(pm.M(8.0f), 0, u98Var);
        this.K1 = jg4Var;
        jg4Var.P = false;
        u98Var.setLayoutManager(jg4Var);
        u98Var.setHorizontalScrollBarEnabled(false);
        u98Var.setVerticalScrollBarEnabled(false);
        this.b.addView(u98Var, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        u98Var.setOnScrollListener(new pma(this, (byte) 20));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, g2i.e(-1, 58, 51));
        C0(0.0f);
        u98Var.setEmptyView(r5bVar);
        u98Var.a2 = true;
        u98Var.b2 = false;
    }

    public final void A0(boolean z) {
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
        this.r1.addListener(new gka(this, z, (byte) 11));
        this.r1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.x1 = f;
        this.y1 = pm.U0(f, 1.0f, ave.u0(this.D1, this.K0), ave.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        u98 u98Var = this.m1;
        u98Var.setGlowColor(i2);
        int U0 = pm.U0(f, 1.0f, ave.v0(null, this.H1, false), ave.v0(null, this.G1, false));
        int U02 = pm.U0(f, 1.0f, ave.v0(null, this.J1, false), ave.v0(null, this.I1, false));
        int childCount = u98Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = u98Var.getChildAt(i3);
            if (childAt instanceof pf5) {
                ((pf5) childAt).a(U0, U0);
            } else if (childAt instanceof vf5) {
                vf5 vf5Var = (vf5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                vf5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        u98Var.invalidate();
        this.c.invalidate();
    }

    public void D0(int i) {
        this.m1.setTopGlowOffset(i);
        float f = i;
        this.l1.setTranslationY(f);
        this.s1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void E0(int i) {
        if (!isShowing()) {
            return;
        }
        this.m1.getViewTreeObserver().addOnPreDrawListener(new jka(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        u98 u98Var = this.m1;
        if (u98Var.getChildCount() > 0) {
            rc9 N = u98Var.N(0);
            if (N != null) {
                i = N.a.getTop() - pm.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && N != null && N.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && N != null && N.b() == 0) {
                A0(false);
            } else {
                A0(true);
                i = i2;
            }
            if (this.w1 != i) {
                this.w1 = i;
                D0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        pm.x1(this.u1.O);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            bwe.X(textView, ave.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(pm.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = g2i.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = pm.M(30.0f);
            frameLayout.getLayoutParams().height = pm.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    public djf y0(Context context) {
        return new djf(this, context);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
