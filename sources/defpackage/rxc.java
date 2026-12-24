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
public abstract class rxc extends i01 {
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
    public final mm4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final bea m1;
    public to9 n1;
    public to9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final omb s1;
    public final pt4 t1;
    public final qxc u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new ro("colorProgress", (byte) 20);
    }

    public rxc(int i, h8c h8cVar, Context context) {
        super(1, h8cVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = l8c.rj;
        this.C1 = l8c.c6;
        int i2 = l8c.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = l8c.A6;
        int i3 = l8c.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = l8c.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = h8cVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = y50.e(context, 2131232760);
        pxc z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        qxc qxcVar = new qxc(this, context, h8cVar);
        this.u1 = qxcVar;
        qxcVar.y = true;
        qxcVar.updateColors();
        qxcVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        frameLayout.addView(qxcVar, mgf.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        pt4 pt4Var = new pt4(context, null);
        this.t1 = pt4Var;
        pt4Var.setViewType(6);
        pt4Var.x = false;
        pt4Var.setUseHeaderOffset(true);
        omb ombVar = new omb(context, pt4Var, 1, null);
        this.s1 = ombVar;
        ombVar.addView(pt4Var, 0, mgf.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = xo6.M0(2131747733, null);
        e9b e9bVar = ombVar.d;
        e9bVar.setText(M0);
        String M02 = xo6.M0(2131745366, null);
        vj6 vj6Var = ombVar.e;
        vj6Var.setText(M02);
        ombVar.setVisibility(8);
        ombVar.setAnimateLayoutChange(true);
        ombVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        e9bVar.setTag(Integer.valueOf(i6));
        h8c h8cVar2 = ombVar.n;
        n9c.X(e9bVar, i6, h8cVar2);
        vj6Var.setTag(Integer.valueOf(i7));
        n9c.X(vj6Var, i7, h8cVar2);
        ombVar.K = i8;
        this.b.addView(ombVar, mgf.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        bea beaVar = new bea(this, context, h8cVar, (byte) 7);
        this.m1 = beaVar;
        beaVar.setOverScrollMode(2);
        beaVar.setTag(13);
        beaVar.setPadding(0, 0, 0, cn.M(48.0f));
        beaVar.setClipToPadding(false);
        beaVar.setHideIfEmpty(false);
        n9c.l(beaVar, 20, this.C1, h8cVar);
        getContext();
        mm4 mm4Var = new mm4(cn.M(8.0f), 0, beaVar);
        this.K1 = mm4Var;
        mm4Var.P = false;
        beaVar.setLayoutManager(mm4Var);
        beaVar.setHorizontalScrollBarEnabled(false);
        beaVar.setVerticalScrollBarEnabled(false);
        this.b.addView(beaVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        beaVar.setOnScrollListener(new ucb(this, (byte) 13));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, mgf.e(-1, 58, 51));
        D0(0.0f);
        beaVar.setEmptyView(ombVar);
        beaVar.a2 = true;
        beaVar.b2 = false;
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
        this.r1.addListener(new kua((byte) 12, this, z));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        int i;
        this.x1 = f;
        this.y1 = cn.U0(f, 1.0f, l8c.u0(this.D1, this.K0), l8c.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        F(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        bea beaVar = this.m1;
        beaVar.setGlowColor(i2);
        int U0 = cn.U0(f, 1.0f, l8c.v0(null, this.H1, false), l8c.v0(null, this.G1, false));
        int U02 = cn.U0(f, 1.0f, l8c.v0(null, this.J1, false), l8c.v0(null, this.I1, false));
        int childCount = beaVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = beaVar.getChildAt(i3);
            if (childAt instanceof go5) {
                ((go5) childAt).a(U0, U0);
            } else if (childAt instanceof mo5) {
                mo5 mo5Var = (mo5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                mo5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        beaVar.invalidate();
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
        this.m1.getViewTreeObserver().addOnPreDrawListener(new d0b(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        bea beaVar = this.m1;
        if (beaVar.getChildCount() > 0) {
            vp9 N = beaVar.N(0);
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
            n9c.X(textView, l8c.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(cn.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = mgf.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = cn.M(30.0f);
            frameLayout.getLayoutParams().height = cn.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    public pxc z0(Context context) {
        return new pxc(this, context);
    }

    public void G0() {
    }
}
