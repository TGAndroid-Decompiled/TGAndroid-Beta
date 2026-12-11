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
public abstract class ekc extends vy0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final dh4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final k3a j1;
    public xe9 k1;
    public xe9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final gbb p1;
    public final ao4 q1;
    public final dkc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new on("colorProgress", (byte) 20);
    }

    public ekc(int i, ewb ewbVar, Context context) {
        super(1, ewbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = jwb.xj;
        this.z1 = jwb.i6;
        int i2 = jwb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = jwb.G6;
        int i3 = jwb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = jwb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = ewbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = j10.e(context, 2131232755);
        bkc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        dkc dkcVar = new dkc(this, context, ewbVar);
        this.r1 = dkcVar;
        dkcVar.y = true;
        dkcVar.updateColors();
        dkcVar.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        frameLayout.addView(dkcVar, b1f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        ao4 ao4Var = new ao4(context, null);
        this.q1 = ao4Var;
        ao4Var.setViewType(6);
        ao4Var.x = false;
        ao4Var.setUseHeaderOffset(true);
        gbb gbbVar = new gbb(context, ao4Var, 1, null);
        this.p1 = gbbVar;
        gbbVar.addView(ao4Var, 0, b1f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = jh6.M0(2131747829, null);
        xxa xxaVar = gbbVar.d;
        xxaVar.setText(M0);
        String M02 = jh6.M0(2131745463, null);
        hc6 hc6Var = gbbVar.e;
        hc6Var.setText(M02);
        gbbVar.setVisibility(8);
        gbbVar.setAnimateLayoutChange(true);
        gbbVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        xxaVar.setTag(Integer.valueOf(i6));
        ewb ewbVar2 = gbbVar.n;
        hxb.X(xxaVar, i6, ewbVar2);
        hc6Var.setTag(Integer.valueOf(i7));
        hxb.X(hc6Var, i7, ewbVar2);
        gbbVar.H = i8;
        this.b.addView(gbbVar, b1f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        k3a k3aVar = new k3a(this, context, ewbVar, (byte) 7);
        this.j1 = k3aVar;
        k3aVar.setOverScrollMode(2);
        k3aVar.setTag(13);
        k3aVar.setPadding(0, 0, 0, am.M(48.0f));
        k3aVar.setClipToPadding(false);
        k3aVar.setHideIfEmpty(false);
        hxb.l(k3aVar, 20, this.z1, ewbVar);
        getContext();
        dh4 dh4Var = new dh4(am.M(8.0f), 0, k3aVar);
        this.H1 = dh4Var;
        dh4Var.P = false;
        k3aVar.setLayoutManager(dh4Var);
        k3aVar.setHorizontalScrollBarEnabled(false);
        k3aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(k3aVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        k3aVar.setOnScrollListener(new y6b(this, (byte) 10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1(), 51);
        layoutParams.topMargin = am.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, b1f.e(-1, 58, 51));
        C0(0.0f);
        k3aVar.setEmptyView(gbbVar);
        k3aVar.X1 = true;
        k3aVar.Y1 = false;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        float f;
        View view = this.n1;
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
        AnimatorSet animatorSet = this.o1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.o1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.o1.setDuration(150L);
        this.o1.addListener(new z8a((byte) 13, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = am.T0(f, 1.0f, jwb.w0(this.A1, this.H0), jwb.w0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        G(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        k3a k3aVar = this.j1;
        k3aVar.setGlowColor(i2);
        int T0 = am.T0(f, 1.0f, jwb.x0(null, this.E1, false), jwb.x0(null, this.D1, false));
        int T02 = am.T0(f, 1.0f, jwb.x0(null, this.G1, false), jwb.x0(null, this.F1, false));
        int childCount = k3aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = k3aVar.getChildAt(i3);
            if (childAt instanceof gh5) {
                ((gh5) childAt).a(T0, T0);
            } else if (childAt instanceof mh5) {
                mh5 mh5Var = (mh5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                mh5Var.f(i, T02);
            }
        }
        this.b.invalidate();
        k3aVar.invalidate();
        this.c.invalidate();
    }

    public void D0(int i) {
        this.j1.setTopGlowOffset(i);
        float f = i;
        this.i1.setTranslationY(f);
        this.p1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void E0(int i) {
        if (!isShowing()) {
            return;
        }
        this.j1.getViewTreeObserver().addOnPreDrawListener(new fpa(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        k3a k3aVar = this.j1;
        if (k3aVar.getChildCount() > 0) {
            zf9 L = k3aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - am.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && L != null && L.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && L != null && L.b() == 0) {
                A0(false);
            } else {
                A0(true);
                i = i2;
            }
            if (this.t1 != i) {
                this.t1 = i;
                D0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        am.w1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            hxb.X(textView, jwb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(am.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = b1f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = am.M(30.0f);
            frameLayout.getLayoutParams().height = am.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public bkc y0(Context context) {
        return new bkc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
