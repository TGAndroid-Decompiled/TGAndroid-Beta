package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
public class n4b extends FrameLayout implements ag4, a38, hrd, qf7, v66 {
    public boolean A0;
    public boolean B0;
    public wn0 C0;
    public boolean D0;
    public go0 E0;
    public cb5 F0;
    public int G0;
    public ImageView H;
    public final RectF H0;
    public View I;
    public final RectF I0;
    public boolean J;
    public float J0;
    public final RectF K;
    private final Path K0;
    public LinearLayout L;
    public final RectF L0;
    public final ArrayList M;
    public int M0;
    public u4b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public eo0 S;
    public int S0;
    public eo0 T;
    public eo0 U;
    public eo0 V;
    public eo0 W;
    public final krd a;
    public boolean a0;
    public final j4b b;
    public final go b0;
    public final m4b c;
    public float c0;
    public t4b d;
    public go0 d0;
    public t4b e;
    public jo0 e0;
    public ip f;
    public wn0 f0;
    public go0 g0;
    public ip h;
    public ihe h0;
    public w4b i0;
    public t7 j0;
    public final bp0 k0;
    public final bp0 l0;
    public final bp0 m0;
    public q4b n;
    public d6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public ImageView w;
    public int w0;
    public TextView x;
    public int x0;
    public LinearLayout y;
    public boolean y0;
    public boolean z0;

    public n4b(Context context, krd krdVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        d93 d93Var = d93.h;
        this.b0 = new go(this, 0L, 380L, d93Var);
        this.c0 = -1.0f;
        this.k0 = new bp0(0, this, d93Var, 380L, false);
        this.l0 = new bp0(1, this, d93Var, 380L, false);
        this.m0 = new bp0(2, this, d93Var, 250L, false);
        this.o0 = true;
        this.D0 = true;
        this.G0 = -1;
        this.H0 = new RectF();
        this.I0 = new RectF();
        this.J0 = 1.0f;
        this.K0 = new Path();
        this.L0 = new RectF();
        this.M0 = -1;
        this.N0 = new int[2];
        this.P0 = 1.0f;
        this.a = krdVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        m4b m4bVar = new m4b(this, context);
        this.c = m4bVar;
        addView(m4bVar, tzg.e(-1, -2, 51));
        j4b j4bVar = new j4b(this, context);
        this.b = j4bVar;
        j4bVar.setVisibility(8);
        j4bVar.setContentDescription(qo6.M0(2131754874, null));
        j4bVar.setOnClickListener(new i4b(this, (byte) 0));
        addView(j4bVar, tzg.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void a0(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void f0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.G0;
        if (i >= 0) {
            return i;
        }
        return a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (this.o0) {
            int i = this.M0;
            if (i >= 0) {
                return i;
            }
            return an.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        u4b u4bVar = this.N;
        if (u4bVar != null) {
            return u4bVar.getSearchListener();
        }
        return null;
    }

    private float getSearchPillLeft() {
        float f;
        if (((Drawable) this.b.b) != null) {
            f = 58.0f;
        } else {
            f = 6.0f;
        }
        return an.M(f);
    }

    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float p(n4b n4bVar) {
        return n4bVar.getTitlePillLeft();
    }

    public static float q(n4b n4bVar) {
        return n4bVar.getTitlePillRight();
    }

    private void setSearchCloseCircle(boolean z) {
        int i;
        float f;
        if (this.J == z) {
            return;
        }
        this.J = z;
        ImageView imageView = this.w;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.y.getLayoutParams();
        if (z) {
            f = 18.0f;
        } else {
            f = 42.0f;
        }
        marginLayoutParams.rightMargin = an.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.J && actionModeFactor > 0.0f) {
            int M2 = an.M(6.0f);
            float M3 = an.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.I;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                wt9 wt9Var = (wt9) ((k4b) view);
                float M4 = an.M(6.0f);
                rectF.set(M4, M4, wt9Var.getWidth() - M, wt9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(an.V1(rectF.left, f, actionModeFactor), an.V1(rectF.top, rowHeight - M3, actionModeFactor), an.V1(rectF.right, width, actionModeFactor), an.V1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final t4b B() {
        if (this.e == null) {
            t4b t4bVar = new t4b(getContext(), this, true);
            this.e = t4bVar;
            View view = this.b;
            addView(t4bVar, indexOfChild(view), tzg.e(-2, -2, 53));
            ip ipVar = new ip(getContext(), true, true, true);
            this.f = ipVar;
            ipVar.setTextSize(an.M(18.0f));
            this.f.setTypeface(an.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, d93.h);
            addView(this.f, indexOfChild(view), tzg.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        go0 go0Var = this.g0;
        if (go0Var == null) {
            go0Var = this.d0;
        }
        if (go0Var == null) {
            return;
        }
        wn0 wn0Var = this.f0;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        eo0 eo0Var = null;
        eo0 c = go0Var.c(this, null, false);
        c.q(wn0Var);
        g19.s(c, an.M(23.0f), 6.0f);
        this.S = c;
        eo0 c2 = go0Var.c(this, null, false);
        c2.q(wn0Var);
        g19.s(c2, an.M(23.0f), 6.0f);
        this.T = c2;
        eo0 c3 = go0Var.c(this, null, false);
        c3.q(wn0Var);
        g19.s(c3, an.M(23.0f), 6.0f);
        this.U = c3;
        eo0 c4 = go0Var.c(this, null, false);
        c4.q(wn0Var);
        g19.s(c4, an.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            eo0Var = go0Var.c(this, null, false);
            eo0Var.q(wn0Var);
            g19.s(eo0Var, an.M(23.0f), 6.0f);
        }
        this.W = eo0Var;
        this.c0 = an.M(23.0f);
        invalidate();
    }

    public final q4b D(int i, String str, p4b p4bVar, o4b o4bVar) {
        n4b n4bVar;
        if (this.n == null) {
            Context context = getContext();
            if (p4bVar == null) {
                p4bVar = (p4b) dpf.h.a();
            }
            p4b p4bVar2 = p4bVar;
            if (o4bVar == null) {
                o4bVar = (o4b) dpf.i.a();
            }
            n4bVar = this;
            q4b q4bVar = new q4b(context, n4bVar, i, str, p4bVar2, o4bVar);
            n4bVar.n = q4bVar;
            n4bVar.addView(q4bVar, n4bVar.indexOfChild(n4bVar.b), tzg.e(-2, 46, 53));
            n4bVar.t();
        } else {
            n4bVar = this;
        }
        return n4bVar.n;
    }

    public final t4b E() {
        if (this.d == null) {
            t4b t4bVar = new t4b(getContext(), this, false);
            this.d = t4bVar;
            addView(t4bVar, indexOfChild(this.b), tzg.e(-2, -2, 53));
            t();
        }
        return this.d;
    }

    public final void F() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), tzg.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, tzg.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, tzg.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, an.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, tzg.o(-2, -1));
        n7 n7Var = new n7((byte) 7, context, this);
        this.s = n7Var;
        n7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        n7 n7Var2 = this.s;
        n7Var2.setInputType(n7Var2.getInputType() | 524288);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(an.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new is6(this, (byte) 18));
        this.y.addView(this.s, tzg.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231278);
        this.w.setContentDescription(qo6.M0(2131752022, null));
        this.w.setOnClickListener(new i4b(this, (byte) 1));
        this.r.addView(this.w, tzg.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(2131231278);
        this.H.setContentDescription(qo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new i4b(this, (byte) 2));
        addView(this.H, tzg.e(46, 46, 53));
        j0();
        u();
        P(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            if (q4bVar.getVisibility() != 8 || !z) {
                q4b q4bVar2 = this.n;
                if (z) {
                    actionModeFactor = q4bVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * q4bVar2.getVisibleFactor();
                }
                return (an.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float I(i5b i5bVar) {
        m4b m4bVar;
        float width;
        float x = this.c.getX();
        if (i5bVar != null) {
            width = i5bVar.getTextStartX();
        } else {
            width = m4bVar.getWidth() / 2.0f;
        }
        return (x + width) - an.M(18.0f);
    }

    public final float J(i5b i5bVar) {
        m4b m4bVar;
        float width;
        int i;
        float x = this.c.getX();
        if (i5bVar != null) {
            width = i5bVar.getTextStartX();
        } else {
            width = m4bVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (i5bVar != null) {
            i = i5bVar.getSideDrawablesSize() + i5bVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + an.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((eq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        t4b t4bVar = this.e;
        if (t4bVar != null && this.R) {
            this.R = false;
            t4bVar.f();
            this.l0.a(false, N());
            t();
            this.b.b(false, N());
            e38.e().k(e38.A4, new Object[0]);
        }
    }

    public final boolean M() {
        if (this.e != null && this.R) {
            return true;
        }
        return false;
    }

    public final boolean N() {
        if (this.q0 && this.r0) {
            return true;
        }
        return false;
    }

    public final boolean O(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.H) {
            return false;
        }
        return true;
    }

    public void P(int i, float f, float f2, bg4 bg4Var) {
        int i2;
        if (i == 2) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setAlpha(f);
                float f3 = (f * 0.5f) + 0.5f;
                this.w.setScaleX(f3);
                this.w.setScaleY(f3);
                ImageView imageView2 = this.w;
                if (this.J) {
                    i2 = 8;
                } else if (f > 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                imageView2.setVisibility(i2);
                return;
            }
            return;
        }
        t();
    }

    public final boolean Q() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void R(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        an.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
        if (this.i0 != null) {
            x(true);
            return true;
        } else if (!this.R && this.Q) {
            y(true);
            return true;
        } else {
            return false;
        }
    }

    public final void T() {
        ArrayList arrayList;
        boolean z;
        s7 s7Var;
        LinearLayout linearLayout = this.L;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.M;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            eq4 eq4Var = (eq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.L.getChildCount()) {
                    s7Var = (s7) this.L.getChildAt(i2);
                    if (s7Var.getFilter() == eq4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                eq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(eq4Var);
                s7Var2.setOnClickListener(new n69(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, tzg.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.L.getChildCount(); i3++) {
            s7 s7Var3 = (s7) this.L.getChildAt(i3);
            if (i3 == this.L.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            s7Var3.setExpanded(z);
        }
        u();
    }

    public final void U(u4b u4bVar, t7 t7Var) {
        w4b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.f(u4bVar) && menuOverlay.L) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.f();
            }
            t7Var.A0 = menuOverlay;
            t7Var.B0 = u4bVar;
            t7Var.a0 = false;
            menuOverlay.h(this, u4bVar, t7Var.getPopupLayout());
        }
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        d93 d93Var;
        long j;
        t4b t4bVar;
        boolean z5 = false;
        if (this.N == null || this.Q || this.R || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.I != null && ((t4bVar = this.d) == null || t4bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.Q = true;
        w();
        t4b t4bVar2 = this.d;
        if (t4bVar2 != null) {
            t4bVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            an.J3(this.s);
        }
        t4b t4bVar3 = this.d;
        if (t4bVar3 != null && t4bVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            d93Var = d93.h;
        } else {
            d93Var = d93.f;
        }
        bp0 bp0Var = this.k0;
        bp0Var.c = d93Var;
        bg4 bg4Var = bp0Var.h;
        if (bg4Var != null) {
            bg4Var.c = d93Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        bp0Var.d = j;
        if (bg4Var != null) {
            bg4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        bp0Var.a(true, z5);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eq4 eq4Var = (eq4) arrayList.get(size);
            if (eq4Var.h) {
                X(eq4Var);
                return;
            }
        }
    }

    public final void X(eq4 eq4Var) {
        if (eq4Var.h && this.M.remove(eq4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(eq4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        krd krdVar = this.a;
        if (!z) {
            this.s0 = ord.u0(ord.A6, krdVar);
        }
        if (!this.z0) {
            this.t0 = ord.u0(ord.s6, krdVar);
        }
        if (!this.A0) {
            this.u0 = ord.u0(ord.A6, krdVar);
        }
        this.v0 = ord.u0(ord.A6, krdVar);
        if (!this.B0) {
            this.w0 = ord.u0(ord.c6, krdVar);
        }
        this.x0 = ord.u0(ord.c6, krdVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = qo6.E(i, ' ');
        B();
        ip ipVar = this.f;
        if (z && N() && this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        ipVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(w4b w4bVar, t7 t7Var) {
        this.i0 = w4bVar;
        this.j0 = t7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        s();
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = an.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = an.M(23.0f);
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.w4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        w4b w4bVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        q4b q4bVar;
        this.q0 = this.r0;
        int M = an.M(6.0f);
        float f6 = 2.0f;
        if (this.S != null) {
            j4b j4bVar = this.b;
            if (j4bVar.getVisibility() == 0 && j4bVar.getAlpha() > 0.0f) {
                float width = (j4bVar.getWidth() / 2.0f) + j4bVar.getX();
                float height = (j4bVar.getHeight() / 2.0f) + j4bVar.getY();
                float scaleX = j4bVar.getScaleX() * (j4bVar.getWidth() / 2.0f);
                float scaleY = j4bVar.getScaleY() * (j4bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (j4bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (q4bVar = this.n) != null && q4bVar.c == p4b.a && q4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        m4b m4bVar = this.c;
        Runnable runnable = m4bVar.h;
        int[] iArr = m4bVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b0.e(z);
        if (this.W != null) {
            if (m4bVar.getVisibility() == 0) {
                f3 = m4bVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                i5b i5bVar = m4bVar.a[i];
                if (i5bVar != null && i5bVar.getVisibility() == 0) {
                    if (i == 0) {
                        if (e > 0.0f) {
                            f4 = f6;
                        }
                    } else {
                        f4 = f6;
                        if (iArr[1] != 1) {
                            i++;
                            f6 = f4;
                        }
                    }
                    float alpha = i5bVar.getAlpha();
                    if (i == 0) {
                        f5 = e;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (I(i5bVar) * f10) + f8;
                        f9 = (J(i5bVar) * f10) + f9;
                    }
                    i++;
                    f6 = f4;
                }
                f4 = f6;
                i++;
                f6 = f4;
            }
            f2 = f6;
            float min = Math.min(1.0f, f7) * f3;
            if (f7 > 0.0f && min > 0.0f) {
                RectF rectF = this.I0;
                c(null, rectF);
                float f11 = f8 / f7;
                rectF.left = f11;
                float f12 = f9 / f7;
                rectF.right = f12;
                this.W.setBounds(((int) f11) - M, ((int) rectF.top) - M, ((int) f12) + M, ((int) rectF.bottom) + M);
                eo0 eo0Var = this.W;
                w4b w4bVar2 = this.i0;
                if (w4bVar2 != null && this.j0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && w4bVar2 != null && w4bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                eo0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float z4 = z(rectF2);
            t7 t7Var = this.j0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z3 = true;
            }
            if (z4 > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                eo0 eo0Var2 = this.T;
                int i3 = (int) (z4 * f * this.J0);
                if (z3 && (w4bVar = this.i0) != null && w4bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                eo0Var2.setAlpha(i3);
                this.T.draw(canvas);
            }
        }
        if (this.V != null) {
            RectF rectF3 = this.K;
            if (A(rectF3)) {
                this.V.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.V.setAlpha(255);
                this.V.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view != this.d || (t7Var = this.j0) == null || t7Var.getParent() != this.d) {
            if (view == this.c && this.i0 != null && this.j0 == null) {
                return false;
            }
            if (view == this.r && getSearchFactor() < 1.0f) {
                RectF rectF = this.H0;
                z(rectF);
                canvas.save();
                canvas.clipRect(rectF);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void e(t66 t66Var) {
        q4b q4bVar;
        if (this.S != null) {
            j4b j4bVar = this.b;
            if (j4bVar.getVisibility() == 0 && j4bVar.getAlpha() > 0.0f) {
                r(j4bVar, t66Var);
            }
        }
        if (this.U != null && (q4bVar = this.n) != null && q4bVar.c == p4b.a && q4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, t66Var);
        }
        eo0 eo0Var = this.T;
        RectF rectF = this.L0;
        if (eo0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t66Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            t66Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof eo0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((eo0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                t66Var.a(this.K0);
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void g0(int i, Runnable runnable) {
        m4b m4bVar = this.c;
        m4bVar.h = runnable;
        invalidate();
        if (m4bVar.n == i && m4bVar.r[0] == i) {
            return;
        }
        m4bVar.n = i;
        m4bVar.a(0);
        m4bVar.requestLayout();
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public t4b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public ip getActionModeTitle() {
        B();
        return this.f;
    }

    public View getBackButton() {
        return this.b;
    }

    public Drawable getBackButtonDrawable() {
        return (Drawable) this.b.b;
    }

    @Override
    public int getButtonsGlassBackgroundColor() {
        wn0 wn0Var = this.f0;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        if (wn0Var != null) {
            return wn0Var.l();
        }
        return 0;
    }

    @Override
    public wn0 getButtonsGlassColorProvider() {
        wn0 wn0Var = this.f0;
        if (wn0Var != null) {
            return wn0Var;
        }
        return this.e0;
    }

    public q4b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public t4b getMenu() {
        return this.d;
    }

    @Override
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public wn0 getMenuGlassColorProvider() {
        wn0 wn0Var = this.C0;
        if (wn0Var != null) {
            return wn0Var;
        }
        return this.e0;
    }

    @Override
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public View getMenuLiftedView() {
        return null;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public w4b getMenuOverlay() {
        ihe iheVar = this.h0;
        if (iheVar != null) {
            return (w4b) iheVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override
    public krd getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public int getMenuShiftX() {
        return 0;
    }

    @Override
    public int getMenuShiftY() {
        return 0;
    }

    @Override
    public View getMenuView() {
        i5b i5bVar;
        if (this.i0 != null && this.j0 == null && (i5bVar = this.c.a[0]) != null) {
            return i5bVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override
    public w4b getOpenMenuOverlay() {
        return this.i0;
    }

    public float getSearchFactor() {
        return this.k0.e;
    }

    public EditTextBoldCursor getSearchField() {
        F();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public i5b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        i5b i5bVar = this.c.a[0];
        if (i5bVar != null) {
            charSequence = i5bVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        m4b m4bVar = this.c;
        m4bVar.c(0);
        return m4bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public i5b getTitleTextView() {
        return this.c.a[0];
    }

    public i5b getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.P0;
    }

    @Override
    public final boolean h() {
        return this.D0;
    }

    public final void h0() {
        if (this.e != null && !this.R) {
            this.R = true;
            t4b t4bVar = this.d;
            if (t4bVar != null) {
                t4bVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.Q) {
                an.x1(n7Var);
            }
            this.l0.a(true, N());
            t();
            this.b.b(true, N());
            e38.e().k(e38.A4, new Object[0]);
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        eo0 eo0Var2 = this.W;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        invalidate();
        w4b w4bVar = this.i0;
        if (w4bVar != null) {
            w4bVar.invalidate();
        }
    }

    @Override
    public final float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        n7 n7Var = this.s;
        int i = ord.A6;
        krd krdVar = this.a;
        n7Var.setTextColor(ord.u0(i, krdVar));
        this.x.setTextColor(ord.u0(i, krdVar));
        this.s.setHintTextColor(ord.u0(ord.B6, krdVar));
        this.s.setCursorColor(ord.u0(i, krdVar));
        this.s.setHighlightColor(ord.u0(ord.fg, krdVar));
        this.s.setHandlesColor(ord.u0(ord.gg, krdVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(ord.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(ord.d0(this.w0, 1, -1));
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        if (t7Var == null && this.W == null) {
            return false;
        }
        return true;
    }

    @Override
    public final eo0 m(w4b w4bVar) {
        go0 go0Var = this.E0;
        if (go0Var == null) {
            go0Var = this.d0;
        }
        if (go0Var == null) {
            return null;
        }
        eo0 c = go0Var.c(w4bVar, null, false);
        c.q(this.e0);
        g19.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        e38.e().b(this, e38.w4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        e38.e().n(this, e38.w4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int h;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Q0 > 0.0f) {
            s();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    h = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        h = g19.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (g19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (g19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, h22, measuredWidth + i5, measuredHeight + h22);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int M;
        int M2;
        int i3;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i11 = rowTop + rowHeight + this.p0;
        j4b j4bVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) j4bVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - an.M(46.0f)) / 2) + rowTop;
        f0(j4bVar, an.M(6.0f), M3, 0);
        t4b t4bVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (t4bVar != null && t4bVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float G = G(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i15);
            if (!O(childAt)) {
                i9 = i13;
                if (childAt.getVisibility() == i14) {
                    i6 = childCount;
                    i7 = i15;
                    iArr = iArr3;
                    i8 = i12;
                } else {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    i8 = i12;
                    int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                    if (layoutParams.width != -1 && (absoluteGravity == 3 || absoluteGravity == 5)) {
                        i6 = childCount;
                        iArr = iArr3;
                        i7 = i15;
                        measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0, View.MeasureSpec.makeMeasureSpec(i11, 1073741824), 0);
                        if (absoluteGravity == 3) {
                            i10 = i8;
                        } else {
                            i10 = i9;
                        }
                        iArr[i10] = qz6.d(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
                    } else {
                        i6 = childCount;
                        i7 = i15;
                        iArr = iArr3;
                    }
                }
            } else {
                i6 = childCount;
                i7 = i15;
                iArr = iArr3;
                i8 = i12;
                i9 = i13;
            }
            i15 = i7 + 1;
            i13 = i9;
            childCount = i6;
            i12 = i8;
            iArr2 = iArr;
            i14 = 8;
        }
        int[] iArr4 = iArr2;
        int i16 = i12;
        int i17 = i13;
        if (z) {
            M = an.M(64.0f);
        } else {
            M = an.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && G <= 0.0f) {
            M2 = an.M(18.0f);
        } else {
            M2 = ((int) (f + G)) + an.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        m4b m4bVar = this.c;
        if (m4bVar.e != max || m4bVar.f != max2) {
            m4bVar.e = max;
            m4bVar.f = max2;
            m4bVar.requestLayout();
        }
        f0(m4bVar, i16, rowTop, i16);
        m4bVar.getLayoutParams().height = rowHeight;
        t4b t4bVar2 = this.d;
        if (t4bVar2 != null) {
            f0(t4bVar2, i16, rowTop, an.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        t4b t4bVar3 = this.e;
        if (t4bVar3 != null) {
            f0(t4bVar3, i16, rowTop, an.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            t4b t4bVar4 = this.e;
            if (t4bVar4 != null) {
                f3 = t4bVar4.getTargetPillWidth();
            }
            int M4 = an.M(18.0f) + ((int) f3);
            ip ipVar = this.h;
            if (ipVar != null && ipVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            ip ipVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                f0(ipVar2, an.M(66.0f), i18 - an.M(22.0f), M4);
                this.f.getLayoutParams().height = an.M(22.0f);
                f0(this.h, an.M(66.0f), an.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = an.M(18.0f);
            } else {
                f0(ipVar2, an.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = an.M(6.0f);
            if (this.J) {
                i4 = an.M(52.0f);
            } else {
                i4 = 0;
            }
            f0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            f0(imageView, 0, M3, an.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            f0(q4bVar, i3, M3, an.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, t66 t66Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        t66Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        q4b q4bVar = this.n;
        if (q4bVar.c == p4b.a) {
            f = 0.6f;
        } else {
            visibleFactor = q4bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = an.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            int M = an.M(46.0f);
            V1 *= an.V1(1.0f, Math.min(1.0f, this.R0 / M), this.Q0);
            q4b q4bVar2 = this.n;
            q4bVar2.setPivotX(q4bVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(an.V1(0.0f, this.S0 - ((getRowHeight() - M) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            q4b q4bVar3 = this.n;
            q4bVar3.setPivotX(q4bVar3.getWidth() / 2.0f);
            q4b q4bVar4 = this.n;
            q4bVar4.setPivotY(q4bVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.n0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        t();
        requestLayout();
    }

    public void setBackButtonImage(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = getContext().getDrawable(i).mutate();
        } else {
            drawable = null;
        }
        setBackButtonDrawable(drawable);
    }

    public void setBackButtonImageAnimated(int i) {
        boolean z;
        Drawable mutate = getContext().getDrawable(i).mutate();
        j4b j4bVar = this.b;
        Drawable drawable = (Drawable) j4bVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        bg4 bg4Var = (bg4) j4bVar.f;
        if (drawable != null && ((n4b) j4bVar.h).N()) {
            j4bVar.c(mutate);
            j4bVar.c = (Drawable) j4bVar.b;
            bg4Var.c(0.0f);
            bg4Var.a(1.0f);
        } else {
            j4bVar.c(mutate);
        }
        if (!z) {
            t();
            requestLayout();
        }
    }

    public void setButtonsGlass(go0 go0Var) {
        this.g0 = go0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(wn0 wn0Var) {
        this.f0 = wn0Var;
        if (wn0Var == null) {
            wn0Var = this.e0;
        }
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.q(wn0Var);
            this.T.q(wn0Var);
            this.U.q(wn0Var);
            this.V.q(wn0Var);
        }
        eo0 eo0Var2 = this.W;
        if (eo0Var2 != null) {
            eo0Var2.q(wn0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.setEnabled(z);
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            q4bVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.p0 != i) {
            this.p0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O0 = z;
    }

    public void setMenuGlassColorProvider(wn0 wn0Var) {
        this.C0 = wn0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.F0;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(ihe iheVar) {
        this.h0 = iheVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.J0 == f) {
            return;
        }
        this.J0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.G0 != i) {
            this.G0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof k4b)) {
            po6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((wt9) ((k4b) view2)).setSearchCloseMorph(0.0f);
            a0(this.I, 1.0f);
        }
        this.I = view;
        t();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        F();
        this.x.setText(charSequence);
        TextView textView = this.x;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        u();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.O = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.P = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(eq4 eq4Var) {
        F();
        this.M.add(eq4Var);
        T();
    }

    public void setSearchItem(u4b u4bVar) {
        if (u4bVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = u4bVar;
    }

    public void setStatusBarInset(int i) {
        if (this.M0 != i) {
            this.M0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.e(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        m4b m4bVar = this.c;
        i5b i5bVar = m4bVar.b;
        if (i5bVar != null && i5bVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(m4bVar.d, charSequence)) {
            m4bVar.d = charSequence;
            i5b i5bVar2 = m4bVar.c;
            if (i5bVar2 == null) {
                i5bVar2 = m4bVar.b();
                m4bVar.c = i5bVar2;
            }
            i5b i5bVar3 = m4bVar.b;
            m4bVar.b = i5bVar2;
            m4bVar.c = i5bVar3;
            i5bVar2.animate().cancel();
            m4bVar.b.l(charSequence, false);
            m4bVar.b.setVisibility(0);
            m4bVar.b.setAlpha(0.0f);
            m4bVar.b.setTranslationY(an.M(6.0f));
            ViewPropertyAnimator duration = m4bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            i5bVar3.animate().cancel();
            i5bVar3.animate().alpha(0.0f).translationY(-an.M(6.0f)).setDuration(380L).setInterpolator(d93Var).withEndAction(new l4b(i5bVar3, (byte) 0)).start();
            m4bVar.requestLayout();
        } else if (!TextUtils.equals(m4bVar.d, charSequence)) {
            m4bVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        m4b m4bVar = this.c;
        int i = 0;
        m4bVar.c(0);
        i5b[] i5bVarArr = m4bVar.a;
        i5b i5bVar = i5bVarArr[1];
        if (i5bVar != null) {
            i5bVar.animate().cancel();
            i5bVarArr[1].setVisibility(8);
        }
        i5bVarArr[0].animate().cancel();
        i5bVarArr[0].setAlpha(1.0f);
        i5bVarArr[0].setTranslationY(0.0f);
        i5bVarArr[0].k(charSequence);
        i5b i5bVar2 = i5bVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        i5bVar2.setVisibility(i);
        m4bVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.y0 = true;
        this.s0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            C();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.P0 != f) {
            this.P0 = f;
            t();
        }
    }

    public final void t() {
        float f;
        t4b t4bVar;
        t4b t4bVar2;
        float f2;
        t4b t4bVar3;
        t4b t4bVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float V1 = an.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        m4b m4bVar = this.c;
        a0(m4bVar, this.P0 * f5);
        m4bVar.setScaleX(V1);
        m4bVar.setScaleY(V1);
        s();
        t4b t4bVar5 = this.d;
        int i = 0;
        if (t4bVar5 != null) {
            t4bVar5.setTranslationX(-G(false));
            a0(this.d, f5);
            float V12 = an.V1(0.7f, 1.0f, f5);
            this.d.setPivotX(t4bVar3.getWidth() - an.M(19.0f));
            this.d.setPivotY(t4bVar4.getHeight() / 2.0f);
            this.d.setScaleX(V12);
            this.d.setScaleY(V12);
        }
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            float f6 = 0.0f;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (!O(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    if (this.J) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((wt9) ((k4b) childAt)).setSearchCloseMorph(f2);
                    if (this.J) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        a0(childAt, f6);
                    }
                }
                a0(childAt, f5);
            }
            i2++;
        }
        t4b t4bVar6 = this.e;
        if (t4bVar6 != null) {
            a0(t4bVar6, actionModeFactor);
            float V13 = an.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(t4bVar.getWidth() - an.M(19.0f));
            this.e.setPivotY(t4bVar2.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        ip ipVar = this.f;
        if (ipVar != null) {
            a0(ipVar, actionModeFactor);
            this.f.setTranslationX((-an.M(16.0f)) * f3);
        }
        ip ipVar2 = this.h;
        if (ipVar2 != null) {
            a0(ipVar2, actionModeFactor);
            this.h.setTranslationX((-an.M(16.0f)) * f3);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            if (this.J) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.H.setScaleX(an.V1(0.5f, 1.0f, f));
            this.H.setScaleY(an.V1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        j4b j4bVar = this.b;
        if (((Drawable) j4bVar.b) != null) {
            j4bVar.setVisibility(0);
            j4bVar.setAlpha(1.0f);
            j4bVar.setScaleX(1.0f);
            j4bVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            j4bVar.setVisibility(i);
            j4bVar.setAlpha(actionModeFactor);
            j4bVar.setScaleX(an.V1(0.6f, 1.0f, actionModeFactor));
            j4bVar.setScaleY(an.V1(0.6f, 1.0f, actionModeFactor));
        }
        j4bVar.invalidate();
        invalidate();
    }

    public final void u() {
        boolean z;
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!Q() || (searchListener != null && !searchListener.m())) && !K() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!N() || !this.Q) {
            z2 = false;
        }
        this.m0.a(z, z2);
        this.w.setEnabled(z);
    }

    @Override
    public final void updateColors() {
        Y();
        this.c.g();
        this.b.d();
        t4b t4bVar = this.d;
        if (t4bVar != null) {
            t4bVar.h();
        }
        t4b t4bVar2 = this.e;
        if (t4bVar2 != null) {
            t4bVar2.h();
        }
        ip ipVar = this.f;
        if (ipVar != null) {
            ipVar.setTextColor(this.v0);
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            q4bVar.d();
        }
        ip ipVar2 = this.h;
        if (ipVar2 != null) {
            ipVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            j0();
        }
        eo0 eo0Var = this.S;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.T;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.W;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            u();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void w() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((eq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        w4b w4bVar = this.i0;
        if (w4bVar != null) {
            w4bVar.a(z);
        }
    }

    public final void y(boolean z) {
        boolean z2;
        d93 d93Var;
        long j;
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    an.x1(this.s);
                }
                t4b t4bVar = this.d;
                if (t4bVar != null && t4bVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    d93Var = d93.h;
                } else {
                    d93Var = d93.f;
                }
                bp0 bp0Var = this.k0;
                bp0Var.c = d93Var;
                bg4 bg4Var = bp0Var.h;
                if (bg4Var != null) {
                    bg4Var.c = d93Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                bp0Var.d = j;
                if (bg4Var != null) {
                    bg4Var.d = j;
                }
                bp0Var.a(false, N());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((eq4) arrayList.get(i)).h) {
                            searchListener.j((eq4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                w();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float z(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = an.M(6.0f);
        float M2 = an.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        t4b t4bVar = this.d;
        float f6 = 0.0f;
        if (t4bVar != null && t4bVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        t4b t4bVar2 = this.e;
        if (t4bVar2 != null) {
            f2 = t4bVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * an.M(12.0f);
                float V1 = an.V1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.J) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, rowHeight - V1, (width - f6) - M3, rowHeight + V1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = an.V1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float V12 = an.V1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - G(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float d = de9.d(1.0f, V12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - d;
            width2 = f13 + d;
            float f15 = M2 * V12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(an.V1(max, getSearchPillLeft(), f8), an.V1(f4, f11, f8), an.V1(width2, getWidth() - M, f8), an.V1(f5, f12, f8));
        return an.V1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
