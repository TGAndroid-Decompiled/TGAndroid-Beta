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
public abstract class k7f extends dz0 {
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
    public final mi4 K1;
    public final boolean L1;
    public TextView k1;
    public final FrameLayout l1;
    public final sc8 m1;
    public jf9 n1;
    public jf9 o1;
    public final Drawable p1;
    public final View q1;
    public AnimatorSet r1;
    public final zab s1;
    public final kp4 t1;
    public final j7f u1;
    public final RectF v1;
    public int w1;
    public float x1;
    public int y1;
    public boolean z1;

    static {
        new bo("colorProgress", (byte) 20);
    }

    public k7f(int i, wie wieVar, Context context) {
        super(1, wieVar, context, false);
        this.v1 = new RectF();
        this.z1 = true;
        this.A1 = true;
        this.B1 = aje.rj;
        this.C1 = aje.c6;
        int i2 = aje.X5;
        this.D1 = i2;
        this.E1 = i2;
        this.F1 = aje.A6;
        int i3 = aje.s6;
        this.G1 = i3;
        this.H1 = i3;
        int i4 = aje.K5;
        this.I1 = i4;
        this.J1 = i4;
        this.L1 = true;
        this.K0 = wieVar;
        G0();
        this.r0 = (byte) 75;
        this.a = i;
        this.p1 = h50.e(context, 2131232760);
        i7f z0 = z0(context);
        this.b = z0;
        z0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        j7f j7fVar = new j7f(this, context, wieVar);
        this.u1 = j7fVar;
        j7fVar.y = true;
        j7fVar.updateColors();
        j7fVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        frameLayout.addView(j7fVar, nqh.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        kp4 kp4Var = new kp4(context, null);
        this.t1 = kp4Var;
        kp4Var.setViewType(6);
        kp4Var.x = false;
        kp4Var.setUseHeaderOffset(true);
        zab zabVar = new zab(context, kp4Var, 1, null);
        this.s1 = zabVar;
        zabVar.addView(kp4Var, 0, nqh.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = ki6.M0(2131747736, null);
        vxa vxaVar = zabVar.d;
        vxaVar.setText(M0);
        String M02 = ki6.M0(2131745369, null);
        kd6 kd6Var = zabVar.e;
        kd6Var.setText(M02);
        zabVar.setVisibility(8);
        zabVar.setAnimateLayoutChange(true);
        zabVar.e(true, false);
        int i6 = this.F1;
        int i7 = this.G1;
        int i8 = this.D1;
        vxaVar.setTag(Integer.valueOf(i6));
        wie wieVar2 = zabVar.n;
        cke.X(vxaVar, i6, wieVar2);
        kd6Var.setTag(Integer.valueOf(i7));
        cke.X(kd6Var, i7, wieVar2);
        zabVar.K = i8;
        this.b.addView(zabVar, nqh.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        sc8 sc8Var = new sc8(this, context, wieVar, (byte) 10);
        this.m1 = sc8Var;
        sc8Var.setOverScrollMode(2);
        sc8Var.setTag(13);
        sc8Var.setPadding(0, 0, 0, nm.M(48.0f));
        sc8Var.setClipToPadding(false);
        sc8Var.setHideIfEmpty(false);
        cke.l(sc8Var, 20, this.C1, wieVar);
        getContext();
        mi4 mi4Var = new mi4(nm.M(8.0f), 0, sc8Var);
        this.K1 = mi4Var;
        mi4Var.P = false;
        sc8Var.setLayoutManager(mi4Var);
        sc8Var.setHorizontalScrollBarEnabled(false);
        sc8Var.setVerticalScrollBarEnabled(false);
        this.b.addView(sc8Var, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        sc8Var.setOnScrollListener(new hsa(this, (byte) 19));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(58.0f);
        View view = new View(context);
        this.q1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, nqh.e(-1, 58, 51));
        D0(0.0f);
        sc8Var.setEmptyView(zabVar);
        sc8Var.a2 = true;
        sc8Var.b2 = false;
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
        this.r1.addListener(new bpa(this, z, (byte) 11));
        this.r1.start();
    }

    public abstract void C0(String str);

    public final void D0(float f) {
        int i;
        this.x1 = f;
        this.y1 = nm.U0(f, 1.0f, aje.u0(this.D1, this.K0), aje.u0(this.E1, this.K0));
        this.p1.setColorFilter(new PorterDuffColorFilter(this.y1, PorterDuff.Mode.MULTIPLY));
        E(this.y1);
        int i2 = this.y1;
        this.I0 = i2;
        sc8 sc8Var = this.m1;
        sc8Var.setGlowColor(i2);
        int U0 = nm.U0(f, 1.0f, aje.v0(null, this.H1, false), aje.v0(null, this.G1, false));
        int U02 = nm.U0(f, 1.0f, aje.v0(null, this.J1, false), aje.v0(null, this.I1, false));
        int childCount = sc8Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = sc8Var.getChildAt(i3);
            if (childAt instanceof mi5) {
                ((mi5) childAt).a(U0, U0);
            } else if (childAt instanceof si5) {
                si5 si5Var = (si5) childAt;
                if (this.q1.getTag() != null) {
                    i = this.I1;
                } else {
                    i = this.J1;
                }
                si5Var.f(i, U02);
            }
        }
        this.b.invalidate();
        sc8Var.invalidate();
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
        this.m1.getViewTreeObserver().addOnPreDrawListener(new epa(this, i, (byte) 1));
    }

    public void H0() {
        int i;
        int i2;
        sc8 sc8Var = this.m1;
        if (sc8Var.getChildCount() > 0) {
            kg9 N = sc8Var.N(0);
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
            cke.X(textView, aje.d5, this.K0);
            this.k1.setTextSize(1, 20.0f);
            this.k1.setTypeface(nm.o());
            this.k1.setLines(1);
            this.k1.setMaxLines(1);
            this.k1.setSingleLine(true);
            TextView textView2 = this.k1;
            if (ki6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.k1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.k1;
            FrameLayout.LayoutParams d = nqh.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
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

    public i7f z0(Context context) {
        return new i7f(this, context);
    }

    public void G0() {
    }
}
