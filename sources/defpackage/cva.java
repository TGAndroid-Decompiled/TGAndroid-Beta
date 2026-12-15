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
public class cva extends FrameLayout implements qb4, ov7, xxb, u87, q06 {
    public boolean A0;
    public tm0 B0;
    public k55 C0;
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
    public jva K;
    public final int[] K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public rm0 P;
    public int P0;
    public rm0 Q;
    public rm0 R;
    public rm0 S;
    public rm0 T;
    public boolean U;
    public final gn V;
    public float W;
    public final ayb a;
    public tm0 a0;
    public final yua b;
    public xm0 b0;
    public final bva c;
    public jm0 c0;
    public iva d;
    public tm0 d0;
    public iva e;
    public rmc e0;
    public jo f;
    public lva f0;
    public t7 g0;
    public jo h;
    public final on0 h0;
    public final on0 i0;
    public final on0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public fva n;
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
    public jm0 z0;

    public cva(Context context, ayb aybVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        f73 f73Var = f73.h;
        this.V = new gn(this, 0L, 380L, f73Var);
        this.W = -1.0f;
        this.h0 = new on0(0, this, f73Var, 380L, false);
        this.i0 = new on0(1, this, f73Var, 380L, false);
        this.j0 = new on0(2, this, f73Var, 250L, false);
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
        this.a = aybVar;
        setClipChildren(false);
        setWillNotDraw(false);
        X();
        bva bvaVar = new bva(this, context);
        this.c = bvaVar;
        addView(bvaVar, j3f.e(-1, -2, 51));
        yua yuaVar = new yua(this, context);
        this.b = yuaVar;
        yuaVar.setVisibility(8);
        yuaVar.setContentDescription(ii6.M0(2131754874, null));
        yuaVar.setOnClickListener(new xua(this, (byte) 0));
        addView(yuaVar, j3f.e(46, 46, 51));
    }

    public static float H(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void Z(View view, float f) {
        int i;
        view.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
    }

    public static void d0(View view, int i, int i2, int i3) {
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
        jva jvaVar = this.K;
        if (jvaVar != null) {
            return jvaVar.getSearchListener();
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
        return I(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float n(cva cvaVar) {
        return cvaVar.getTitlePillLeft();
    }

    public static float o(cva cvaVar) {
        return cvaVar.getTitlePillRight();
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

    public final iva A() {
        if (this.e == null) {
            iva ivaVar = new iva(getContext(), this, true);
            this.e = ivaVar;
            View view = this.b;
            addView(ivaVar, indexOfChild(view), j3f.e(-2, -2, 53));
            jo joVar = new jo(getContext(), true, true, true);
            this.f = joVar;
            joVar.setTextSize(bm.M(18.0f));
            this.f.setTypeface(bm.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, f73.h);
            addView(this.f, indexOfChild(view), j3f.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    public final void B() {
        tm0 tm0Var = this.d0;
        if (tm0Var == null) {
            tm0Var = this.a0;
        }
        if (tm0Var == null) {
            return;
        }
        jm0 jm0Var = this.c0;
        if (jm0Var == null) {
            jm0Var = this.b0;
        }
        rm0 rm0Var = null;
        rm0 c = tm0Var.c(this, null, false);
        c.q(jm0Var);
        dt8.s(c, bm.M(23.0f), 6.0f);
        this.P = c;
        rm0 c2 = tm0Var.c(this, null, false);
        c2.q(jm0Var);
        dt8.s(c2, bm.M(23.0f), 6.0f);
        this.Q = c2;
        rm0 c3 = tm0Var.c(this, null, false);
        c3.q(jm0Var);
        dt8.s(c3, bm.M(23.0f), 6.0f);
        this.R = c3;
        rm0 c4 = tm0Var.c(this, null, false);
        c4.q(jm0Var);
        dt8.s(c4, bm.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            rm0Var = tm0Var.c(this, null, false);
            rm0Var.q(jm0Var);
            dt8.s(rm0Var, bm.M(23.0f), 6.0f);
        }
        this.T = rm0Var;
        this.W = bm.M(23.0f);
        invalidate();
    }

    public final fva C(int i, String str, eva evaVar, dva dvaVar) {
        cva cvaVar;
        if (this.n == null) {
            Context context = getContext();
            if (evaVar == null) {
                evaVar = (eva) usd.h.a();
            }
            eva evaVar2 = evaVar;
            if (dvaVar == null) {
                dvaVar = (dva) usd.i.a();
            }
            cvaVar = this;
            fva fvaVar = new fva(context, cvaVar, i, str, evaVar2, dvaVar);
            cvaVar.n = fvaVar;
            cvaVar.addView(fvaVar, cvaVar.indexOfChild(cvaVar.b), j3f.e(-2, 46, 53));
            cvaVar.r();
        } else {
            cvaVar = this;
        }
        return cvaVar.n;
    }

    public final iva D() {
        if (this.d == null) {
            iva ivaVar = new iva(getContext(), this, false);
            this.d = ivaVar;
            addView(ivaVar, indexOfChild(this.b), j3f.e(-2, -2, 53));
            r();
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
        addView(this.r, indexOfChild(this.b), j3f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, j3f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, j3f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, bm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, j3f.o(-2, -1));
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
        this.s.addTextChangedListener(new qm6(this, (byte) 16));
        this.y.addView(this.s, j3f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(ii6.M0(2131752058, null));
        this.w.setOnClickListener(new xua(this, (byte) 1));
        this.r.addView(this.w, j3f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(ii6.M0(2131752000, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new xua(this, (byte) 2));
        addView(this.E, j3f.e(46, 46, 53));
        h0();
        s();
        u(2, this.j0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        fva fvaVar = this.n;
        if (fvaVar != null) {
            if (fvaVar.getVisibility() != 8 || !z) {
                fva fvaVar2 = this.n;
                if (z) {
                    actionModeFactor = fvaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * fvaVar2.getVisibleFactor();
                }
                return (bm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float I(wva wvaVar) {
        bva bvaVar;
        float width;
        float x = this.c.getX();
        if (wvaVar != null) {
            width = wvaVar.getTextStartX();
        } else {
            width = bvaVar.getWidth() / 2.0f;
        }
        return (x + width) - bm.M(18.0f);
    }

    public final float J(wva wvaVar) {
        bva bvaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (wvaVar != null) {
            width = wvaVar.getTextStartX();
        } else {
            width = bvaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (wvaVar != null) {
            i = wvaVar.getSideDrawablesSize() + wvaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + bm.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ql4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        iva ivaVar = this.e;
        if (ivaVar != null && this.O) {
            this.O = false;
            ivaVar.f();
            this.i0.a(false, N());
            r();
            this.b.b(false, N());
            sv7.e().k(sv7.w4, new Object[0]);
        }
    }

    public final boolean M() {
        if (this.e != null && this.O) {
            return true;
        }
        return false;
    }

    public final boolean N() {
        if (this.n0 && this.o0) {
            return true;
        }
        return false;
    }

    public final boolean O(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
            return false;
        }
        return true;
    }

    public final boolean P() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Q(int i, KeyEvent keyEvent) {
        if (i != 3) {
            if (keyEvent != null) {
                if ((keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 84) && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return;
                }
            } else {
                return;
            }
        }
        bm.w1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean R() {
        if (this.f0 != null) {
            w(true);
            return true;
        } else if (!this.O && this.N) {
            x(true);
            return true;
        } else {
            return false;
        }
    }

    public final void S() {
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
            ql4 ql4Var = (ql4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    s7Var = (s7) this.I.getChildAt(i2);
                    if (s7Var.getFilter() == ql4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                ql4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(ql4Var);
                s7Var2.setOnClickListener(new ly8(this, s7Var2, (byte) 15));
                this.I.addView(s7Var2, i, j3f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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

    public final void T(jva jvaVar, t7 t7Var) {
        lva menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(jvaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.B();
            }
            t7Var.x0 = menuOverlay;
            t7Var.y0 = jvaVar;
            t7Var.U = false;
            menuOverlay.f(this, jvaVar, t7Var.getPopupLayout());
        }
    }

    public final boolean U(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        f73 f73Var;
        long j;
        iva ivaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.F != null && ((ivaVar = this.d) == null || ivaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        v();
        iva ivaVar2 = this.d;
        if (ivaVar2 != null) {
            ivaVar2.f();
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
            bm.H3(this.s);
        }
        iva ivaVar3 = this.d;
        if (ivaVar3 != null && ivaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            f73Var = f73.h;
        } else {
            f73Var = f73.f;
        }
        on0 on0Var = this.h0;
        on0Var.c = f73Var;
        rb4 rb4Var = on0Var.h;
        if (rb4Var != null) {
            rb4Var.c = f73Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        on0Var.d = j;
        if (rb4Var != null) {
            rb4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        on0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void V() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ql4 ql4Var = (ql4) arrayList.get(size);
            if (ql4Var.h) {
                W(ql4Var);
                return;
            }
        }
    }

    public final void W(ql4 ql4Var) {
        if (ql4Var.h && this.J.remove(ql4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(ql4Var);
            searchListener.l(this.s);
        }
    }

    public final void X() {
        boolean z = this.v0;
        ayb aybVar = this.a;
        if (!z) {
            this.p0 = eyb.u0(eyb.A6, aybVar);
        }
        if (!this.w0) {
            this.q0 = eyb.u0(eyb.s6, aybVar);
        }
        if (!this.x0) {
            this.r0 = eyb.u0(eyb.A6, aybVar);
        }
        this.s0 = eyb.u0(eyb.A6, aybVar);
        if (!this.y0) {
            this.t0 = eyb.u0(eyb.c6, aybVar);
        }
        this.u0 = eyb.u0(eyb.c6, aybVar);
    }

    public final void Y(int i, boolean z) {
        boolean z2;
        String E = ii6.E(i, ' ');
        A();
        jo joVar = this.f;
        if (z && N() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        joVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void a0(float f, int i, int i2) {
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
    public final void b(lva lvaVar, t7 t7Var) {
        this.f0 = lvaVar;
        this.g0 = t7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.y0 = true;
        this.t0 = i;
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
            y(rectF);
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

    public final void c0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override
    public final void d(o06 o06Var) {
        fva fvaVar;
        if (this.P != null) {
            yua yuaVar = this.b;
            if (yuaVar.getVisibility() == 0 && yuaVar.getAlpha() > 0.0f) {
                p(yuaVar, o06Var);
            }
        }
        if (this.R != null && (fvaVar = this.n) != null && fvaVar.c == eva.a && fvaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, o06Var);
        }
        rm0 rm0Var = this.Q;
        RectF rectF = this.I0;
        if (rm0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            o06Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            o06Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof rm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((rm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                o06Var.a(this.H0);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.s4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        lva lvaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        fva fvaVar;
        this.n0 = this.o0;
        int M = bm.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            yua yuaVar = this.b;
            if (yuaVar.getVisibility() == 0 && yuaVar.getAlpha() > 0.0f) {
                float width = (yuaVar.getWidth() / 2.0f) + yuaVar.getX();
                float height = (yuaVar.getHeight() / 2.0f) + yuaVar.getY();
                float scaleX = yuaVar.getScaleX() * (yuaVar.getWidth() / 2.0f);
                float scaleY = yuaVar.getScaleY() * (yuaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (yuaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (fvaVar = this.n) != null && fvaVar.c == eva.a && fvaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        bva bvaVar = this.c;
        Runnable runnable = bvaVar.h;
        int[] iArr = bvaVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (bvaVar.getVisibility() == 0) {
                f3 = bvaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                wva wvaVar = bvaVar.a[i];
                if (wvaVar != null && wvaVar.getVisibility() == 0) {
                    if (i == 0) {
                        if (d > 0.0f) {
                            f4 = f6;
                        }
                    } else {
                        f4 = f6;
                        if (iArr[1] != 1) {
                            i++;
                            f6 = f4;
                        }
                    }
                    float alpha = wvaVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (I(wvaVar) * f10) + f8;
                        f9 = (J(wvaVar) * f10) + f9;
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
                rm0 rm0Var = this.T;
                lva lvaVar2 = this.f0;
                if (lvaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && lvaVar2 != null && lvaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                rm0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float y = y(rectF2);
            t7 t7Var = this.g0;
            if (t7Var != null && t7Var.getParent() == this.d) {
                z3 = true;
            }
            if (y > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                rm0 rm0Var2 = this.Q;
                int i3 = (int) (y * f * this.G0);
                if (z3 && (lvaVar = this.f0) != null && lvaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                rm0Var2.setAlpha(i3);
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
                y(rectF);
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

    public final void e0(int i, Runnable runnable) {
        bva bvaVar = this.c;
        bvaVar.h = runnable;
        invalidate();
        if (bvaVar.n == i && bvaVar.r[0] == i) {
            return;
        }
        bvaVar.n = i;
        bvaVar.a(0);
        bvaVar.requestLayout();
    }

    @Override
    public final boolean f(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void f0() {
        if (this.e != null && !this.O) {
            this.O = true;
            iva ivaVar = this.d;
            if (ivaVar != null) {
                ivaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.N) {
                bm.w1(n7Var);
            }
            this.i0.a(true, N());
            r();
            this.b.b(true, N());
            sv7.e().k(sv7.w4, new Object[0]);
        }
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        rm0 rm0Var = this.P;
        if (rm0Var != null) {
            rm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        rm0 rm0Var2 = this.T;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        invalidate();
        lva lvaVar = this.f0;
        if (lvaVar != null) {
            lvaVar.invalidate();
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public iva getActionMode() {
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
        jm0 jm0Var = this.c0;
        if (jm0Var == null) {
            jm0Var = this.b0;
        }
        if (jm0Var != null) {
            return jm0Var.K1();
        }
        return 0;
    }

    @Override
    public jm0 getButtonsGlassColorProvider() {
        jm0 jm0Var = this.c0;
        if (jm0Var != null) {
            return jm0Var;
        }
        return this.b0;
    }

    public fva getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public iva getMenu() {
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
    public jm0 getMenuGlassColorProvider() {
        jm0 jm0Var = this.z0;
        if (jm0Var != null) {
            return jm0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public lva getMenuOverlay() {
        rmc rmcVar = this.e0;
        if (rmcVar != null) {
            return (lva) rmcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override
    public ayb getMenuResourcesProvider() {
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
        wva wvaVar;
        if (this.f0 != null && this.g0 == null && (wvaVar = this.c.a[0]) != null) {
            return wvaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public lva getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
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

    public wva getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        wva wvaVar = this.c.a[0];
        if (wvaVar != null) {
            charSequence = wvaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        bva bvaVar = this.c;
        bvaVar.c(0);
        return bvaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public wva getTitleTextView() {
        return this.c.a[0];
    }

    public wva getTitleTextView2() {
        return this.c.a[1];
    }

    public float getTitlesAlpha() {
        return this.M0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public final void h0() {
        n7 n7Var = this.s;
        int i = eyb.A6;
        ayb aybVar = this.a;
        n7Var.setTextColor(eyb.u0(i, aybVar));
        this.x.setTextColor(eyb.u0(i, aybVar));
        this.s.setHintTextColor(eyb.u0(eyb.B6, aybVar));
        this.s.setCursorColor(eyb.u0(i, aybVar));
        this.s.setHighlightColor(eyb.u0(eyb.fg, aybVar));
        this.s.setHandlesColor(eyb.u0(eyb.gg, aybVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(eyb.c0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(eyb.c0(this.t0, 1, -1));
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
    public final rm0 k(lva lvaVar) {
        tm0 tm0Var = this.B0;
        if (tm0Var == null) {
            tm0Var = this.a0;
        }
        if (tm0Var == null) {
            return null;
        }
        rm0 c = tm0Var.c(lvaVar, null, false);
        c.q(this.b0);
        dt8.s(c, bm.M(23.0f), 6.0f);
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
        sv7.e().b(this, sv7.s4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        sv7.e().n(this, sv7.s4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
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
            if (!O(childAt) && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int absoluteGravity = Gravity.getAbsoluteGravity(layoutParams.gravity, getLayoutDirection()) & 7;
                if (absoluteGravity == 5) {
                    g = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        g = dt8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (dt8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (dt8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i5, g22, measuredWidth + i5, measuredHeight + g22);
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
        yua yuaVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) yuaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - bm.M(46.0f)) / 2) + rowTop;
        d0(yuaVar, bm.M(6.0f), M3, 0);
        iva ivaVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (ivaVar != null && ivaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float G = G(true);
        int[] iArr2 = this.K0;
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
                        iArr[i10] = e37.e(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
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
        if (f <= 0.0f && G <= 0.0f) {
            M2 = bm.M(18.0f);
        } else {
            M2 = ((int) (f + G)) + bm.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        bva bvaVar = this.c;
        if (bvaVar.e != max || bvaVar.f != max2) {
            bvaVar.e = max;
            bvaVar.f = max2;
            bvaVar.requestLayout();
        }
        d0(bvaVar, i16, rowTop, i16);
        bvaVar.getLayoutParams().height = rowHeight;
        iva ivaVar2 = this.d;
        if (ivaVar2 != null) {
            d0(ivaVar2, i16, rowTop, bm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        iva ivaVar3 = this.e;
        if (ivaVar3 != null) {
            d0(ivaVar3, i16, rowTop, bm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            iva ivaVar4 = this.e;
            if (ivaVar4 != null) {
                f3 = ivaVar4.getTargetPillWidth();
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
                d0(joVar2, bm.M(66.0f), i18 - bm.M(22.0f), M4);
                this.f.getLayoutParams().height = bm.M(22.0f);
                d0(this.h, bm.M(66.0f), bm.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = bm.M(18.0f);
            } else {
                d0(joVar2, bm.M(66.0f), rowTop, M4);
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
            d0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            d0(imageView, 0, M3, bm.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        fva fvaVar = this.n;
        if (fvaVar != null) {
            d0(fvaVar, i3, M3, bm.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, o06 o06Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        o06Var.a(this.H0);
    }

    public final void q() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Z(this.n, visibleFactor);
        fva fvaVar = this.n;
        if (fvaVar.c == eva.a) {
            f = 0.6f;
        } else {
            visibleFactor = fvaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float U1 = bm.U1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = bm.M(46.0f);
            U1 *= bm.U1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            fva fvaVar2 = this.n;
            fvaVar2.setPivotX(fvaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(bm.U1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            fva fvaVar3 = this.n;
            fvaVar3.setPivotX(fvaVar3.getWidth() / 2.0f);
            fva fvaVar4 = this.n;
            fvaVar4.setPivotY(fvaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(U1);
        this.n.setScaleY(U1);
    }

    public final void r() {
        float f;
        iva ivaVar;
        iva ivaVar2;
        float f2;
        iva ivaVar3;
        iva ivaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float U1 = bm.U1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        bva bvaVar = this.c;
        Z(bvaVar, this.M0 * f5);
        bvaVar.setScaleX(U1);
        bvaVar.setScaleY(U1);
        q();
        iva ivaVar5 = this.d;
        int i = 0;
        if (ivaVar5 != null) {
            ivaVar5.setTranslationX(-G(false));
            Z(this.d, f5);
            float U12 = bm.U1(0.7f, 1.0f, f5);
            this.d.setPivotX(ivaVar3.getWidth() - bm.M(19.0f));
            this.d.setPivotY(ivaVar4.getHeight() / 2.0f);
            this.d.setScaleX(U12);
            this.d.setScaleY(U12);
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
                if (childAt == this.F) {
                    if (this.G) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((nl9) ((zua) childAt)).setSearchCloseMorph(f2);
                    if (this.G) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        Z(childAt, f6);
                    }
                }
                Z(childAt, f5);
            }
            i2++;
        }
        iva ivaVar6 = this.e;
        if (ivaVar6 != null) {
            Z(ivaVar6, actionModeFactor);
            float U13 = bm.U1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(ivaVar.getWidth() - bm.M(19.0f));
            this.e.setPivotY(ivaVar2.getHeight() / 2.0f);
            this.e.setScaleX(U13);
            this.e.setScaleY(U13);
        }
        jo joVar = this.f;
        if (joVar != null) {
            Z(joVar, actionModeFactor);
            this.f.setTranslationX((-bm.M(16.0f)) * f3);
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            Z(joVar2, actionModeFactor);
            this.h.setTranslationX((-bm.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            Z(imageView, f);
            this.E.setScaleX(bm.U1(0.5f, 1.0f, f));
            this.E.setScaleY(bm.U1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Z(frameLayout, f4);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        yua yuaVar = this.b;
        if (((Drawable) yuaVar.b) != null) {
            yuaVar.setVisibility(0);
            yuaVar.setAlpha(1.0f);
            yuaVar.setScaleX(1.0f);
            yuaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            yuaVar.setVisibility(i);
            yuaVar.setAlpha(actionModeFactor);
            yuaVar.setScaleX(bm.U1(0.6f, 1.0f, actionModeFactor));
            yuaVar.setScaleY(bm.U1(0.6f, 1.0f, actionModeFactor));
        }
        yuaVar.invalidate();
        invalidate();
    }

    public final void s() {
        boolean z;
        if (this.s == null) {
            return;
        }
        p7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!P() || (searchListener != null && !searchListener.m())) && !K() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!N() || !this.N) {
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
        yua yuaVar = this.b;
        Drawable drawable = (Drawable) yuaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        rb4 rb4Var = (rb4) yuaVar.f;
        if (drawable != null && ((cva) yuaVar.h).N()) {
            yuaVar.c(mutate);
            yuaVar.c = (Drawable) yuaVar.b;
            rb4Var.c(0.0f);
            rb4Var.a(1.0f);
        } else {
            yuaVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(tm0 tm0Var) {
        this.d0 = tm0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(jm0 jm0Var) {
        this.c0 = jm0Var;
        if (jm0Var == null) {
            jm0Var = this.b0;
        }
        rm0 rm0Var = this.P;
        if (rm0Var != null) {
            rm0Var.q(jm0Var);
            this.Q.q(jm0Var);
            this.R.q(jm0Var);
            this.S.q(jm0Var);
        }
        rm0 rm0Var2 = this.T;
        if (rm0Var2 != null) {
            rm0Var2.q(jm0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        iva ivaVar = this.d;
        if (ivaVar != null) {
            ivaVar.setEnabled(z);
        }
        fva fvaVar = this.n;
        if (fvaVar != null) {
            fvaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(jm0 jm0Var) {
        this.z0 = jm0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        k55 k55Var = this.C0;
        if (k55Var != null) {
            k55Var.j(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(rmc rmcVar) {
        this.e0 = rmcVar;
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
        if (view != null && !(view instanceof zua)) {
            hi6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((nl9) ((zua) view2)).setSearchCloseMorph(0.0f);
            Z(this.F, 1.0f);
        }
        this.F = view;
        r();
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

    public void setSearchFilter(ql4 ql4Var) {
        F();
        this.J.add(ql4Var);
        S();
    }

    public void setSearchItem(jva jvaVar) {
        if (jvaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = jvaVar;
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
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        bva bvaVar = this.c;
        wva wvaVar = bvaVar.b;
        if (wvaVar != null && wvaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(bvaVar.d, charSequence)) {
            bvaVar.d = charSequence;
            wva wvaVar2 = bvaVar.c;
            if (wvaVar2 == null) {
                wvaVar2 = bvaVar.b();
                bvaVar.c = wvaVar2;
            }
            wva wvaVar3 = bvaVar.b;
            bvaVar.b = wvaVar2;
            bvaVar.c = wvaVar3;
            wvaVar2.animate().cancel();
            bvaVar.b.l(charSequence, false);
            bvaVar.b.setVisibility(0);
            bvaVar.b.setAlpha(0.0f);
            bvaVar.b.setTranslationY(bm.M(6.0f));
            ViewPropertyAnimator duration = bvaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            wvaVar3.animate().cancel();
            wvaVar3.animate().alpha(0.0f).translationY(-bm.M(6.0f)).setDuration(380L).setInterpolator(f73Var).withEndAction(new ava(wvaVar3, (byte) 0)).start();
            bvaVar.requestLayout();
        } else if (!TextUtils.equals(bvaVar.d, charSequence)) {
            bvaVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        bva bvaVar = this.c;
        int i = 0;
        bvaVar.c(0);
        wva[] wvaVarArr = bvaVar.a;
        wva wvaVar = wvaVarArr[1];
        if (wvaVar != null) {
            wvaVar.animate().cancel();
            wvaVarArr[1].setVisibility(8);
        }
        wvaVarArr[0].animate().cancel();
        wvaVarArr[0].setAlpha(1.0f);
        wvaVarArr[0].setTranslationY(0.0f);
        wvaVarArr[0].k(charSequence);
        wva wvaVar2 = wvaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        wvaVar2.setVisibility(i);
        bvaVar.requestLayout();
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

    @Override
    public void u(int i, float f, float f2, rb4 rb4Var) {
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

    @Override
    public final void updateColors() {
        X();
        this.c.g();
        this.b.d();
        iva ivaVar = this.d;
        if (ivaVar != null) {
            ivaVar.h();
        }
        iva ivaVar2 = this.e;
        if (ivaVar2 != null) {
            ivaVar2.h();
        }
        jo joVar = this.f;
        if (joVar != null) {
            joVar.setTextColor(this.s0);
        }
        fva fvaVar = this.n;
        if (fvaVar != null) {
            fvaVar.d();
        }
        jo joVar2 = this.h;
        if (joVar2 != null) {
            joVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            h0();
        }
        rm0 rm0Var = this.P;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.Q;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        rm0 rm0Var3 = this.T;
        if (rm0Var3 != null) {
            rm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ql4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public final void w(boolean z) {
        lva lvaVar = this.f0;
        if (lvaVar != null) {
            lvaVar.a(z);
        }
    }

    public final void x(boolean z) {
        boolean z2;
        f73 f73Var;
        long j;
        if (this.N) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    bm.w1(this.s);
                }
                iva ivaVar = this.d;
                if (ivaVar != null && ivaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    f73Var = f73.h;
                } else {
                    f73Var = f73.f;
                }
                on0 on0Var = this.h0;
                on0Var.c = f73Var;
                rb4 rb4Var = on0Var.h;
                if (rb4Var != null) {
                    rb4Var.c = f73Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                on0Var.d = j;
                if (rb4Var != null) {
                    rb4Var.d = j;
                }
                on0Var.a(false, N());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((ql4) arrayList.get(i)).h) {
                            searchListener.j((ql4) arrayList.get(i));
                        }
                        i++;
                    }
                }
                v();
                if (searchListener != null) {
                    searchListener.h();
                }
            }
        }
    }

    public final float y(RectF rectF) {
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
        iva ivaVar = this.d;
        float f6 = 0.0f;
        if (ivaVar != null && ivaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        iva ivaVar2 = this.e;
        if (ivaVar2 != null) {
            f2 = ivaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * bm.M(12.0f);
                float U1 = bm.U1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, rowHeight - U1, (width - f6) - M3, rowHeight + U1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = bm.U1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float U12 = bm.U1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - G(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (U12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float z = e37.z(1.0f, U12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - z;
            width2 = f13 + z;
            float f15 = M2 * U12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(bm.U1(max, getSearchPillLeft(), f8), bm.U1(f4, f11, f8), bm.U1(width2, getWidth() - M, f8), bm.U1(f5, f12, f8));
        return bm.U1(Math.min(1.0f, f10) * f3, 1.0f, f8);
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
                nl9 nl9Var = (nl9) ((zua) view);
                float M4 = bm.M(6.0f);
                rectF.set(M4, M4, nl9Var.getWidth() - M, nl9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(bm.U1(rectF.left, f, actionModeFactor), bm.U1(rectF.top, rowHeight - M3, actionModeFactor), bm.U1(rectF.right, width, actionModeFactor), bm.U1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void E(float f, int i) {
    }
}
