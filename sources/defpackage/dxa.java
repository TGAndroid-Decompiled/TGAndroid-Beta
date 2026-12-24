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
public class dxa extends FrameLayout implements nb4, tw7, h0c, y97, d16 {
    public boolean A0;
    public sm0 B0;
    public v55 C0;
    public int D0;
    public ImageView E;
    public final RectF E0;
    public View F;
    public final RectF F0;
    public boolean G;
    public float G0;
    public final RectF H;
    private final Path H0;
    public LinearLayout I;
    public final RectF I0;
    public final ArrayList J;
    public int J0;
    public kxa K;
    public final int[] K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public qm0 P;
    public int P0;
    public qm0 Q;
    public qm0 R;
    public qm0 S;
    public qm0 T;
    public boolean U;
    public final gn V;
    public float W;
    public final k0c a;
    public sm0 a0;
    public final zwa b;
    public vm0 b0;
    public final cxa c;
    public im0 c0;
    public jxa d;
    public sm0 d0;
    public jxa e;
    public upc e0;
    public jo f;
    public mxa f0;
    public t7 g0;
    public jo h;
    public final mn0 h0;
    public final mn0 i0;
    public final mn0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public gxa n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public FrameLayout r;
    public int r0;
    public n7 s;
    public int s0;
    public int t0;
    public int u0;
    public boolean v0;
    public ImageView w;
    public boolean w0;
    public TextView x;
    public boolean x0;
    public LinearLayout y;
    public boolean y0;
    public im0 z0;

    public dxa(Context context, k0c k0cVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        a73 a73Var = a73.h;
        this.V = new gn(this, 0L, 380L, a73Var);
        this.W = -1.0f;
        this.h0 = new mn0(0, this, a73Var, 380L, false);
        this.i0 = new mn0(1, this, a73Var, 380L, false);
        this.j0 = new mn0(2, this, a73Var, 250L, false);
        this.l0 = true;
        this.A0 = true;
        this.D0 = -1;
        this.E0 = new RectF();
        this.F0 = new RectF();
        this.G0 = 1.0f;
        this.H0 = new Path();
        this.I0 = new RectF();
        this.J0 = -1;
        this.K0 = new int[2];
        this.M0 = 1.0f;
        this.a = k0cVar;
        setClipChildren(false);
        setWillNotDraw(false);
        W();
        cxa cxaVar = new cxa(this, context);
        this.c = cxaVar;
        addView(cxaVar, n6f.e(-1, -2, 51));
        zwa zwaVar = new zwa(this, context);
        this.b = zwaVar;
        zwaVar.setVisibility(8);
        zwaVar.setContentDescription(wi6.M0(2131754874, null));
        zwaVar.setOnClickListener(new ywa(this, (byte) 0));
        addView(zwaVar, n6f.e(46, 46, 51));
    }

    public static float G(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void Y(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void c0(View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.rightMargin = i3;
    }

    private int getRowHeight() {
        int i = this.D0;
        if (i >= 0) {
            return i;
        }
        return a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (this.l0) {
            int i = this.J0;
            if (i >= 0) {
                return i;
            }
            return bm.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        kxa kxaVar = this.K;
        if (kxaVar != null) {
            return kxaVar.getSearchListener();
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
        return bm.M(f);
    }

    public float getTitlePillLeft() {
        return H(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return I(this.c.a[0]);
    }

    public static float n(dxa dxaVar) {
        return dxaVar.getTitlePillLeft();
    }

    public static float o(dxa dxaVar) {
        return dxaVar.getTitlePillRight();
    }

    private void setSearchCloseCircle(boolean z) {
        int i;
        float f;
        if (this.G == z) {
            return;
        }
        this.G = z;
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
        marginLayoutParams.rightMargin = bm.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final jxa A() {
        if (this.e == null) {
            jxa jxaVar = new jxa(getContext(), this, true);
            this.e = jxaVar;
            View view = this.b;
            addView(jxaVar, indexOfChild(view), n6f.e(-2, -2, 53));
            jo joVar = new jo(getContext(), true, true, true);
            this.f = joVar;
            joVar.setTextSize(bm.M(18.0f));
            this.f.setTypeface(bm.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, a73.h);
            addView(this.f, indexOfChild(view), n6f.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    public final void B() {
        sm0 sm0Var = this.d0;
        if (sm0Var == null) {
            sm0Var = this.a0;
        }
        if (sm0Var == null) {
            return;
        }
        im0 im0Var = this.c0;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        qm0 qm0Var = null;
        qm0 c = sm0Var.c(this, null, false);
        c.q(im0Var);
        vu8.s(c, bm.M(23.0f), 6.0f);
        this.P = c;
        qm0 c2 = sm0Var.c(this, null, false);
        c2.q(im0Var);
        vu8.s(c2, bm.M(23.0f), 6.0f);
        this.Q = c2;
        qm0 c3 = sm0Var.c(this, null, false);
        c3.q(im0Var);
        vu8.s(c3, bm.M(23.0f), 6.0f);
        this.R = c3;
        qm0 c4 = sm0Var.c(this, null, false);
        c4.q(im0Var);
        vu8.s(c4, bm.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            qm0Var = sm0Var.c(this, null, false);
            qm0Var.q(im0Var);
            vu8.s(qm0Var, bm.M(23.0f), 6.0f);
        }
        this.T = qm0Var;
        this.W = bm.M(23.0f);
        invalidate();
    }

    public final gxa C(int i, String str, fxa fxaVar, exa exaVar) {
        dxa dxaVar;
        if (this.n == null) {
            Context context = getContext();
            if (fxaVar == null) {
                fxaVar = (fxa) ewd.h.a();
            }
            fxa fxaVar2 = fxaVar;
            if (exaVar == null) {
                exaVar = (exa) ewd.i.a();
            }
            dxaVar = this;
            gxa gxaVar = new gxa(context, dxaVar, i, str, fxaVar2, exaVar);
            dxaVar.n = gxaVar;
            dxaVar.addView(gxaVar, dxaVar.indexOfChild(dxaVar.b), n6f.e(-2, 46, 53));
            dxaVar.r();
        } else {
            dxaVar = this;
        }
        return dxaVar.n;
    }

    public final jxa D() {
        if (this.d == null) {
            jxa jxaVar = new jxa(getContext(), this, false);
            this.d = jxaVar;
            addView(jxaVar, indexOfChild(this.b), n6f.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void E() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), n6f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, n6f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, n6f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, bm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, n6f.o(-2, -1));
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
        this.s.setCursorSize(bm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 26));
        this.s.addTextChangedListener(new fn6(this, (byte) 16));
        this.y.addView(this.s, n6f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231277);
        this.w.setContentDescription(wi6.M0(2131752055, null));
        this.w.setOnClickListener(new ywa(this, (byte) 1));
        this.r.addView(this.w, n6f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231277);
        this.E.setContentDescription(wi6.M0(2131751997, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new ywa(this, (byte) 2));
        addView(this.E, n6f.e(46, 46, 53));
        g0();
        s();
        y(2, this.j0.e, 0.0f, null);
    }

    public final float F(boolean z) {
        float actionModeFactor;
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            if (gxaVar.getVisibility() != 8 || !z) {
                gxa gxaVar2 = this.n;
                if (z) {
                    actionModeFactor = gxaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * gxaVar2.getVisibleFactor();
                }
                return (bm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float H(xxa xxaVar) {
        cxa cxaVar;
        float width;
        float x = this.c.getX();
        if (xxaVar != null) {
            width = xxaVar.getTextStartX();
        } else {
            width = cxaVar.getWidth() / 2.0f;
        }
        return (x + width) - bm.M(18.0f);
    }

    public final float I(xxa xxaVar) {
        cxa cxaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (xxaVar != null) {
            width = xxaVar.getTextStartX();
        } else {
            width = cxaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (xxaVar != null) {
            i = xxaVar.getSideDrawablesSize() + xxaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + bm.M(18.0f);
    }

    public final boolean J() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ml4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void K() {
        jxa jxaVar = this.e;
        if (jxaVar != null && this.O) {
            this.O = false;
            jxaVar.f();
            this.i0.a(false, M());
            r();
            this.b.b(false, M());
            xw7.e().k(xw7.z4, new Object[0]);
        }
    }

    public final boolean L() {
        if (this.e != null && this.O) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        if (this.n0 && this.o0) {
            return true;
        }
        return false;
    }

    public final boolean N(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
            return false;
        }
        return true;
    }

    public final boolean O() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void P(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        bm.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean Q() {
        if (this.f0 != null) {
            v(true);
            return true;
        } else if (!this.O && this.N) {
            w(true);
            return true;
        } else {
            return false;
        }
    }

    public final void R() {
        ArrayList arrayList;
        boolean z;
        s7 s7Var;
        LinearLayout linearLayout = this.I;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount() - 1;
        while (true) {
            arrayList = this.J;
            if (childCount < 0) {
                break;
            }
            if (!arrayList.contains(((s7) this.I.getChildAt(childCount)).getFilter())) {
                this.I.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ml4 ml4Var = (ml4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    s7Var = (s7) this.I.getChildAt(i2);
                    if (s7Var.getFilter() == ml4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                ml4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(ml4Var);
                s7Var2.setOnClickListener(new b09(this, s7Var2, (byte) 15));
                this.I.addView(s7Var2, i, n6f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.I.getChildCount(); i3++) {
            s7 s7Var3 = (s7) this.I.getChildAt(i3);
            if (i3 == this.I.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            s7Var3.setExpanded(z);
        }
        s();
    }

    public final void S(kxa kxaVar, t7 t7Var) {
        mxa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(kxaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.N();
            }
            t7Var.x0 = menuOverlay;
            t7Var.y0 = kxaVar;
            t7Var.U = false;
            menuOverlay.f(this, kxaVar, t7Var.getPopupLayout());
        }
    }

    public final boolean T(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        a73 a73Var;
        long j;
        jxa jxaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        E();
        if (this.F != null && ((jxaVar = this.d) == null || jxaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        u();
        jxa jxaVar2 = this.d;
        if (jxaVar2 != null) {
            jxaVar2.f();
        }
        n7 n7Var = this.s;
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            charSequence = "";
        }
        n7Var.setText(charSequence);
        this.M = null;
        this.s.requestFocus();
        if (z) {
            bm.I3(this.s);
        }
        jxa jxaVar3 = this.d;
        if (jxaVar3 != null && jxaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            a73Var = a73.h;
        } else {
            a73Var = a73.f;
        }
        mn0 mn0Var = this.h0;
        mn0Var.c = a73Var;
        ob4 ob4Var = mn0Var.h;
        if (ob4Var != null) {
            ob4Var.c = a73Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        mn0Var.d = j;
        if (ob4Var != null) {
            ob4Var.d = j;
        }
        if (z2 && M()) {
            z5 = true;
        }
        mn0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void U() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ml4 ml4Var = (ml4) arrayList.get(size);
            if (ml4Var.h) {
                V(ml4Var);
                return;
            }
        }
    }

    public final void V(ml4 ml4Var) {
        if (ml4Var.h && this.J.remove(ml4Var)) {
            R();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(ml4Var);
            searchListener.l(this.s);
        }
    }

    public final void W() {
        boolean z = this.v0;
        k0c k0cVar = this.a;
        if (!z) {
            this.p0 = p0c.u0(p0c.A6, k0cVar);
        }
        if (!this.w0) {
            this.q0 = p0c.u0(p0c.s6, k0cVar);
        }
        if (!this.x0) {
            this.r0 = p0c.u0(p0c.A6, k0cVar);
        }
        this.s0 = p0c.u0(p0c.A6, k0cVar);
        if (!this.y0) {
            this.t0 = p0c.u0(p0c.c6, k0cVar);
        }
        this.u0 = p0c.u0(p0c.c6, k0cVar);
    }

    public final void X(int i, boolean z) {
        boolean z2;
        String E = wi6.E(i, ' ');
        A();
        jo joVar = this.f;
        if (z && M() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        joVar.c(E, z2, true);
    }

    public final void Z(float f, int i, int i2) {
        if (this.N0 == f && this.O0 == i && this.P0 == i2) {
            return;
        }
        this.N0 = f;
        this.O0 = i;
        this.P0 = i2;
        q();
        invalidate();
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void a0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override
    public final void b(mxa mxaVar, t7 t7Var) {
        this.f0 = mxaVar;
        this.g0 = t7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = bm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            x(rectF);
            return true;
        }
        float M2 = bm.M(23.0f);
        View view = (View) t7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + f;
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    @Override
    public final void d(b16 b16Var) {
        gxa gxaVar;
        if (this.P != null) {
            zwa zwaVar = this.b;
            if (zwaVar.getVisibility() == 0 && zwaVar.getAlpha() > 0.0f) {
                p(zwaVar, b16Var);
            }
        }
        if (this.R != null && (gxaVar = this.n) != null && gxaVar.c == fxa.a && gxaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, b16Var);
        }
        qm0 qm0Var = this.Q;
        RectF rectF = this.I0;
        if (qm0Var != null && x(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b16Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b16Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!N(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof qm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((qm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                b16Var.a(this.H0);
            }
        }
    }

    public final void d0(int i, Runnable runnable) {
        cxa cxaVar = this.c;
        cxaVar.h = runnable;
        invalidate();
        if (cxaVar.n == i && cxaVar.r[0] == i) {
            return;
        }
        cxaVar.n = i;
        cxaVar.a(0);
        cxaVar.requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.v4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        mxa mxaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        gxa gxaVar;
        this.n0 = this.o0;
        int M = bm.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            zwa zwaVar = this.b;
            if (zwaVar.getVisibility() == 0 && zwaVar.getAlpha() > 0.0f) {
                float width = (zwaVar.getWidth() / 2.0f) + zwaVar.getX();
                float height = (zwaVar.getHeight() / 2.0f) + zwaVar.getY();
                float scaleX = zwaVar.getScaleX() * (zwaVar.getWidth() / 2.0f);
                float scaleY = zwaVar.getScaleY() * (zwaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (zwaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (gxaVar = this.n) != null && gxaVar.c == fxa.a && gxaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float G = G(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float G2 = G(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (G - scaleX2)) - M, ((int) (G2 - scaleY2)) - M, ((int) (G + scaleX2)) + M, ((int) (G2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        cxa cxaVar = this.c;
        Runnable runnable = cxaVar.h;
        int[] iArr = cxaVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float e = this.V.e(z);
        if (this.T != null) {
            if (cxaVar.getVisibility() == 0) {
                f3 = cxaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                xxa xxaVar = cxaVar.a[i];
                if (xxaVar != null && xxaVar.getVisibility() == 0) {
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
                    float alpha = xxaVar.getAlpha();
                    if (i == 0) {
                        f5 = e;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (H(xxaVar) * f10) + f8;
                        f9 = (I(xxaVar) * f10) + f9;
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
                RectF rectF = this.F0;
                c(null, rectF);
                float f11 = f8 / f7;
                rectF.left = f11;
                float f12 = f9 / f7;
                rectF.right = f12;
                this.T.setBounds(((int) f11) - M, ((int) rectF.top) - M, ((int) f12) + M, ((int) rectF.bottom) + M);
                qm0 qm0Var = this.T;
                mxa mxaVar2 = this.f0;
                if (mxaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && mxaVar2 != null && mxaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                qm0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float x = x(rectF2);
            t7 t7Var = this.g0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z3 = true;
            }
            if (x > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                qm0 qm0Var2 = this.Q;
                int i3 = (int) (x * f * this.G0);
                if (z3 && (mxaVar = this.f0) != null && mxaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                qm0Var2.setAlpha(i3);
                this.Q.draw(canvas);
            }
        }
        if (this.S != null) {
            RectF rectF3 = this.H;
            if (z(rectF3)) {
                this.S.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
                this.S.setAlpha(255);
                this.S.draw(canvas);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t7 t7Var;
        if (view != this.d || (t7Var = this.g0) == null || t7Var.getParent() != this.d) {
            if (view == this.c && this.f0 != null && this.g0 == null) {
                return false;
            }
            if (view == this.r && getSearchFactor() < 1.0f) {
                RectF rectF = this.E0;
                x(rectF);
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
    public final boolean e() {
        return true;
    }

    public final void e0() {
        if (this.e != null && !this.O) {
            this.O = true;
            jxa jxaVar = this.d;
            if (jxaVar != null) {
                jxaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.N) {
                bm.x1(n7Var);
            }
            this.i0.a(true, M());
            r();
            this.b.b(true, M());
            xw7.e().k(xw7.z4, new Object[0]);
        }
    }

    @Override
    public final boolean f(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void f0() {
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        qm0 qm0Var2 = this.T;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        invalidate();
        mxa mxaVar = this.f0;
        if (mxaVar != null) {
            mxaVar.invalidate();
        }
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        n7 n7Var = this.s;
        int i = p0c.A6;
        k0c k0cVar = this.a;
        n7Var.setTextColor(p0c.u0(i, k0cVar));
        this.x.setTextColor(p0c.u0(i, k0cVar));
        this.s.setHintTextColor(p0c.u0(p0c.B6, k0cVar));
        this.s.setCursorColor(p0c.u0(i, k0cVar));
        this.s.setHighlightColor(p0c.u0(p0c.fg, k0cVar));
        this.s.setHandlesColor(p0c.u0(p0c.gg, k0cVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(p0c.d0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(p0c.d0(this.t0, 1, -1));
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public jxa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public jo getActionModeTitle() {
        A();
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
        im0 im0Var = this.c0;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        if (im0Var != null) {
            return im0Var.j();
        }
        return 0;
    }

    @Override
    public im0 getButtonsGlassColorProvider() {
        im0 im0Var = this.c0;
        if (im0Var != null) {
            return im0Var;
        }
        return this.b0;
    }

    public gxa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public jxa getMenu() {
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
    public im0 getMenuGlassColorProvider() {
        im0 im0Var = this.z0;
        if (im0Var != null) {
            return im0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public mxa getMenuOverlay() {
        upc upcVar = this.e0;
        if (upcVar != null) {
            return (mxa) upcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        x(rectF);
        return rectF.left;
    }

    @Override
    public k0c getMenuResourcesProvider() {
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
        xxa xxaVar;
        if (this.f0 != null && this.g0 == null && (xxaVar = this.c.a[0]) != null) {
            return xxaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public mxa getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
    }

    public EditTextBoldCursor getSearchField() {
        E();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public xxa getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        xxa xxaVar = this.c.a[0];
        if (xxaVar != null) {
            charSequence = xxaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        cxa cxaVar = this.c;
        cxaVar.c(0);
        return cxaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public xxa getTitleTextView() {
        return this.c.a[0];
    }

    public xxa getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        if (t7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final qm0 k(mxa mxaVar) {
        sm0 sm0Var = this.B0;
        if (sm0Var == null) {
            sm0Var = this.a0;
        }
        if (sm0Var == null) {
            return null;
        }
        qm0 c = sm0Var.c(mxaVar, null, false);
        c.q(this.b0);
        vu8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0 = true;
        xw7.e().b(this, xw7.v4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        xw7.e().n(this, xw7.v4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int h;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.N0 > 0.0f) {
            q();
        }
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!N(childAt) && childAt.getVisibility() != 8) {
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
                        h = vu8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (vu8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (vu8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        int i11 = rowTop + rowHeight + this.m0;
        zwa zwaVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) zwaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - bm.M(46.0f)) / 2) + rowTop;
        c0(zwaVar, bm.M(6.0f), M3, 0);
        jxa jxaVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (jxaVar != null && jxaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float F = F(true);
        int[] iArr2 = this.K0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i15);
            if (!N(childAt)) {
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
                        iArr[i10] = j47.e(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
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
            M = bm.M(64.0f);
        } else {
            M = bm.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && F <= 0.0f) {
            M2 = bm.M(18.0f);
        } else {
            M2 = ((int) (f + F)) + bm.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        cxa cxaVar = this.c;
        if (cxaVar.e != max || cxaVar.f != max2) {
            cxaVar.e = max;
            cxaVar.f = max2;
            cxaVar.requestLayout();
        }
        c0(cxaVar, i16, rowTop, i16);
        cxaVar.getLayoutParams().height = rowHeight;
        jxa jxaVar2 = this.d;
        if (jxaVar2 != null) {
            c0(jxaVar2, i16, rowTop, bm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        jxa jxaVar3 = this.e;
        if (jxaVar3 != null) {
            c0(jxaVar3, i16, rowTop, bm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            jxa jxaVar4 = this.e;
            if (jxaVar4 != null) {
                f3 = jxaVar4.getTargetPillWidth();
            }
            int M4 = bm.M(18.0f) + ((int) f3);
            jo joVar = this.h;
            if (joVar != null && joVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            jo joVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                c0(joVar2, bm.M(66.0f), i18 - bm.M(22.0f), M4);
                this.f.getLayoutParams().height = bm.M(22.0f);
                c0(this.h, bm.M(66.0f), bm.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = bm.M(18.0f);
            } else {
                c0(joVar2, bm.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = bm.M(6.0f);
            if (this.G) {
                i4 = bm.M(52.0f);
            } else {
                i4 = 0;
            }
            c0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            c0(imageView, 0, M3, bm.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            c0(gxaVar, i3, M3, bm.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, b16 b16Var) {
        float G = G(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float G2 = G(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(G - scaleX, G2 - scaleY, G + scaleX, G2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        b16Var.a(this.H0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Y(this.n, visibleFactor);
        gxa gxaVar = this.n;
        if (gxaVar.c == fxa.a) {
            f = 0.6f;
        } else {
            visibleFactor = gxaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = bm.V1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = bm.M(46.0f);
            V1 *= bm.V1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            gxa gxaVar2 = this.n;
            gxaVar2.setPivotX(gxaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(bm.V1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            gxa gxaVar3 = this.n;
            gxaVar3.setPivotX(gxaVar3.getWidth() / 2.0f);
            gxa gxaVar4 = this.n;
            gxaVar4.setPivotY(gxaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public final void r() {
        float f;
        jxa jxaVar;
        jxa jxaVar2;
        float f2;
        jxa jxaVar3;
        jxa jxaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float V1 = bm.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        cxa cxaVar = this.c;
        Y(cxaVar, this.M0 * f5);
        cxaVar.setScaleX(V1);
        cxaVar.setScaleY(V1);
        q();
        jxa jxaVar5 = this.d;
        int i = 0;
        if (jxaVar5 != null) {
            jxaVar5.setTranslationX(-F(false));
            Y(this.d, f5);
            float V12 = bm.V1(0.7f, 1.0f, f5);
            this.d.setPivotX(jxaVar3.getWidth() - bm.M(19.0f));
            this.d.setPivotY(jxaVar4.getHeight() / 2.0f);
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
            if (!N(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.F) {
                    if (this.G) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((jn9) ((axa) childAt)).setSearchCloseMorph(f2);
                    if (this.G) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        Y(childAt, f6);
                    }
                }
                Y(childAt, f5);
            }
            i2++;
        }
        jxa jxaVar6 = this.e;
        if (jxaVar6 != null) {
            Y(jxaVar6, actionModeFactor);
            float V13 = bm.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(jxaVar.getWidth() - bm.M(19.0f));
            this.e.setPivotY(jxaVar2.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        jo joVar = this.f;
        if (joVar != null) {
            Y(joVar, actionModeFactor);
            this.f.setTranslationX((-bm.M(16.0f)) * f3);
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            Y(joVar2, actionModeFactor);
            this.h.setTranslationX((-bm.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            Y(imageView, f);
            this.E.setScaleX(bm.V1(0.5f, 1.0f, f));
            this.E.setScaleY(bm.V1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Y(frameLayout, f4);
            RectF rectF = this.E0;
            x(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        zwa zwaVar = this.b;
        if (((Drawable) zwaVar.b) != null) {
            zwaVar.setVisibility(0);
            zwaVar.setAlpha(1.0f);
            zwaVar.setScaleX(1.0f);
            zwaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            zwaVar.setVisibility(i);
            zwaVar.setAlpha(actionModeFactor);
            zwaVar.setScaleX(bm.V1(0.6f, 1.0f, actionModeFactor));
            zwaVar.setScaleY(bm.V1(0.6f, 1.0f, actionModeFactor));
        }
        zwaVar.invalidate();
        invalidate();
    }

    public final void s() {
        boolean z;
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!O() || (searchListener != null && !searchListener.m())) && !J() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!M() || !this.N) {
            z2 = false;
        }
        this.j0.a(z, z2);
        this.w.setEnabled(z);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.k0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        r();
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
        zwa zwaVar = this.b;
        Drawable drawable = (Drawable) zwaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        ob4 ob4Var = (ob4) zwaVar.f;
        if (drawable != null && ((dxa) zwaVar.h).M()) {
            zwaVar.c(mutate);
            zwaVar.c = (Drawable) zwaVar.b;
            ob4Var.c(0.0f);
            ob4Var.a(1.0f);
        } else {
            zwaVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(sm0 sm0Var) {
        this.d0 = sm0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(im0 im0Var) {
        this.c0 = im0Var;
        if (im0Var == null) {
            im0Var = this.b0;
        }
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.q(im0Var);
            this.Q.q(im0Var);
            this.R.q(im0Var);
            this.S.q(im0Var);
        }
        qm0 qm0Var2 = this.T;
        if (qm0Var2 != null) {
            qm0Var2.q(im0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        jxa jxaVar = this.d;
        if (jxaVar != null) {
            jxaVar.setEnabled(z);
        }
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            gxaVar.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            requestLayout();
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.L0 = z;
    }

    public void setMenuGlassColorProvider(im0 im0Var) {
        this.z0 = im0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        v55 v55Var = this.C0;
        if (v55Var != null) {
            v55Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(upc upcVar) {
        this.e0 = upcVar;
    }

    public void setMenuPillAlpha(float f) {
        if (this.G0 == f) {
            return;
        }
        this.G0 = f;
        invalidate();
    }

    public void setOccupyStatusBar(boolean z) {
        if (this.l0 != z) {
            this.l0 = z;
            requestLayout();
        }
    }

    public void setRowHeight(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSearchCloseAnchor(View view) {
        if (view != null && !(view instanceof axa)) {
            vi6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((jn9) ((axa) view2)).setSearchCloseMorph(0.0f);
            Y(this.F, 1.0f);
        }
        this.F = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        E();
        this.x.setText(charSequence);
        TextView textView = this.x;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        s();
    }

    public void setSearchFieldHint(CharSequence charSequence) {
        this.L = charSequence;
        n7 n7Var = this.s;
        if (n7Var != null) {
            n7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        n7 n7Var = this.s;
        if (n7Var == null) {
            this.M = charSequence;
            return;
        }
        n7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(ml4 ml4Var) {
        E();
        this.J.add(ml4Var);
        R();
    }

    public void setSearchItem(kxa kxaVar) {
        if (kxaVar == null && this.K != null && this.N) {
            w(true);
        }
        this.K = kxaVar;
    }

    public void setStatusBarInset(int i) {
        if (this.J0 != i) {
            this.J0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.e(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!M()) {
            setSubtitle(charSequence);
            return;
        }
        cxa cxaVar = this.c;
        xxa xxaVar = cxaVar.b;
        if (xxaVar != null && xxaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(cxaVar.d, charSequence)) {
            cxaVar.d = charSequence;
            xxa xxaVar2 = cxaVar.c;
            if (xxaVar2 == null) {
                xxaVar2 = cxaVar.b();
                cxaVar.c = xxaVar2;
            }
            xxa xxaVar3 = cxaVar.b;
            cxaVar.b = xxaVar2;
            cxaVar.c = xxaVar3;
            xxaVar2.animate().cancel();
            cxaVar.b.l(charSequence, false);
            cxaVar.b.setVisibility(0);
            cxaVar.b.setAlpha(0.0f);
            cxaVar.b.setTranslationY(bm.M(6.0f));
            ViewPropertyAnimator duration = cxaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            xxaVar3.animate().cancel();
            xxaVar3.animate().alpha(0.0f).translationY(-bm.M(6.0f)).setDuration(380L).setInterpolator(a73Var).withEndAction(new bxa(xxaVar3, (byte) 0)).start();
            cxaVar.requestLayout();
        } else if (!TextUtils.equals(cxaVar.d, charSequence)) {
            cxaVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        cxa cxaVar = this.c;
        int i = 0;
        cxaVar.c(0);
        xxa[] xxaVarArr = cxaVar.a;
        xxa xxaVar = xxaVarArr[1];
        if (xxaVar != null) {
            xxaVar.animate().cancel();
            xxaVarArr[1].setVisibility(8);
        }
        xxaVarArr[0].animate().cancel();
        xxaVarArr[0].setAlpha(1.0f);
        xxaVarArr[0].setTranslationY(0.0f);
        xxaVarArr[0].k(charSequence);
        xxa xxaVar2 = xxaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        xxaVar2.setVisibility(i);
        cxaVar.requestLayout();
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.g();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            B();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.M0 != f) {
            this.M0 = f;
            r();
        }
    }

    public final void t() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            s();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    public final void u() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ml4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        R();
    }

    @Override
    public final void updateColors() {
        W();
        this.c.g();
        this.b.d();
        jxa jxaVar = this.d;
        if (jxaVar != null) {
            jxaVar.h();
        }
        jxa jxaVar2 = this.e;
        if (jxaVar2 != null) {
            jxaVar2.h();
        }
        jo joVar = this.f;
        if (joVar != null) {
            joVar.setTextColor(this.s0);
        }
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            gxaVar.d();
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            joVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            g0();
        }
        qm0 qm0Var = this.P;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        qm0 qm0Var2 = this.Q;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        qm0 qm0Var3 = this.T;
        if (qm0Var3 != null) {
            qm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v(boolean z) {
        mxa mxaVar = this.f0;
        if (mxaVar != null) {
            mxaVar.a(z);
        }
    }

    public final void w(boolean z) {
        boolean z2;
        a73 a73Var;
        long j;
        if (this.N) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    bm.x1(this.s);
                }
                jxa jxaVar = this.d;
                if (jxaVar != null && jxaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    a73Var = a73.h;
                } else {
                    a73Var = a73.f;
                }
                mn0 mn0Var = this.h0;
                mn0Var.c = a73Var;
                ob4 ob4Var = mn0Var.h;
                if (ob4Var != null) {
                    ob4Var.c = a73Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                mn0Var.d = j;
                if (ob4Var != null) {
                    ob4Var.d = j;
                }
                mn0Var.a(false, M());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((ml4) arrayList.get(i)).h) {
                            searchListener.j((ml4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                u();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float x(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = bm.M(6.0f);
        float M2 = bm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        jxa jxaVar = this.d;
        float f6 = 0.0f;
        if (jxaVar != null && jxaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        jxa jxaVar2 = this.e;
        if (jxaVar2 != null) {
            f2 = jxaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * bm.M(12.0f);
                float V1 = bm.V1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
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
            f = bm.V1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float V12 = bm.V1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - F(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float z = j47.z(1.0f, V12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - z;
            width2 = f13 + z;
            float f15 = M2 * V12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(bm.V1(max, getSearchPillLeft(), f8), bm.V1(f4, f11, f8), bm.V1(width2, getWidth() - M, f8), bm.V1(f5, f12, f8));
        return bm.V1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    @Override
    public void y(int i, float f, float f2, ob4 ob4Var) {
        int i2;
        if (i == 2) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setAlpha(f);
                float f3 = (f * 0.5f) + 0.5f;
                this.w.setScaleX(f3);
                this.w.setScaleY(f3);
                ImageView imageView2 = this.w;
                if (this.G) {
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
        r();
    }

    public final boolean z(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = bm.M(6.0f);
            float M3 = bm.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                jn9 jn9Var = (jn9) ((axa) view);
                float M4 = bm.M(6.0f);
                rectF.set(M4, M4, jn9Var.getWidth() - M, jn9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(bm.V1(rectF.left, f, actionModeFactor), bm.V1(rectF.top, rowHeight - M3, actionModeFactor), bm.V1(rectF.right, width, actionModeFactor), bm.V1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
