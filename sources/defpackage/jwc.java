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
public abstract class jwc extends h01 {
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
    public final km4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final bda m1;
    public tn9 n1;
    public tn9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final plb s1;
    public final nt4 t1;
    public final iwc u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new ro("colorProgress", (byte) 20);
    }

    public jwc(int i, z6c z6cVar, Context context) {
        super(1, z6cVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = d7c.rj;
        this.C1 = d7c.c6;
        int i2 = d7c.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = d7c.A6;
        int i3 = d7c.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = d7c.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = z6cVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = y50.e(context, 2131232760);
        hwc z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        iwc iwcVar = new iwc(this, context, z6cVar);
        this.u1 = iwcVar;
        iwcVar.y = true;
        iwcVar.updateColors();
        iwcVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        frameLayout.addView(iwcVar, eff.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        nt4 nt4Var = new nt4(context, null);
        this.t1 = nt4Var;
        nt4Var.setViewType(6);
        nt4Var.x = false;
        nt4Var.setUseHeaderOffset(true);
        plb plbVar = new plb(context, nt4Var, 1, null);
        this.s1 = plbVar;
        plbVar.addView(nt4Var, 0, eff.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = uo6.M0(2131747736, null);
        f8b f8bVar = plbVar.d;
        f8bVar.setText(M0);
        String M02 = uo6.M0(2131745369, null);
        tj6 tj6Var = plbVar.e;
        tj6Var.setText(M02);
        plbVar.setVisibility(8);
        plbVar.setAnimateLayoutChange(true);
        plbVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        f8bVar.setTag(Integer.valueOf(i6));
        z6c z6cVar2 = plbVar.n;
        f8c.X(f8bVar, i6, z6cVar2);
        tj6Var.setTag(Integer.valueOf(i7));
        f8c.X(tj6Var, i7, z6cVar2);
        plbVar.K = i8;
        this.b.addView(plbVar, eff.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        bda bdaVar = new bda(this, context, z6cVar, (byte) 7);
        this.m1 = bdaVar;
        bdaVar.setOverScrollMode(2);
        bdaVar.setTag(13);
        bdaVar.setPadding(0, 0, 0, cn.M(48.0f));
        bdaVar.setClipToPadding(false);
        bdaVar.setHideIfEmpty(false);
        f8c.l(bdaVar, 20, this.C1, z6cVar);
        getContext();
        km4 km4Var = new km4(cn.M(8.0f), 0, bdaVar);
        this.K1 = km4Var;
        km4Var.P = false;
        bdaVar.setLayoutManager(km4Var);
        bdaVar.setHorizontalScrollBarEnabled(false);
        bdaVar.setVerticalScrollBarEnabled(false);
        this.b.addView(bdaVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        bdaVar.setOnScrollListener(new wbb(this, (byte) 13));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, eff.e(-1, 58, 51));
        D0(0.0f);
        bdaVar.setEmptyView(plbVar);
        bdaVar.a2 = true;
        bdaVar.b2 = false;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public abstract void A0(MotionEvent motionEvent, n7 n7Var);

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
        this.r1.addListener(new kta((byte) 12, this, z));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        int i;
        this.x1 = f;
        this.y1 = cn.U0(f, 1.0f, d7c.u0(this.D1, this.K0), d7c.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        F(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        bda bdaVar = this.m1;
        bdaVar.setGlowColor(i2);
        int U0 = cn.U0(f, 1.0f, d7c.v0(null, this.H1, false), d7c.v0(null, this.G1, false));
        int U02 = cn.U0(f, 1.0f, d7c.v0(null, this.J1, false), d7c.v0(null, this.I1, false));
        int childCount = bdaVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = bdaVar.getChildAt(i3);
            if (childAt instanceof co5) {
                ((co5) childAt).a(U0, U0);
            } else if (childAt instanceof io5) {
                io5 io5Var = (io5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                io5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        bdaVar.invalidate();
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
        this.m1.getViewTreeObserver().addOnPreDrawListener(new dza(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        bda bdaVar = this.m1;
        if (bdaVar.getChildCount() > 0) {
            vo9 N = bdaVar.N(0);
            if (N != null) {
                i = N.a.getTop() - cn.M(8.0f);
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
        cn.x1(this.u1.O);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            f8c.X(textView, d7c.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(cn.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (uo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = eff.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = cn.M(30.0f);
            frameLayout.getLayoutParams().height = cn.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    public hwc z0(Context context) {
        return new hwc(this, context);
    }

    public void G0() {
    }
}
