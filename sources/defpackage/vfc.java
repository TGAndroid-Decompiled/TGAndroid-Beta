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
public abstract class vfc extends nx0 {
    public boolean A1;
    public boolean B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public int K1;
    public final ve4 L1;
    public final boolean M1;
    public TextView l1;
    public final FrameLayout m1;
    public final yz9 n1;
    public qa9 o1;
    public qa9 p1;
    public final Drawable q1;
    public final View r1;
    public AnimatorSet s1;
    public final u6b t1;
    public final ul4 u1;
    public final ufc v1;
    public final RectF w1;
    public int x1;
    public float y1;
    public int z1;

    static {
        new qm("colorProgress", (byte) 19);
    }

    public vfc(int i, trb trbVar, Context context) {
        super(1, trbVar, context, false);
        this.w1 = new RectF();
        this.A1 = true;
        this.B1 = true;
        this.C1 = xrb.zj;
        this.D1 = xrb.i6;
        int i2 = xrb.d6;
        this.E1 = i2;
        this.F1 = i2;
        this.G1 = xrb.G6;
        int i3 = xrb.y6;
        this.H1 = i3;
        this.I1 = i3;
        int i4 = xrb.Q5;
        this.J1 = i4;
        this.K1 = i4;
        this.M1 = true;
        this.J0 = trbVar;
        L0();
        this.q0 = (byte) 75;
        this.a = i;
        this.q1 = b00.e(context, 2131232747);
        tfc E0 = E0(context);
        this.b = E0;
        E0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m1 = frameLayout;
        ufc ufcVar = new ufc(this, context, trbVar);
        this.v1 = ufcVar;
        ufcVar.y = true;
        ufcVar.updateColors();
        ufcVar.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        frameLayout.addView(ufcVar, rwe.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        ul4 ul4Var = new ul4(context, null);
        this.u1 = ul4Var;
        ul4Var.setViewType(6);
        ul4Var.x = false;
        ul4Var.setUseHeaderOffset(true);
        u6b u6bVar = new u6b(context, ul4Var, 1, null);
        this.t1 = u6bVar;
        u6bVar.addView(ul4Var, 0, rwe.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = xd6.M0(2131747890, null);
        nta ntaVar = u6bVar.d;
        ntaVar.setText(M0);
        String M02 = xd6.M0(2131745527, null);
        v86 v86Var = u6bVar.e;
        v86Var.setText(M02);
        u6bVar.setVisibility(8);
        u6bVar.setAnimateLayoutChange(true);
        u6bVar.e(true, false);
        int i6 = this.G1;
        int i7 = this.H1;
        int i8 = this.E1;
        ntaVar.setTag(Integer.valueOf(i6));
        trb trbVar2 = u6bVar.n;
        vsb.X(ntaVar, i6, trbVar2);
        v86Var.setTag(Integer.valueOf(i7));
        vsb.X(v86Var, i7, trbVar2);
        u6bVar.H = i8;
        this.b.addView(u6bVar, rwe.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        yz9 yz9Var = new yz9(this, context, trbVar, (byte) 6);
        this.n1 = yz9Var;
        yz9Var.setOverScrollMode(2);
        yz9Var.setTag(13);
        yz9Var.setPadding(0, 0, 0, hl.M(48.0f));
        yz9Var.setClipToPadding(false);
        yz9Var.setHideIfEmpty(false);
        vsb.l(yz9Var, 20, this.D1, trbVar);
        getContext();
        ve4 ve4Var = new ve4(hl.M(8.0f), 0, yz9Var);
        this.L1 = ve4Var;
        ve4Var.P = false;
        yz9Var.setLayoutManager(ve4Var);
        yz9Var.setHorizontalScrollBarEnabled(false);
        yz9Var.setVerticalScrollBarEnabled(false);
        this.b.addView(yz9Var, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        yz9Var.setOnScrollListener(new c8b(this, (byte) 7));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hl.f1(), 51);
        layoutParams.topMargin = hl.M(58.0f);
        View view = new View(context);
        this.r1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, rwe.e(-1, 58, 51));
        I0(0.0f);
        yz9Var.setEmptyView(u6bVar);
        yz9Var.X1 = true;
        yz9Var.Y1 = false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    public tfc E0(Context context) {
        return new tfc(this, context);
    }

    public abstract void F0(MotionEvent motionEvent, l7 l7Var);

    public final void G0(boolean z) {
        Integer num;
        float f;
        View view = this.r1;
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
        AnimatorSet animatorSet = this.s1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.s1 = animatorSet2;
        Property property = View.ALPHA;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        this.s1.setDuration(150L);
        this.s1.addListener(new a5a((byte) 14, this, z));
        this.s1.start();
    }

    public abstract void H0(String str);

    public final void I0(float f) {
        int i;
        this.y1 = f;
        this.z1 = hl.S0(f, 1.0f, xrb.v0(this.E1, this.J0), xrb.v0(this.F1, this.J0));
        this.q1.setColorFilter(new PorterDuffColorFilter(this.z1, PorterDuff.Mode.MULTIPLY));
        K(this.z1);
        int i2 = this.z1;
        this.H0 = i2;
        yz9 yz9Var = this.n1;
        yz9Var.setGlowColor(i2);
        int S0 = hl.S0(f, 1.0f, xrb.w0(null, this.I1, false), xrb.w0(null, this.H1, false));
        int S02 = hl.S0(f, 1.0f, xrb.w0(null, this.K1, false), xrb.w0(null, this.J1, false));
        int childCount = yz9Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = yz9Var.getChildAt(i3);
            if (childAt instanceof vd5) {
                ((vd5) childAt).a(S0, S0);
            } else if (childAt instanceof be5) {
                be5 be5Var = (be5) childAt;
                if (this.r1.getTag() != null) {
                    i = this.J1;
                } else {
                    i = this.K1;
                }
                be5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        yz9Var.invalidate();
        this.c.invalidate();
    }

    public void J0(int i) {
        this.n1.setTopGlowOffset(i);
        float f = i;
        this.m1.setTranslationY(f);
        this.t1.setTranslationY(f);
        this.b.invalidate();
    }

    public final void K0(int i) {
        if (!isShowing()) {
            return;
        }
        this.n1.getViewTreeObserver().addOnPreDrawListener(new bla(this, i, (byte) 1));
    }

    public void M0() {
        int i;
        int i2;
        yz9 yz9Var = this.n1;
        if (yz9Var.getChildCount() > 0) {
            ub9 L = yz9Var.L(0);
            if (L != null) {
                i = L.a.getTop() - hl.M(8.0f);
            } else {
                i = 0;
            }
            if (i > 0 && L != null && L.b() == 0) {
                i2 = i;
            } else {
                i2 = 0;
            }
            if (i >= 0 && L != null && L.b() == 0) {
                G0(false);
            } else {
                G0(true);
                i = i2;
            }
            if (this.x1 != i) {
                this.x1 = i;
                J0(i);
            }
        }
    }

    @Override
    public void dismiss() {
        hl.u1(this.v1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.l1 == null) {
            TextView textView = new TextView(getContext());
            this.l1 = textView;
            vsb.X(textView, xrb.j5, this.J0);
            this.l1.setTextSize(1, 20.0f);
            this.l1.setTypeface(hl.o());
            this.l1.setLines(1);
            this.l1.setMaxLines(1);
            this.l1.setSingleLine(true);
            TextView textView2 = this.l1;
            if (xd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.l1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.l1;
            FrameLayout.LayoutParams d = rwe.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.m1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).topMargin = hl.M(30.0f);
            frameLayout.getLayoutParams().height = hl.M(94.0f);
        }
        this.l1.setText(charSequence);
    }

    public void L0() {
    }
}
