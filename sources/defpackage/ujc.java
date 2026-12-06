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
public abstract class ujc extends qy0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final ah4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final j3a j1;
    public be9 k1;
    public be9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final pab p1;
    public final wn4 q1;
    public final tjc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new in("colorProgress", (byte) 20);
    }

    public ujc(int i, nvb nvbVar, Context context) {
        super(1, nvbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = svb.xj;
        this.z1 = svb.i6;
        int i2 = svb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = svb.G6;
        int i3 = svb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = svb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = nvbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = f10.e(context, 2131232752);
        sjc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        tjc tjcVar = new tjc(this, context, nvbVar);
        this.r1 = tjcVar;
        tjcVar.y = true;
        tjcVar.updateColors();
        tjcVar.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        frameLayout.addView(tjcVar, n0f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        wn4 wn4Var = new wn4(context, null);
        this.q1 = wn4Var;
        wn4Var.setViewType(6);
        wn4Var.x = false;
        wn4Var.setUseHeaderOffset(true);
        pab pabVar = new pab(context, wn4Var, 1, null);
        this.p1 = pabVar;
        pabVar.addView(wn4Var, 0, n0f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = fg6.M0(2131747846, null);
        hxa hxaVar = pabVar.d;
        hxaVar.setText(M0);
        String M02 = fg6.M0(2131745480, null);
        db6 db6Var = pabVar.e;
        db6Var.setText(M02);
        pabVar.setVisibility(8);
        pabVar.setAnimateLayoutChange(true);
        pabVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        hxaVar.setTag(Integer.valueOf(i6));
        nvb nvbVar2 = pabVar.n;
        qwb.X(hxaVar, i6, nvbVar2);
        db6Var.setTag(Integer.valueOf(i7));
        qwb.X(db6Var, i7, nvbVar2);
        pabVar.H = i8;
        this.b.addView(pabVar, n0f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        j3a j3aVar = new j3a(this, context, nvbVar, (byte) 6);
        this.j1 = j3aVar;
        j3aVar.setOverScrollMode(2);
        j3aVar.setTag(13);
        j3aVar.setPadding(0, 0, 0, ul.M(48.0f));
        j3aVar.setClipToPadding(false);
        j3aVar.setHideIfEmpty(false);
        qwb.l(j3aVar, 20, this.z1, nvbVar);
        getContext();
        ah4 ah4Var = new ah4(ul.M(8.0f), 0, j3aVar);
        this.H1 = ah4Var;
        ah4Var.P = false;
        j3aVar.setLayoutManager(ah4Var);
        j3aVar.setHorizontalScrollBarEnabled(false);
        j3aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(j3aVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        j3aVar.setOnScrollListener(new y6b(this, (byte) 9));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1(), 51);
        layoutParams.topMargin = ul.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, n0f.e(-1, 58, 51));
        C0(0.0f);
        j3aVar.setEmptyView(pabVar);
        j3aVar.X1 = true;
        j3aVar.Y1 = false;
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
        this.o1.addListener(new m8a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = ul.S0(f, 1.0f, svb.w0(this.A1, this.H0), svb.w0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        G(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        j3a j3aVar = this.j1;
        j3aVar.setGlowColor(i2);
        int S0 = ul.S0(f, 1.0f, svb.x0(null, this.E1, false), svb.x0(null, this.D1, false));
        int S02 = ul.S0(f, 1.0f, svb.x0(null, this.G1, false), svb.x0(null, this.F1, false));
        int childCount = j3aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = j3aVar.getChildAt(i3);
            if (childAt instanceof cg5) {
                ((cg5) childAt).a(S0, S0);
            } else if (childAt instanceof ig5) {
                ig5 ig5Var = (ig5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                ig5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        j3aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new roa(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        j3a j3aVar = this.j1;
        if (j3aVar.getChildCount() > 0) {
            ef9 L = j3aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - ul.M(8.0f);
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
        ul.v1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            qwb.X(textView, svb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(ul.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = n0f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = ul.M(30.0f);
            frameLayout.getLayoutParams().height = ul.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public sjc y0(Context context) {
        return new sjc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, n7 n7Var);

    public void F0() {
    }
}
