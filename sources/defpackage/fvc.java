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
public abstract class fvc extends jz0 {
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
    public final il4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final mca m1;
    public an9 n1;
    public an9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final rkb s1;
    public final js4 t1;
    public final evc u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new qn("colorProgress", (byte) 20);
    }

    public fvc(int i, f6c f6cVar, Context context) {
        super(1, f6cVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = j6c.rj;
        this.C1 = j6c.c6;
        int i2 = j6c.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = j6c.A6;
        int i3 = j6c.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = j6c.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = f6cVar;
        F0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = y40.e(context, 2131232759);
        cvc x0 = x0(context);
        this.b = x0;
        x0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        evc evcVar = new evc(this, context, f6cVar);
        this.u1 = evcVar;
        evcVar.y = true;
        evcVar.updateColors();
        evcVar.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        frameLayout.addView(evcVar, zdf.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        js4 js4Var = new js4(context, null);
        this.t1 = js4Var;
        js4Var.setViewType(6);
        js4Var.x = false;
        js4Var.setUseHeaderOffset(true);
        rkb rkbVar = new rkb(context, js4Var, 1, null);
        this.s1 = rkbVar;
        rkbVar.addView(js4Var, 0, zdf.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = on6.M0(2131747777, null);
        h7b h7bVar = rkbVar.d;
        h7bVar.setText(M0);
        String M02 = on6.M0(2131745411, null);
        mi6 mi6Var = rkbVar.e;
        mi6Var.setText(M02);
        rkbVar.setVisibility(8);
        rkbVar.setAnimateLayoutChange(true);
        rkbVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        h7bVar.setTag(Integer.valueOf(i6));
        f6c f6cVar2 = rkbVar.n;
        m7c.X(h7bVar, i6, f6cVar2);
        mi6Var.setTag(Integer.valueOf(i7));
        m7c.X(mi6Var, i7, f6cVar2);
        rkbVar.K = i8;
        this.b.addView(rkbVar, zdf.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        mca mcaVar = new mca(this, context, f6cVar, (byte) 7);
        this.m1 = mcaVar;
        mcaVar.setOverScrollMode(2);
        mcaVar.setTag(13);
        mcaVar.setPadding(0, 0, 0, cm.M(48.0f));
        mcaVar.setClipToPadding(false);
        mcaVar.setHideIfEmpty(false);
        m7c.l(mcaVar, 20, this.C1, f6cVar);
        getContext();
        il4 il4Var = new il4(cm.M(8.0f), 0, mcaVar);
        this.K1 = il4Var;
        il4Var.P = false;
        mcaVar.setLayoutManager(il4Var);
        mcaVar.setHorizontalScrollBarEnabled(false);
        mcaVar.setVerticalScrollBarEnabled(false);
        this.b.addView(mcaVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mcaVar.setOnScrollListener(new kgb(this, (byte) 11));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
        layoutParams.topMargin = cm.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, zdf.e(-1, 58, 51));
        C0(0.0f);
        mcaVar.setEmptyView(rkbVar);
        mcaVar.a2 = true;
        mcaVar.b2 = false;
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
        this.r1.addListener(new tsa((byte) 12, this, z));
        this.r1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.x1 = f;
        this.y1 = cm.T0(f, 1.0f, j6c.u0(this.D1, this.K0), j6c.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        mca mcaVar = this.m1;
        mcaVar.setGlowColor(i2);
        int T0 = cm.T0(f, 1.0f, j6c.v0(null, this.H1, false), j6c.v0(null, this.G1, false));
        int T02 = cm.T0(f, 1.0f, j6c.v0(null, this.J1, false), j6c.v0(null, this.I1, false));
        int childCount = mcaVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = mcaVar.getChildAt(i3);
            if (childAt instanceof zm5) {
                ((zm5) childAt).a(T0, T0);
            } else if (childAt instanceof fn5) {
                fn5 fn5Var = (fn5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                fn5Var.f(i, T02);
            }
        }
        this.b.invalidate();
        mcaVar.invalidate();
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
        this.m1.getViewTreeObserver().addOnPreDrawListener(new mya(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        mca mcaVar = this.m1;
        if (mcaVar.getChildCount() > 0) {
            co9 N = mcaVar.N(0);
            if (N != null) {
                i = N.a.getTop() - cm.M(8.0f);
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
        cm.w1(this.u1.O);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.k1 == null) {
            TextView textView = new TextView(getContext());
            this.k1 = textView;
            m7c.X(textView, j6c.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(cm.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = zdf.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.l1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).topMargin = cm.M(30.0f);
            frameLayout.getLayoutParams().height = cm.M(94.0f);
        }
        this.k1.setText(charSequence);
    }

    public cvc x0(Context context) {
        return new cvc(this, context);
    }

    public abstract void y0(MotionEvent motionEvent, n7 n7Var);

    @Override
    public final boolean z() {
        return false;
    }

    public void F0() {
    }
}
