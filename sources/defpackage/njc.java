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
public abstract class njc extends ly0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final wg4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final y2a j1;
    public sd9 k1;
    public sd9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final gab p1;
    public final vn4 q1;
    public final mjc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new dn("colorProgress", (byte) 20);
    }

    public njc(int i, hvb hvbVar, Context context) {
        super(1, hvbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = lvb.zj;
        this.z1 = lvb.i6;
        int i2 = lvb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = lvb.G6;
        int i3 = lvb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = lvb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = hvbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = a10.e(context, 2131232752);
        ljc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        mjc mjcVar = new mjc(this, context, hvbVar);
        this.r1 = mjcVar;
        mjcVar.y = true;
        mjcVar.updateColors();
        mjcVar.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        frameLayout.addView(mjcVar, j0f.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        vn4 vn4Var = new vn4(context, null);
        this.q1 = vn4Var;
        vn4Var.setViewType(6);
        vn4Var.x = false;
        vn4Var.setUseHeaderOffset(true);
        gab gabVar = new gab(context, vn4Var, 1, null);
        this.p1 = gabVar;
        gabVar.addView(vn4Var, 0, j0f.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = ag6.M0(2131747845, null);
        ywa ywaVar = gabVar.d;
        ywaVar.setText(M0);
        String M02 = ag6.M0(2131745479, null);
        ya6 ya6Var = gabVar.e;
        ya6Var.setText(M02);
        gabVar.setVisibility(8);
        gabVar.setAnimateLayoutChange(true);
        gabVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        ywaVar.setTag(Integer.valueOf(i6));
        hvb hvbVar2 = gabVar.n;
        jwb.X(ywaVar, i6, hvbVar2);
        ya6Var.setTag(Integer.valueOf(i7));
        jwb.X(ya6Var, i7, hvbVar2);
        gabVar.H = i8;
        this.b.addView(gabVar, j0f.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        y2a y2aVar = new y2a(this, context, hvbVar, (byte) 6);
        this.j1 = y2aVar;
        y2aVar.setOverScrollMode(2);
        y2aVar.setTag(13);
        y2aVar.setPadding(0, 0, 0, pl.M(48.0f));
        y2aVar.setClipToPadding(false);
        y2aVar.setHideIfEmpty(false);
        jwb.l(y2aVar, 20, this.z1, hvbVar);
        getContext();
        wg4 wg4Var = new wg4(pl.M(8.0f), 0, y2aVar);
        this.H1 = wg4Var;
        wg4Var.P = false;
        y2aVar.setLayoutManager(wg4Var);
        y2aVar.setHorizontalScrollBarEnabled(false);
        y2aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(y2aVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        y2aVar.setOnScrollListener(new p6b(this, (byte) 9));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1(), 51);
        layoutParams.topMargin = pl.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, j0f.e(-1, 58, 51));
        C0(0.0f);
        y2aVar.setEmptyView(gabVar);
        y2aVar.X1 = true;
        y2aVar.Y1 = false;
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
        this.o1.addListener(new b8a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = pl.S0(f, 1.0f, lvb.v0(this.A1, this.H0), lvb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        G(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        y2a y2aVar = this.j1;
        y2aVar.setGlowColor(i2);
        int S0 = pl.S0(f, 1.0f, lvb.w0(null, this.E1, false), lvb.w0(null, this.D1, false));
        int S02 = pl.S0(f, 1.0f, lvb.w0(null, this.G1, false), lvb.w0(null, this.F1, false));
        int childCount = y2aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = y2aVar.getChildAt(i3);
            if (childAt instanceof wf5) {
                ((wf5) childAt).a(S0, S0);
            } else if (childAt instanceof cg5) {
                cg5 cg5Var = (cg5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                cg5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        y2aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new foa(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        y2a y2aVar = this.j1;
        if (y2aVar.getChildCount() > 0) {
            ue9 L = y2aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - pl.M(8.0f);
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
        pl.v1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            jwb.X(textView, lvb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(pl.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (ag6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = j0f.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = pl.M(30.0f);
            frameLayout.getLayoutParams().height = pl.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public ljc y0(Context context) {
        return new ljc(this, context);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public abstract void z0(MotionEvent motionEvent, m7 m7Var);

    public void F0() {
    }
}
