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
public abstract class nkc extends vy0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final eh4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final t3a j1;
    public gf9 k1;
    public gf9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final kbb p1;
    public final bo4 q1;
    public final mkc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pn("colorProgress", (byte) 20);
    }

    public nkc(int i, iwb iwbVar, Context context) {
        super(1, iwbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = nwb.xj;
        this.z1 = nwb.i6;
        int i2 = nwb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = nwb.G6;
        int i3 = nwb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = nwb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = iwbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = k10.e(context, 2131232755);
        lkc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        mkc mkcVar = new mkc(this, context, iwbVar);
        this.r1 = mkcVar;
        mkcVar.y = true;
        mkcVar.updateColors();
        mkcVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        frameLayout.addView(mkcVar, k1f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        bo4 bo4Var = new bo4(context, null);
        this.q1 = bo4Var;
        bo4Var.setViewType(6);
        bo4Var.x = false;
        bo4Var.setUseHeaderOffset(true);
        kbb kbbVar = new kbb(context, bo4Var, 1, null);
        this.p1 = kbbVar;
        kbbVar.addView(bo4Var, 0, k1f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = kh6.M0(2131747837, null);
        dya dyaVar = kbbVar.d;
        dyaVar.setText(M0);
        String M02 = kh6.M0(2131745471, null);
        ic6 ic6Var = kbbVar.e;
        ic6Var.setText(M02);
        kbbVar.setVisibility(8);
        kbbVar.setAnimateLayoutChange(true);
        kbbVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        dyaVar.setTag(Integer.valueOf(i6));
        iwb iwbVar2 = kbbVar.n;
        lxb.X(dyaVar, i6, iwbVar2);
        ic6Var.setTag(Integer.valueOf(i7));
        lxb.X(ic6Var, i7, iwbVar2);
        kbbVar.H = i8;
        this.b.addView(kbbVar, k1f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        t3a t3aVar = new t3a(this, context, iwbVar, (byte) 7);
        this.j1 = t3aVar;
        t3aVar.setOverScrollMode(2);
        t3aVar.setTag(13);
        t3aVar.setPadding(0, 0, 0, bm.M(48.0f));
        t3aVar.setClipToPadding(false);
        t3aVar.setHideIfEmpty(false);
        lxb.l(t3aVar, 20, this.z1, iwbVar);
        getContext();
        eh4 eh4Var = new eh4(bm.M(8.0f), 0, t3aVar);
        this.H1 = eh4Var;
        eh4Var.P = false;
        t3aVar.setLayoutManager(eh4Var);
        t3aVar.setHorizontalScrollBarEnabled(false);
        t3aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(t3aVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        t3aVar.setOnScrollListener(new c7b(this, (byte) 10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, k1f.e(-1, 58, 51));
        C0(0.0f);
        t3aVar.setEmptyView(kbbVar);
        t3aVar.X1 = true;
        t3aVar.Y1 = false;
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
        this.o1.addListener(new h9a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = bm.T0(f, 1.0f, nwb.w0(this.A1, this.H0), nwb.w0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        t3a t3aVar = this.j1;
        t3aVar.setGlowColor(i2);
        int T0 = bm.T0(f, 1.0f, nwb.x0(null, this.E1, false), nwb.x0(null, this.D1, false));
        int T02 = bm.T0(f, 1.0f, nwb.x0(null, this.G1, false), nwb.x0(null, this.F1, false));
        int childCount = t3aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = t3aVar.getChildAt(i3);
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
        t3aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new mpa(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        t3a t3aVar = this.j1;
        if (t3aVar.getChildCount() > 0) {
            ig9 L = t3aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - bm.M(8.0f);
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
        bm.w1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            lxb.X(textView, nwb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(bm.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = k1f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = bm.M(30.0f);
            frameLayout.getLayoutParams().height = bm.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public lkc y0(Context context) {
        return new lkc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
