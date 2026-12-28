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
public class mta extends FrameLayout implements kc4, uv7, tie, s87, d16 {
    public boolean A0;
    public boolean B0;
    public an0 C0;
    public boolean D0;
    public kn0 E0;
    public a75 F0;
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
    public tta N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public in0 S;
    public int S0;
    public in0 T;
    public in0 U;
    public in0 V;
    public in0 W;
    public final wie a;
    public boolean a0;
    public final ita b;
    public final sn b0;
    public final lta c;
    public float c0;
    public sta d;
    public kn0 d0;
    public sta e;
    public nn0 e0;
    public vo f;
    public an0 f0;
    public kn0 g0;
    public vo h;
    public v7f h0;
    public vta i0;
    public r7 j0;
    public final fo0 k0;
    public final fo0 l0;
    public final fo0 m0;
    public pta n;
    public c6 n0;
    public boolean o0;
    public int p0;
    public boolean q0;
    public FrameLayout r;
    public boolean r0;
    public l7 s;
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

    public mta(Context context, wie wieVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        h63 h63Var = h63.h;
        this.b0 = new sn(this, 0L, 380L, h63Var);
        this.c0 = -1.0f;
        this.k0 = new fo0(0, this, h63Var, 380L, false);
        this.l0 = new fo0(1, this, h63Var, 380L, false);
        this.m0 = new fo0(2, this, h63Var, 250L, false);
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
        this.a = wieVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        lta ltaVar = new lta(this, context);
        this.c = ltaVar;
        addView(ltaVar, nqh.e(-1, -2, 51));
        ita itaVar = new ita(this, context);
        this.b = itaVar;
        itaVar.setVisibility(8);
        itaVar.setContentDescription(ki6.M0(2131754874, null));
        itaVar.setOnClickListener(new hta(this, (byte) 0));
        addView(itaVar, nqh.e(46, 46, 51));
    }

    public static float I(float f, float f2, float f3, int i) {
        return (((i / 2.0f) - f2) * f3) + f + f2;
    }

    public static void b0(View view, float f) {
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
            return nm.m;
        }
        return 0;
    }

    public n7 getSearchListener() {
        tta ttaVar = this.N;
        if (ttaVar != null) {
            return ttaVar.getSearchListener();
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
        return nm.M(f);
    }

    public float getTitlePillLeft() {
        return J(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return K(this.c.a[0]);
    }

    public static float p(mta mtaVar) {
        return mtaVar.getTitlePillLeft();
    }

    public static float q(mta mtaVar) {
        return mtaVar.getTitlePillRight();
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
        marginLayoutParams.rightMargin = nm.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.J && actionModeFactor > 0.0f) {
            int M2 = nm.M(6.0f);
            float M3 = nm.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.I;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                rk9 rk9Var = (rk9) ((jta) view);
                float M4 = nm.M(6.0f);
                rectF.set(M4, M4, rk9Var.getWidth() - M, rk9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(nm.V1(rectF.left, f, actionModeFactor), nm.V1(rectF.top, rowHeight - M3, actionModeFactor), nm.V1(rectF.right, width, actionModeFactor), nm.V1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final sta B() {
        if (this.e == null) {
            sta staVar = new sta(getContext(), this, true);
            this.e = staVar;
            View view = this.b;
            addView(staVar, indexOfChild(view), nqh.e(-2, -2, 53));
            vo voVar = new vo(getContext(), true, true, true);
            this.f = voVar;
            voVar.setTextSize(nm.M(18.0f));
            this.f.setTypeface(nm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, h63.h);
            addView(this.f, indexOfChild(view), nqh.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        kn0 kn0Var = this.g0;
        if (kn0Var == null) {
            kn0Var = this.d0;
        }
        if (kn0Var == null) {
            return;
        }
        an0 an0Var = this.f0;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        in0 in0Var = null;
        in0 c = kn0Var.c(this, null, false);
        c.q(an0Var);
        vs8.s(c, nm.M(23.0f), 6.0f);
        this.S = c;
        in0 c2 = kn0Var.c(this, null, false);
        c2.q(an0Var);
        vs8.s(c2, nm.M(23.0f), 6.0f);
        this.T = c2;
        in0 c3 = kn0Var.c(this, null, false);
        c3.q(an0Var);
        vs8.s(c3, nm.M(23.0f), 6.0f);
        this.U = c3;
        in0 c4 = kn0Var.c(this, null, false);
        c4.q(an0Var);
        vs8.s(c4, nm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            in0Var = kn0Var.c(this, null, false);
            in0Var.q(an0Var);
            vs8.s(in0Var, nm.M(23.0f), 6.0f);
        }
        this.W = in0Var;
        this.c0 = nm.M(23.0f);
        invalidate();
    }

    public final pta D(int i, String str, ota otaVar, nta ntaVar) {
        mta mtaVar;
        if (this.n == null) {
            Context context = getContext();
            if (otaVar == null) {
                otaVar = (ota) kfg.h.a();
            }
            ota otaVar2 = otaVar;
            if (ntaVar == null) {
                ntaVar = (nta) kfg.i.a();
            }
            mtaVar = this;
            pta ptaVar = new pta(context, mtaVar, i, str, otaVar2, ntaVar);
            mtaVar.n = ptaVar;
            mtaVar.addView(ptaVar, mtaVar.indexOfChild(mtaVar.b), nqh.e(-2, 46, 53));
            mtaVar.t();
        } else {
            mtaVar = this;
        }
        return mtaVar.n;
    }

    public final sta E() {
        if (this.d == null) {
            sta staVar = new sta(getContext(), this, false);
            this.d = staVar;
            addView(staVar, indexOfChild(this.b), nqh.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), nqh.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, nqh.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, nqh.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, nm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, nqh.o(-2, -1));
        l7 l7Var = new l7((byte) 7, context, this);
        this.s = l7Var;
        l7Var.setTextSize(1, 17.0f);
        this.s.setSingleLine(true);
        this.s.setBackground(null);
        this.s.setPadding(0, 0, 0, 0);
        this.s.setGravity(19);
        l7 l7Var2 = this.s;
        l7Var2.setInputType(l7Var2.getInputType() | 524288);
        this.s.setImeOptions(33554435);
        this.s.setTextIsSelectable(false);
        this.s.setCursorSize(nm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new s6(this, (byte) 27));
        this.s.addTextChangedListener(new h25(this, (byte) 23));
        this.y.addView(this.s, nqh.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231278);
        this.w.setContentDescription(ki6.M0(2131752022, null));
        this.w.setOnClickListener(new hta(this, (byte) 1));
        this.r.addView(this.w, nqh.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(2131231278);
        this.H.setContentDescription(ki6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new hta(this, (byte) 2));
        addView(this.H, nqh.e(46, 46, 53));
        j0();
        u();
        G(2, this.m0.e, 0.0f, null);
    }

    public void G(int i, float f, float f2, lc4 lc4Var) {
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

    public final float H(boolean z) {
        float actionModeFactor;
        pta ptaVar = this.n;
        if (ptaVar != null) {
            if (ptaVar.getVisibility() != 8 || !z) {
                pta ptaVar2 = this.n;
                if (z) {
                    actionModeFactor = ptaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * ptaVar2.getVisibleFactor();
                }
                return (nm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float J(hua huaVar) {
        lta ltaVar;
        float width;
        float x = this.c.getX();
        if (huaVar != null) {
            width = huaVar.getTextStartX();
        } else {
            width = ltaVar.getWidth() / 2.0f;
        }
        return (x + width) - nm.M(18.0f);
    }

    public final float K(hua huaVar) {
        lta ltaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (huaVar != null) {
            width = huaVar.getTextStartX();
        } else {
            width = ltaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (huaVar != null) {
            i = huaVar.getSideDrawablesSize() + huaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + nm.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((km4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        sta staVar = this.e;
        if (staVar != null && this.R) {
            this.R = false;
            staVar.f();
            this.l0.a(false, O());
            t();
            this.b.b(false, O());
            yv7.e().k(yv7.A4, new Object[0]);
        }
    }

    public final boolean N() {
        if (this.e != null && this.R) {
            return true;
        }
        return false;
    }

    public final boolean O() {
        if (this.q0 && this.r0) {
            return true;
        }
        return false;
    }

    public final boolean P(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.H) {
            return false;
        }
        return true;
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
        nm.x1(this.s);
        n7 searchListener = getSearchListener();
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
        q7 q7Var;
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
            if (!arrayList.contains(((q7) this.L.getChildAt(childCount)).getFilter())) {
                this.L.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            km4 km4Var = (km4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.L.getChildCount()) {
                    q7Var = (q7) this.L.getChildAt(i2);
                    if (q7Var.getFilter() == km4Var) {
                        break;
                    }
                    i2++;
                } else {
                    q7Var = null;
                    break;
                }
            }
            if (q7Var == null) {
                km4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(km4Var);
                q7Var2.setOnClickListener(new zx8(this, q7Var2, (byte) 15));
                this.L.addView(q7Var2, i, nqh.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.L.getChildCount(); i3++) {
            q7 q7Var3 = (q7) this.L.getChildAt(i3);
            if (i3 == this.L.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            q7Var3.setExpanded(z);
        }
        u();
    }

    public final void U(tta ttaVar, r7 r7Var) {
        vta menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.U(null, null);
        } else if (menuOverlay.f(ttaVar) && menuOverlay.L) {
            menuOverlay.a(true);
        } else {
            r7Var.z();
            o7 o7Var = r7Var.U;
            if (o7Var != null) {
                o7Var.O();
            }
            r7Var.A0 = menuOverlay;
            r7Var.B0 = ttaVar;
            r7Var.a0 = false;
            menuOverlay.h(this, ttaVar, r7Var.getPopupLayout());
        }
    }

    public final boolean V(boolean z, boolean z2) {
        n7 searchListener;
        boolean z3;
        boolean z4;
        h63 h63Var;
        long j;
        sta staVar;
        boolean z5 = false;
        if (this.N == null || this.Q || this.R || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.I != null && ((staVar = this.d) == null || staVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.Q = true;
        w();
        sta staVar2 = this.d;
        if (staVar2 != null) {
            staVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.P;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.P = null;
        this.s.requestFocus();
        if (z) {
            nm.J3(this.s);
        }
        sta staVar3 = this.d;
        if (staVar3 != null && staVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            h63Var = h63.h;
        } else {
            h63Var = h63.f;
        }
        fo0 fo0Var = this.k0;
        fo0Var.c = h63Var;
        lc4 lc4Var = fo0Var.h;
        if (lc4Var != null) {
            lc4Var.c = h63Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        fo0Var.d = j;
        if (lc4Var != null) {
            lc4Var.d = j;
        }
        if (z2 && O()) {
            z5 = true;
        }
        fo0Var.a(true, z5);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            km4 km4Var = (km4) arrayList.get(size);
            if (km4Var.h) {
                X(km4Var);
                return;
            }
        }
    }

    public final void X(km4 km4Var) {
        if (km4Var.h && this.M.remove(km4Var)) {
            T();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(km4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        wie wieVar = this.a;
        if (!z) {
            this.s0 = aje.u0(aje.A6, wieVar);
        }
        if (!this.z0) {
            this.t0 = aje.u0(aje.s6, wieVar);
        }
        if (!this.A0) {
            this.u0 = aje.u0(aje.A6, wieVar);
        }
        this.v0 = aje.u0(aje.A6, wieVar);
        if (!this.B0) {
            this.w0 = aje.u0(aje.c6, wieVar);
        }
        this.x0 = aje.u0(aje.c6, wieVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = ki6.E(i, ' ');
        B();
        vo voVar = this.f;
        if (z && O() && this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        voVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(vta vtaVar, r7 r7Var) {
        this.i0 = vtaVar;
        this.j0 = r7Var;
        invalidate();
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = nm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = nm.M(23.0f);
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
        float rowHeight2 = (getRowHeight() / 2.0f) + getRowTop();
        rectF.set(width - M2, rowHeight2 - M2, width + M2, rowHeight2 + M2);
        return false;
    }

    public final void c0(float f, int i, int i2) {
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
    public final boolean d() {
        return false;
    }

    public final void d0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.w4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        vta vtaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        pta ptaVar;
        this.q0 = this.r0;
        int M = nm.M(6.0f);
        float f6 = 2.0f;
        if (this.S != null) {
            ita itaVar = this.b;
            if (itaVar.getVisibility() == 0 && itaVar.getAlpha() > 0.0f) {
                float width = (itaVar.getWidth() / 2.0f) + itaVar.getX();
                float height = (itaVar.getHeight() / 2.0f) + itaVar.getY();
                float scaleX = itaVar.getScaleX() * (itaVar.getWidth() / 2.0f);
                float scaleY = itaVar.getScaleY() * (itaVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (itaVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (ptaVar = this.n) != null && ptaVar.c == ota.a && ptaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        lta ltaVar = this.c;
        Runnable runnable = ltaVar.h;
        int[] iArr = ltaVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b0.e(z);
        if (this.W != null) {
            if (ltaVar.getVisibility() == 0) {
                f3 = ltaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                hua huaVar = ltaVar.a[i];
                if (huaVar != null && huaVar.getVisibility() == 0) {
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
                    float alpha = huaVar.getAlpha();
                    if (i == 0) {
                        f5 = e;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (J(huaVar) * f10) + f8;
                        f9 = (K(huaVar) * f10) + f9;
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
                in0 in0Var = this.W;
                vta vtaVar2 = this.i0;
                if (vtaVar2 != null && this.j0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && vtaVar2 != null && vtaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                in0Var.setAlpha(i2);
                this.W.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.T != null) {
            RectF rectF2 = this.H0;
            float z4 = z(rectF2);
            r7 r7Var = this.j0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z3 = true;
            }
            if (z4 > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.c0) > 0.5f) {
                    this.c0 = height2;
                    this.T.s(height2);
                }
                this.T.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                in0 in0Var2 = this.T;
                int i3 = (int) (z4 * f * this.J0);
                if (z3 && (vtaVar = this.i0) != null && vtaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                in0Var2.setAlpha(i3);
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
        r7 r7Var;
        if (view != this.d || (r7Var = this.j0) == null || r7Var.getParent() != this.d) {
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
    public final void e(b16 b16Var) {
        pta ptaVar;
        if (this.S != null) {
            ita itaVar = this.b;
            if (itaVar.getVisibility() == 0 && itaVar.getAlpha() > 0.0f) {
                r(itaVar, b16Var);
            }
        }
        if (this.U != null && (ptaVar = this.n) != null && ptaVar.c == ota.a && ptaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, b16Var);
        }
        in0 in0Var = this.T;
        RectF rectF = this.L0;
        if (in0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b16Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b16Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof in0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((in0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                b16Var.a(this.K0);
            }
        }
    }

    public final void e0(int i, boolean z) {
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g(r7 r7Var) {
        if (r7Var == null) {
            return true;
        }
        return false;
    }

    public final void g0(int i, Runnable runnable) {
        lta ltaVar = this.c;
        ltaVar.h = runnable;
        invalidate();
        if (ltaVar.n == i && ltaVar.r[0] == i) {
            return;
        }
        ltaVar.n = i;
        ltaVar.a(0);
        ltaVar.requestLayout();
    }

    public c6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public sta getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public vo getActionModeTitle() {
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
        an0 an0Var = this.f0;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        if (an0Var != null) {
            return an0Var.l();
        }
        return 0;
    }

    @Override
    public an0 getButtonsGlassColorProvider() {
        an0 an0Var = this.f0;
        if (an0Var != null) {
            return an0Var;
        }
        return this.e0;
    }

    public pta getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public sta getMenu() {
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
    public an0 getMenuGlassColorProvider() {
        an0 an0Var = this.C0;
        if (an0Var != null) {
            return an0Var;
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

    public vta getMenuOverlay() {
        v7f v7fVar = this.h0;
        if (v7fVar != null) {
            return (vta) v7fVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override
    public wie getMenuResourcesProvider() {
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
        hua huaVar;
        if (this.i0 != null && this.j0 == null && (huaVar = this.c.a[0]) != null) {
            return huaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override
    public vta getOpenMenuOverlay() {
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

    public hua getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        hua huaVar = this.c.a[0];
        if (huaVar != null) {
            charSequence = huaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        lta ltaVar = this.c;
        ltaVar.c(0);
        return ltaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public hua getTitleTextView() {
        return this.c.a[0];
    }

    public hua getTitleTextView2() {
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
            sta staVar = this.d;
            if (staVar != null) {
                staVar.f();
            }
            l7 l7Var = this.s;
            if (l7Var != null && this.Q) {
                nm.x1(l7Var);
            }
            this.l0.a(true, O());
            t();
            this.b.b(true, O());
            yv7.e().k(yv7.A4, new Object[0]);
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        in0 in0Var2 = this.W;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        invalidate();
        vta vtaVar = this.i0;
        if (vtaVar != null) {
            vtaVar.invalidate();
        }
    }

    @Override
    public final float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    public final void j0() {
        l7 l7Var = this.s;
        int i = aje.A6;
        wie wieVar = this.a;
        l7Var.setTextColor(aje.u0(i, wieVar));
        this.x.setTextColor(aje.u0(i, wieVar));
        this.s.setHintTextColor(aje.u0(aje.B6, wieVar));
        this.s.setCursorColor(aje.u0(i, wieVar));
        this.s.setHighlightColor(aje.u0(aje.fg, wieVar));
        this.s.setHandlesColor(aje.u0(aje.gg, wieVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(aje.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(aje.d0(this.w0, 1, -1));
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(r7 r7Var) {
        if (r7Var == null && this.W == null) {
            return false;
        }
        return true;
    }

    @Override
    public final in0 m(vta vtaVar) {
        kn0 kn0Var = this.E0;
        if (kn0Var == null) {
            kn0Var = this.d0;
        }
        if (kn0Var == null) {
            return null;
        }
        in0 c = kn0Var.c(vtaVar, null, false);
        c.q(this.e0);
        vs8.s(c, nm.M(23.0f), 6.0f);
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
        yv7.e().b(this, yv7.w4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        yv7.e().n(this, yv7.w4);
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
            if (!P(childAt) && childAt.getVisibility() != 8) {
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
                        h = vs8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (vs8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (vs8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        ita itaVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) itaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - nm.M(46.0f)) / 2) + rowTop;
        f0(itaVar, nm.M(6.0f), M3, 0);
        sta staVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (staVar != null && staVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float H = H(true);
        int[] iArr2 = this.N0;
        iArr2[1] = 0;
        iArr2[0] = 0;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            int[] iArr3 = iArr2;
            View childAt = getChildAt(i15);
            if (!P(childAt)) {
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
                        iArr[i10] = ss6.e(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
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
            M = nm.M(64.0f);
        } else {
            M = nm.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && H <= 0.0f) {
            M2 = nm.M(18.0f);
        } else {
            M2 = ((int) (f + H)) + nm.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        lta ltaVar = this.c;
        if (ltaVar.e != max || ltaVar.f != max2) {
            ltaVar.e = max;
            ltaVar.f = max2;
            ltaVar.requestLayout();
        }
        f0(ltaVar, i16, rowTop, i16);
        ltaVar.getLayoutParams().height = rowHeight;
        sta staVar2 = this.d;
        if (staVar2 != null) {
            f0(staVar2, i16, rowTop, nm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        sta staVar3 = this.e;
        if (staVar3 != null) {
            f0(staVar3, i16, rowTop, nm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            sta staVar4 = this.e;
            if (staVar4 != null) {
                f3 = staVar4.getTargetPillWidth();
            }
            int M4 = nm.M(18.0f) + ((int) f3);
            vo voVar = this.h;
            if (voVar != null && voVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            vo voVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                f0(voVar2, nm.M(66.0f), i18 - nm.M(22.0f), M4);
                this.f.getLayoutParams().height = nm.M(22.0f);
                f0(this.h, nm.M(66.0f), nm.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = nm.M(18.0f);
            } else {
                f0(voVar2, nm.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = nm.M(6.0f);
            if (this.J) {
                i4 = nm.M(52.0f);
            } else {
                i4 = 0;
            }
            f0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            f0(imageView, 0, M3, nm.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        pta ptaVar = this.n;
        if (ptaVar != null) {
            f0(ptaVar, i3, M3, nm.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, b16 b16Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        b16Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        b0(this.n, visibleFactor);
        pta ptaVar = this.n;
        if (ptaVar.c == ota.a) {
            f = 0.6f;
        } else {
            visibleFactor = ptaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = nm.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            int M = nm.M(46.0f);
            V1 *= nm.V1(1.0f, Math.min(1.0f, this.R0 / M), this.Q0);
            pta ptaVar2 = this.n;
            ptaVar2.setPivotX(ptaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(nm.V1(0.0f, this.S0 - ((getRowHeight() - M) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            pta ptaVar3 = this.n;
            ptaVar3.setPivotX(ptaVar3.getWidth() / 2.0f);
            pta ptaVar4 = this.n;
            ptaVar4.setPivotY(ptaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(c6 c6Var) {
        this.n0 = c6Var;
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
        ita itaVar = this.b;
        Drawable drawable = (Drawable) itaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        lc4 lc4Var = (lc4) itaVar.f;
        if (drawable != null && ((mta) itaVar.h).O()) {
            itaVar.c(mutate);
            itaVar.c = (Drawable) itaVar.b;
            lc4Var.c(0.0f);
            lc4Var.a(1.0f);
        } else {
            itaVar.c(mutate);
        }
        if (!z) {
            t();
            requestLayout();
        }
    }

    public void setButtonsGlass(kn0 kn0Var) {
        this.g0 = kn0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(an0 an0Var) {
        this.f0 = an0Var;
        if (an0Var == null) {
            an0Var = this.e0;
        }
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.q(an0Var);
            this.T.q(an0Var);
            this.U.q(an0Var);
            this.V.q(an0Var);
        }
        in0 in0Var2 = this.W;
        if (in0Var2 != null) {
            in0Var2.q(an0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        sta staVar = this.d;
        if (staVar != null) {
            staVar.setEnabled(z);
        }
        pta ptaVar = this.n;
        if (ptaVar != null) {
            ptaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(an0 an0Var) {
        this.C0 = an0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = this.F0;
        if (a75Var != null) {
            a75Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(v7f v7fVar) {
        this.h0 = v7fVar;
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
        if (view != null && !(view instanceof jta)) {
            ji6.l("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((rk9) ((jta) view2)).setSearchCloseMorph(0.0f);
            b0(this.I, 1.0f);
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
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.P = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(km4 km4Var) {
        F();
        this.M.add(km4Var);
        T();
    }

    public void setSearchItem(tta ttaVar) {
        if (ttaVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = ttaVar;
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
        if (!O()) {
            setSubtitle(charSequence);
            return;
        }
        lta ltaVar = this.c;
        hua huaVar = ltaVar.b;
        if (huaVar != null && huaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(ltaVar.d, charSequence)) {
            ltaVar.d = charSequence;
            hua huaVar2 = ltaVar.c;
            if (huaVar2 == null) {
                huaVar2 = ltaVar.b();
                ltaVar.c = huaVar2;
            }
            hua huaVar3 = ltaVar.b;
            ltaVar.b = huaVar2;
            ltaVar.c = huaVar3;
            huaVar2.animate().cancel();
            ltaVar.b.l(charSequence, false);
            ltaVar.b.setVisibility(0);
            ltaVar.b.setAlpha(0.0f);
            ltaVar.b.setTranslationY(nm.M(6.0f));
            ViewPropertyAnimator duration = ltaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            huaVar3.animate().cancel();
            huaVar3.animate().alpha(0.0f).translationY(-nm.M(6.0f)).setDuration(380L).setInterpolator(h63Var).withEndAction(new kta(huaVar3, (byte) 0)).start();
            ltaVar.requestLayout();
        } else if (!TextUtils.equals(ltaVar.d, charSequence)) {
            ltaVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        lta ltaVar = this.c;
        int i = 0;
        ltaVar.c(0);
        hua[] huaVarArr = ltaVar.a;
        hua huaVar = huaVarArr[1];
        if (huaVar != null) {
            huaVar.animate().cancel();
            huaVarArr[1].setVisibility(8);
        }
        huaVarArr[0].animate().cancel();
        huaVarArr[0].setAlpha(1.0f);
        huaVarArr[0].setTranslationY(0.0f);
        huaVarArr[0].k(charSequence);
        hua huaVar2 = huaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        huaVar2.setVisibility(i);
        ltaVar.requestLayout();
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
        sta staVar;
        sta staVar2;
        float f2;
        sta staVar3;
        sta staVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float V1 = nm.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        lta ltaVar = this.c;
        b0(ltaVar, this.P0 * f5);
        ltaVar.setScaleX(V1);
        ltaVar.setScaleY(V1);
        s();
        sta staVar5 = this.d;
        int i = 0;
        if (staVar5 != null) {
            staVar5.setTranslationX(-H(false));
            b0(this.d, f5);
            float V12 = nm.V1(0.7f, 1.0f, f5);
            this.d.setPivotX(staVar3.getWidth() - nm.M(19.0f));
            this.d.setPivotY(staVar4.getHeight() / 2.0f);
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
            if (!P(childAt) && childAt.getVisibility() != 8) {
                if (childAt == this.I) {
                    if (this.J) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((rk9) ((jta) childAt)).setSearchCloseMorph(f2);
                    if (this.J) {
                        if (f2 < 1.0f) {
                            f6 = 1.0f;
                        }
                        b0(childAt, f6);
                    }
                }
                b0(childAt, f5);
            }
            i2++;
        }
        sta staVar6 = this.e;
        if (staVar6 != null) {
            b0(staVar6, actionModeFactor);
            float V13 = nm.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(staVar.getWidth() - nm.M(19.0f));
            this.e.setPivotY(staVar2.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        vo voVar = this.f;
        if (voVar != null) {
            b0(voVar, actionModeFactor);
            this.f.setTranslationX((-nm.M(16.0f)) * f3);
        }
        vo voVar2 = this.h;
        if (voVar2 != null) {
            b0(voVar2, actionModeFactor);
            this.h.setTranslationX((-nm.M(16.0f)) * f3);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            if (this.J) {
                f = f4;
            } else {
                f = 0.0f;
            }
            b0(imageView, f);
            this.H.setScaleX(nm.V1(0.5f, 1.0f, f));
            this.H.setScaleY(nm.V1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            b0(frameLayout, f4);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        ita itaVar = this.b;
        if (((Drawable) itaVar.b) != null) {
            itaVar.setVisibility(0);
            itaVar.setAlpha(1.0f);
            itaVar.setScaleX(1.0f);
            itaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            itaVar.setVisibility(i);
            itaVar.setAlpha(actionModeFactor);
            itaVar.setScaleX(nm.V1(0.6f, 1.0f, actionModeFactor));
            itaVar.setScaleY(nm.V1(0.6f, 1.0f, actionModeFactor));
        }
        itaVar.invalidate();
        invalidate();
    }

    public final void u() {
        boolean z;
        if (this.s == null) {
            return;
        }
        n7 searchListener = getSearchListener();
        boolean z2 = true;
        if (this.s.length() <= 0 && ((!Q() || (searchListener != null && !searchListener.m())) && !L() && (searchListener == null || !searchListener.d()))) {
            z = false;
        } else {
            z = true;
        }
        if (!O() || !this.Q) {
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
        sta staVar = this.d;
        if (staVar != null) {
            staVar.h();
        }
        sta staVar2 = this.e;
        if (staVar2 != null) {
            staVar2.h();
        }
        vo voVar = this.f;
        if (voVar != null) {
            voVar.setTextColor(this.v0);
        }
        pta ptaVar = this.n;
        if (ptaVar != null) {
            ptaVar.d();
        }
        vo voVar2 = this.h;
        if (voVar2 != null) {
            voVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            j0();
        }
        in0 in0Var = this.S;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.T;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        in0 in0Var3 = this.W;
        if (in0Var3 != null) {
            in0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        n7 searchListener = getSearchListener();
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
            if (((km4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        vta vtaVar = this.i0;
        if (vtaVar != null) {
            vtaVar.a(z);
        }
    }

    public final void y(boolean z) {
        boolean z2;
        h63 h63Var;
        long j;
        if (this.Q) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    nm.x1(this.s);
                }
                sta staVar = this.d;
                if (staVar != null && staVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    h63Var = h63.h;
                } else {
                    h63Var = h63.f;
                }
                fo0 fo0Var = this.k0;
                fo0Var.c = h63Var;
                lc4 lc4Var = fo0Var.h;
                if (lc4Var != null) {
                    lc4Var.c = h63Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                fo0Var.d = j;
                if (lc4Var != null) {
                    lc4Var.d = j;
                }
                fo0Var.a(false, O());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((km4) arrayList.get(i)).h) {
                            searchListener.j((km4) arrayList.get(i));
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
        int M = nm.M(6.0f);
        float M2 = nm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        sta staVar = this.d;
        float f6 = 0.0f;
        if (staVar != null && staVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        sta staVar2 = this.e;
        if (staVar2 != null) {
            f2 = staVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * nm.M(12.0f);
                float V1 = nm.V1(0.85f, 1.0f, f7) * M2;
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
            f = nm.V1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float V12 = nm.V1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - H(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float d = g59.d(1.0f, V12, M2, (width2 - max) / 2.0f);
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
        rectF.set(nm.V1(max, getSearchPillLeft(), f8), nm.V1(f4, f11, f8), nm.V1(width2, getWidth() - M, f8), nm.V1(f5, f12, f8));
        return nm.V1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
