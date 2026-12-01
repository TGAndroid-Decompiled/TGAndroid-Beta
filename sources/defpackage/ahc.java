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
public abstract class ahc extends yx0 {
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public final rf4 H1;
    public final boolean I1;
    public TextView h1;
    public final FrameLayout i1;
    public final b1a j1;
    public sb9 k1;
    public sb9 l1;
    public final Drawable m1;
    public final View n1;
    public AnimatorSet o1;
    public final z7b p1;
    public final sm4 q1;
    public final zgc r1;
    public final RectF s1;
    public int t1;
    public float u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;

    static {
        new pm("colorProgress", (byte) 20);
    }

    public ahc(int i, ysb ysbVar, Context context) {
        super(1, ysbVar, context, false);
        this.s1 = new RectF();
        this.w1 = true;
        this.x1 = true;
        this.y1 = ctb.zj;
        this.z1 = ctb.i6;
        int i2 = ctb.d6;
        this.A1 = i2;
        this.B1 = i2;
        this.C1 = ctb.G6;
        int i3 = ctb.y6;
        this.D1 = i3;
        this.E1 = i3;
        int i4 = ctb.Q5;
        this.F1 = i4;
        this.G1 = i4;
        this.I1 = true;
        this.H0 = ysbVar;
        F0();
        this.o0 = (byte) 75;
        this.a = i;
        this.m1 = m00.e(context, 2131232747);
        ygc y0 = y0(context);
        this.b = y0;
        y0.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i1 = frameLayout;
        zgc zgcVar = new zgc(this, context, ysbVar);
        this.r1 = zgcVar;
        zgcVar.y = true;
        zgcVar.updateColors();
        zgcVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        frameLayout.addView(zgcVar, uxe.d(-1, 48.0f, 51, 7.0f, 7.0f, 7.0f, 7.0f));
        sm4 sm4Var = new sm4(context, null);
        this.q1 = sm4Var;
        sm4Var.setViewType(6);
        sm4Var.x = false;
        sm4Var.setUseHeaderOffset(true);
        z7b z7bVar = new z7b(context, sm4Var, 1, null);
        this.p1 = z7bVar;
        z7bVar.addView(sm4Var, 0, uxe.d(-1, -1.0f, 0, 0.0f, 2.0f, 0.0f, 0.0f));
        String M0 = ve6.M0(2131747890, null);
        rua ruaVar = z7bVar.d;
        ruaVar.setText(M0);
        String M02 = ve6.M0(2131745527, null);
        t96 t96Var = z7bVar.e;
        t96Var.setText(M02);
        z7bVar.setVisibility(8);
        z7bVar.setAnimateLayoutChange(true);
        z7bVar.e(true, false);
        int i6 = this.C1;
        int i7 = this.D1;
        int i8 = this.A1;
        ruaVar.setTag(Integer.valueOf(i6));
        ysb ysbVar2 = z7bVar.n;
        aub.X(ruaVar, i6, ysbVar2);
        t96Var.setTag(Integer.valueOf(i7));
        aub.X(t96Var, i7, ysbVar2);
        z7bVar.H = i8;
        this.b.addView(z7bVar, uxe.d(-1, -1.0f, 51, 0.0f, 62.0f, 0.0f, 0.0f));
        b1a b1aVar = new b1a(this, context, ysbVar, (byte) 6);
        this.j1 = b1aVar;
        b1aVar.setOverScrollMode(2);
        b1aVar.setTag(13);
        b1aVar.setPadding(0, 0, 0, gl.M(48.0f));
        b1aVar.setClipToPadding(false);
        b1aVar.setHideIfEmpty(false);
        aub.l(b1aVar, 20, this.z1, ysbVar);
        getContext();
        rf4 rf4Var = new rf4(gl.M(8.0f), 0, b1aVar);
        this.H1 = rf4Var;
        rf4Var.P = false;
        b1aVar.setLayoutManager(rf4Var);
        b1aVar.setHorizontalScrollBarEnabled(false);
        b1aVar.setVerticalScrollBarEnabled(false);
        this.b.addView(b1aVar, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        b1aVar.setOnScrollListener(new w5b(this, (byte) 8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M(58.0f);
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        this.b.addView(frameLayout, uxe.e(-1, 58, 51));
        C0(0.0f);
        b1aVar.setEmptyView(z7bVar);
        b1aVar.X1 = true;
        b1aVar.Y1 = false;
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
        this.o1.addListener(new c6a((byte) 14, this, z));
        this.o1.start();
    }

    public abstract void B0(String str);

    public final void C0(float f) {
        int i;
        this.u1 = f;
        this.v1 = gl.S0(f, 1.0f, ctb.v0(this.A1, this.H0), ctb.v0(this.B1, this.H0));
        this.m1.setColorFilter(new PorterDuffColorFilter(this.v1, PorterDuff.Mode.MULTIPLY));
        H(this.v1);
        int i2 = this.v1;
        this.F0 = i2;
        b1a b1aVar = this.j1;
        b1aVar.setGlowColor(i2);
        int S0 = gl.S0(f, 1.0f, ctb.w0(null, this.E1, false), ctb.w0(null, this.D1, false));
        int S02 = gl.S0(f, 1.0f, ctb.w0(null, this.G1, false), ctb.w0(null, this.F1, false));
        int childCount = b1aVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = b1aVar.getChildAt(i3);
            if (childAt instanceof ue5) {
                ((ue5) childAt).a(S0, S0);
            } else if (childAt instanceof af5) {
                af5 af5Var = (af5) childAt;
                if (this.n1.getTag() != null) {
                    i = this.F1;
                } else {
                    i = this.G1;
                }
                af5Var.f(i, S02);
            }
        }
        this.b.invalidate();
        b1aVar.invalidate();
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
        this.j1.getViewTreeObserver().addOnPreDrawListener(new hma(this, i, (byte) 1));
    }

    public void G0() {
        int i;
        int i2;
        b1a b1aVar = this.j1;
        if (b1aVar.getChildCount() > 0) {
            yc9 L = b1aVar.L(0);
            if (L != null) {
                i = L.a.getTop() - gl.M(8.0f);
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
        gl.u1(this.r1.L);
        super.dismiss();
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        int i;
        if (this.h1 == null) {
            TextView textView = new TextView(getContext());
            this.h1 = textView;
            aub.X(textView, ctb.j5, this.H0);
            this.h1.setTextSize(1, 20.0f);
            this.h1.setTypeface(gl.o());
            this.h1.setLines(1);
            this.h1.setMaxLines(1);
            this.h1.setSingleLine(true);
            TextView textView2 = this.h1;
            if (ve6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView2.setGravity(i | 16);
            this.h1.setEllipsize(TextUtils.TruncateAt.END);
            TextView textView3 = this.h1;
            FrameLayout.LayoutParams d = uxe.d(-1, 36.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f);
            FrameLayout frameLayout = this.i1;
            frameLayout.addView(textView3, d);
            ((FrameLayout.LayoutParams) this.r1.getLayoutParams()).topMargin = gl.M(30.0f);
            frameLayout.getLayoutParams().height = gl.M(94.0f);
        }
        this.h1.setText(charSequence);
    }

    public ygc y0(Context context) {
        return new ygc(this, context);
    }

    public abstract void z0(MotionEvent motionEvent, l7 l7Var);

    public void F0() {
    }
}
