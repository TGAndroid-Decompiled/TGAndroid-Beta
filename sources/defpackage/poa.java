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
public class poa extends FrameLayout implements ka4, ss7, tue, y57, tx5 {
    public boolean A0;
    public boolean B0;
    public um0 C0;
    public boolean D0;
    public en0 E0;
    public h45 F0;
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
    public woa N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public cn0 S;
    public int S0;
    public cn0 T;
    public cn0 U;
    public cn0 V;
    public cn0 W;
    public final wue a;
    public boolean a0;
    public final moa b;
    public final un b0;
    public final ooa c;
    public float c0;
    public voa d;
    public en0 d0;
    public voa e;
    public hn0 e0;
    public xo f;
    public um0 f0;
    public en0 g0;
    public xo h;
    public qjf h0;
    public yoa i0;
    public t7 j0;
    public final zn0 k0;
    public final zn0 l0;
    public final zn0 m0;
    public soa n;
    public e6 n0;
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

    public poa(Context context, wue wueVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        t43 t43Var = t43.h;
        this.b0 = new un(this, 0L, 380L, t43Var);
        this.c0 = -1.0f;
        this.k0 = new zn0(0, this, t43Var, 380L, false);
        this.l0 = new zn0(1, this, t43Var, 380L, false);
        this.m0 = new zn0(2, this, t43Var, 250L, false);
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
        this.a = wueVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        ooa ooaVar = new ooa(this, context);
        this.c = ooaVar;
        addView(ooaVar, g2i.e(-1, -2, 51));
        moa moaVar = new moa(this, context);
        this.b = moaVar;
        moaVar.setVisibility(8);
        moaVar.setContentDescription(rf6.M0(2131754874, null));
        moaVar.setOnClickListener(new koa(this, (byte) 0));
        addView(moaVar, g2i.e(46, 46, 51));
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

    public static void e0(View view, int i, int i2, int i3) {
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
            return pm.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        woa woaVar = this.N;
        if (woaVar != null) {
            return woaVar.getSearchListener();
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
        return pm.M(f);
    }

    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float p(poa poaVar) {
        return poaVar.getTitlePillLeft();
    }

    public static float q(poa poaVar) {
        return poaVar.getTitlePillRight();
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
        marginLayoutParams.rightMargin = pm.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.J && actionModeFactor > 0.0f) {
            int M2 = pm.M(6.0f);
            float M3 = pm.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.I;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                xg9 xg9Var = (xg9) view;
                float M4 = pm.M(6.0f);
                rectF.set(M4, M4, xg9Var.getWidth() - M, xg9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(pm.V1(rectF.left, f, actionModeFactor), pm.V1(rectF.top, rowHeight - M3, actionModeFactor), pm.V1(rectF.right, width, actionModeFactor), pm.V1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final voa B() {
        if (this.e == null) {
            voa voaVar = new voa(getContext(), this, true);
            this.e = voaVar;
            View view = this.b;
            addView(voaVar, indexOfChild(view), g2i.e(-2, -2, 53));
            xo xoVar = new xo(getContext(), true, true, true);
            this.f = xoVar;
            xoVar.setTextSize(pm.M(18.0f));
            this.f.setTypeface(pm.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, t43.h);
            addView(this.f, indexOfChild(view), g2i.e(-1, -2, 51));
            t();
        }
        return this.e;
    }

    public final void C() {
        en0 en0Var = this.g0;
        if (en0Var == null) {
            en0Var = this.d0;
        }
        if (en0Var == null) {
            return;
        }
        um0 um0Var = this.f0;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        cn0 cn0Var = null;
        cn0 c = en0Var.c(this, null, false);
        c.q(um0Var);
        qp8.s(c, pm.M(23.0f), 6.0f);
        this.S = c;
        cn0 c2 = en0Var.c(this, null, false);
        c2.q(um0Var);
        qp8.s(c2, pm.M(23.0f), 6.0f);
        this.T = c2;
        cn0 c3 = en0Var.c(this, null, false);
        c3.q(um0Var);
        qp8.s(c3, pm.M(23.0f), 6.0f);
        this.U = c3;
        cn0 c4 = en0Var.c(this, null, false);
        c4.q(um0Var);
        qp8.s(c4, pm.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            cn0Var = en0Var.c(this, null, false);
            cn0Var.q(um0Var);
            qp8.s(cn0Var, pm.M(23.0f), 6.0f);
        }
        this.W = cn0Var;
        this.c0 = pm.M(23.0f);
        invalidate();
    }

    public final soa D(int i, String str, roa roaVar, qoa qoaVar) {
        poa poaVar;
        if (this.n == null) {
            Context context = getContext();
            if (roaVar == null) {
                roaVar = (roa) vqg.h.a();
            }
            roa roaVar2 = roaVar;
            if (qoaVar == null) {
                qoaVar = (qoa) vqg.i.a();
            }
            poaVar = this;
            soa soaVar = new soa(context, poaVar, i, str, roaVar2, qoaVar);
            poaVar.n = soaVar;
            poaVar.addView(soaVar, poaVar.indexOfChild(poaVar.b), g2i.e(-2, 46, 53));
            poaVar.t();
        } else {
            poaVar = this;
        }
        return poaVar.n;
    }

    public final voa E() {
        if (this.d == null) {
            voa voaVar = new voa(getContext(), this, false);
            this.d = voaVar;
            addView(voaVar, indexOfChild(this.b), g2i.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), g2i.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, g2i.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, g2i.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, pm.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, g2i.o(-2, -1));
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
        this.s.setCursorSize(pm.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new u6(this, (byte) 27));
        this.s.addTextChangedListener(new ez4(this, (byte) 28));
        this.y.addView(this.s, g2i.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231278);
        this.w.setContentDescription(rf6.M0(2131752022, null));
        this.w.setOnClickListener(new koa(this, (byte) 1));
        this.r.addView(this.w, g2i.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(2131231278);
        this.H.setContentDescription(rf6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new koa(this, (byte) 2));
        addView(this.H, g2i.e(46, 46, 53));
        i0();
        u();
        Q(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        soa soaVar = this.n;
        if (soaVar != null) {
            if (soaVar.getVisibility() != 8 || !z) {
                soa soaVar2 = this.n;
                if (z) {
                    actionModeFactor = soaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * soaVar2.getVisibleFactor();
                }
                return (pm.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float I(kpa kpaVar) {
        ooa ooaVar;
        float width;
        float x = this.c.getX();
        if (kpaVar != null) {
            width = kpaVar.getTextStartX();
        } else {
            width = ooaVar.getWidth() / 2.0f;
        }
        return (x + width) - pm.M(18.0f);
    }

    public final float J(kpa kpaVar) {
        ooa ooaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (kpaVar != null) {
            width = kpaVar.getTextStartX();
        } else {
            width = ooaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (kpaVar != null) {
            i = kpaVar.getSideDrawablesSize() + kpaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + pm.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((yj4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        voa voaVar = this.e;
        if (voaVar != null && this.R) {
            this.R = false;
            voaVar.f();
            this.l0.a(false, N());
            t();
            this.b.b(false, N());
            ws7.e().k(ws7.A4, new Object[0]);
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

    public final boolean P() {
        TextView textView = this.x;
        if (textView != null && textView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public void Q(int i, float f, float f2, la4 la4Var) {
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
        pm.x1(this.s);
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
            yj4 yj4Var = (yj4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.L.getChildCount()) {
                    s7Var = (s7) this.L.getChildAt(i2);
                    if (s7Var.getFilter() == yj4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                yj4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(yj4Var);
                s7Var2.setOnClickListener(new su8(this, s7Var2, (byte) 14));
                this.L.addView(s7Var2, i, g2i.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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

    public final void U(woa woaVar, t7 t7Var) {
        yoa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.V(null, null);
        } else if (menuOverlay.f(woaVar) && menuOverlay.L) {
            menuOverlay.a(true);
        } else {
            t7Var.A();
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.V();
            }
            t7Var.A0 = menuOverlay;
            t7Var.B0 = woaVar;
            t7Var.a0 = false;
            menuOverlay.h(this, woaVar, t7Var.getPopupLayout());
        }
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        t43 t43Var;
        long j;
        voa voaVar;
        boolean z5 = false;
        if (this.N == null || this.Q || this.R || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.I != null && ((voaVar = this.d) == null || voaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.Q = true;
        w();
        voa voaVar2 = this.d;
        if (voaVar2 != null) {
            voaVar2.f();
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
            pm.J3(this.s);
        }
        voa voaVar3 = this.d;
        if (voaVar3 != null && voaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            t43Var = t43.h;
        } else {
            t43Var = t43.f;
        }
        zn0 zn0Var = this.k0;
        zn0Var.c = t43Var;
        la4 la4Var = zn0Var.h;
        if (la4Var != null) {
            la4Var.c = t43Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        zn0Var.d = j;
        if (la4Var != null) {
            la4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        zn0Var.a(true, z5);
        t();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yj4 yj4Var = (yj4) arrayList.get(size);
            if (yj4Var.h) {
                X(yj4Var);
                return;
            }
        }
    }

    public final void X(yj4 yj4Var) {
        if (yj4Var.h && this.M.remove(yj4Var)) {
            T();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(yj4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.y0;
        wue wueVar = this.a;
        if (!z) {
            this.s0 = ave.u0(ave.A6, wueVar);
        }
        if (!this.z0) {
            this.t0 = ave.u0(ave.s6, wueVar);
        }
        if (!this.A0) {
            this.u0 = ave.u0(ave.A6, wueVar);
        }
        this.v0 = ave.u0(ave.A6, wueVar);
        if (!this.B0) {
            this.w0 = ave.u0(ave.c6, wueVar);
        }
        this.x0 = ave.u0(ave.c6, wueVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = rf6.E(i, ' ');
        B();
        xo xoVar = this.f;
        if (z && N() && this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        xoVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(yoa yoaVar, t7 t7Var) {
        this.i0 = yoaVar;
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
            float M = pm.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = pm.M(23.0f);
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
        if (i == ws7.w4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        yoa yoaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        soa soaVar;
        this.q0 = this.r0;
        int M = pm.M(6.0f);
        float f6 = 2.0f;
        if (this.S != null) {
            moa moaVar = this.b;
            if (moaVar.getVisibility() == 0 && moaVar.getAlpha() > 0.0f) {
                float width = (moaVar.getWidth() / 2.0f) + moaVar.getX();
                float height = (moaVar.getHeight() / 2.0f) + moaVar.getY();
                float scaleX = moaVar.getScaleX() * (moaVar.getWidth() / 2.0f);
                float scaleY = moaVar.getScaleY() * (moaVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (moaVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (soaVar = this.n) != null && soaVar.c == roa.a && soaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        ooa ooaVar = this.c;
        Runnable runnable = ooaVar.h;
        int[] iArr = ooaVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b0.e(z);
        if (this.W != null) {
            if (ooaVar.getVisibility() == 0) {
                f3 = ooaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                kpa kpaVar = ooaVar.a[i];
                if (kpaVar != null && kpaVar.getVisibility() == 0) {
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
                    float alpha = kpaVar.getAlpha();
                    if (i == 0) {
                        f5 = e;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (I(kpaVar) * f10) + f8;
                        f9 = (J(kpaVar) * f10) + f9;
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
                cn0 cn0Var = this.W;
                yoa yoaVar2 = this.i0;
                if (yoaVar2 != null && this.j0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && yoaVar2 != null && yoaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                cn0Var.setAlpha(i2);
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
                cn0 cn0Var2 = this.T;
                int i3 = (int) (z4 * f * this.J0);
                if (z3 && (yoaVar = this.i0) != null && yoaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                cn0Var2.setAlpha(i3);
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
    public final void e(rx5 rx5Var) {
        soa soaVar;
        if (this.S != null) {
            moa moaVar = this.b;
            if (moaVar.getVisibility() == 0 && moaVar.getAlpha() > 0.0f) {
                r(moaVar, rx5Var);
            }
        }
        if (this.U != null && (soaVar = this.n) != null && soaVar.c == roa.a && soaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            r(this.n, rx5Var);
        }
        cn0 cn0Var = this.T;
        RectF rectF = this.L0;
        if (cn0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rx5Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            rx5Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof cn0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((cn0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                rx5Var.a(this.K0);
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(int i, Runnable runnable) {
        ooa ooaVar = this.c;
        ooaVar.h = runnable;
        invalidate();
        if (ooaVar.n == i && ooaVar.r[0] == i) {
            return;
        }
        ooaVar.n = i;
        ooaVar.a(0);
        ooaVar.requestLayout();
    }

    @Override
    public final boolean g(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void g0() {
        if (this.e != null && !this.R) {
            this.R = true;
            voa voaVar = this.d;
            if (voaVar != null) {
                voaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.Q) {
                pm.x1(n7Var);
            }
            this.l0.a(true, N());
            t();
            this.b.b(true, N());
            ws7.e().k(ws7.A4, new Object[0]);
        }
    }

    public e6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public voa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public xo getActionModeTitle() {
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
        um0 um0Var = this.f0;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        if (um0Var != null) {
            return um0Var.j();
        }
        return 0;
    }

    @Override
    public um0 getButtonsGlassColorProvider() {
        um0 um0Var = this.f0;
        if (um0Var != null) {
            return um0Var;
        }
        return this.e0;
    }

    public soa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public voa getMenu() {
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
    public um0 getMenuGlassColorProvider() {
        um0 um0Var = this.C0;
        if (um0Var != null) {
            return um0Var;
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

    public yoa getMenuOverlay() {
        qjf qjfVar = this.h0;
        if (qjfVar != null) {
            return (yoa) qjfVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override
    public wue getMenuResourcesProvider() {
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
        kpa kpaVar;
        if (this.i0 != null && this.j0 == null && (kpaVar = this.c.a[0]) != null) {
            return kpaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override
    public yoa getOpenMenuOverlay() {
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

    public kpa getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        kpa kpaVar = this.c.a[0];
        if (kpaVar != null) {
            charSequence = kpaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        ooa ooaVar = this.c;
        ooaVar.c(0);
        return ooaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public kpa getTitleTextView() {
        return this.c.a[0];
    }

    public kpa getTitleTextView2() {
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
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        cn0 cn0Var2 = this.W;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        invalidate();
        yoa yoaVar = this.i0;
        if (yoaVar != null) {
            yoaVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = ave.A6;
        wue wueVar = this.a;
        n7Var.setTextColor(ave.u0(i, wueVar));
        this.x.setTextColor(ave.u0(i, wueVar));
        this.s.setHintTextColor(ave.u0(ave.B6, wueVar));
        this.s.setCursorColor(ave.u0(i, wueVar));
        this.s.setHighlightColor(ave.u0(ave.fg, wueVar));
        this.s.setHandlesColor(ave.u0(ave.gg, wueVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(ave.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(ave.d0(this.w0, 1, -1));
    }

    @Override
    public final float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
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
    public final cn0 m(yoa yoaVar) {
        en0 en0Var = this.E0;
        if (en0Var == null) {
            en0Var = this.d0;
        }
        if (en0Var == null) {
            return null;
        }
        cn0 c = en0Var.c(yoaVar, null, false);
        c.q(this.e0);
        qp8.s(c, pm.M(23.0f), 6.0f);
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
        ws7.e().b(this, ws7.w4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        ws7.e().n(this, ws7.w4);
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
                        h = qp8.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (qp8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (qp8.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        moa moaVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) moaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - pm.M(46.0f)) / 2) + rowTop;
        e0(moaVar, pm.M(6.0f), M3, 0);
        voa voaVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (voaVar != null && voaVar.getVisibility() != 8) {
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
                        iArr[i10] = zo6.f(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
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
            M = pm.M(64.0f);
        } else {
            M = pm.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && G <= 0.0f) {
            M2 = pm.M(18.0f);
        } else {
            M2 = ((int) (f + G)) + pm.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        ooa ooaVar = this.c;
        if (ooaVar.e != max || ooaVar.f != max2) {
            ooaVar.e = max;
            ooaVar.f = max2;
            ooaVar.requestLayout();
        }
        e0(ooaVar, i16, rowTop, i16);
        ooaVar.getLayoutParams().height = rowHeight;
        voa voaVar2 = this.d;
        if (voaVar2 != null) {
            e0(voaVar2, i16, rowTop, pm.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        voa voaVar3 = this.e;
        if (voaVar3 != null) {
            e0(voaVar3, i16, rowTop, pm.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            voa voaVar4 = this.e;
            if (voaVar4 != null) {
                f3 = voaVar4.getTargetPillWidth();
            }
            int M4 = pm.M(18.0f) + ((int) f3);
            xo xoVar = this.h;
            if (xoVar != null && xoVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            xo xoVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                e0(xoVar2, pm.M(66.0f), i18 - pm.M(22.0f), M4);
                this.f.getLayoutParams().height = pm.M(22.0f);
                e0(this.h, pm.M(66.0f), pm.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = pm.M(18.0f);
            } else {
                e0(xoVar2, pm.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = pm.M(6.0f);
            if (this.J) {
                i4 = pm.M(52.0f);
            } else {
                i4 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            e0(imageView, 0, M3, pm.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            e0(soaVar, i3, M3, pm.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void r(View view, rx5 rx5Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        rx5Var.a(this.K0);
    }

    public final void s() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        soa soaVar = this.n;
        if (soaVar.c == roa.a) {
            f = 0.6f;
        } else {
            visibleFactor = soaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = pm.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            int M = pm.M(46.0f);
            V1 *= pm.V1(1.0f, Math.min(1.0f, this.R0 / M), this.Q0);
            soa soaVar2 = this.n;
            soaVar2.setPivotX(soaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(pm.V1(0.0f, this.S0 - ((getRowHeight() - M) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            soa soaVar3 = this.n;
            soaVar3.setPivotX(soaVar3.getWidth() / 2.0f);
            soa soaVar4 = this.n;
            soaVar4.setPivotY(soaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public void setActionBarMenuOnItemClick(e6 e6Var) {
        this.n0 = e6Var;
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
        moa moaVar = this.b;
        Drawable drawable = (Drawable) moaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        la4 la4Var = (la4) moaVar.f;
        if (drawable != null && ((poa) moaVar.h).N()) {
            moaVar.c(mutate);
            moaVar.c = (Drawable) moaVar.b;
            la4Var.c(0.0f);
            la4Var.a(1.0f);
        } else {
            moaVar.c(mutate);
        }
        if (!z) {
            t();
            requestLayout();
        }
    }

    public void setButtonsGlass(en0 en0Var) {
        this.g0 = en0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(um0 um0Var) {
        this.f0 = um0Var;
        if (um0Var == null) {
            um0Var = this.e0;
        }
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.q(um0Var);
            this.T.q(um0Var);
            this.U.q(um0Var);
            this.V.q(um0Var);
        }
        cn0 cn0Var2 = this.W;
        if (cn0Var2 != null) {
            cn0Var2.q(um0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.setEnabled(z);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(um0 um0Var) {
        this.C0 = um0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.F0;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(qjf qjfVar) {
        this.h0 = qjfVar;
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
        if (view != null && !(view instanceof xg9)) {
            qf6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((xg9) view2).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(yj4 yj4Var) {
        F();
        this.M.add(yj4Var);
        T();
    }

    public void setSearchItem(woa woaVar) {
        if (woaVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = woaVar;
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
        ooa ooaVar = this.c;
        kpa kpaVar = ooaVar.b;
        if (kpaVar != null && kpaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(ooaVar.d, charSequence)) {
            ooaVar.d = charSequence;
            kpa kpaVar2 = ooaVar.c;
            if (kpaVar2 == null) {
                kpaVar2 = ooaVar.b();
                ooaVar.c = kpaVar2;
            }
            kpa kpaVar3 = ooaVar.b;
            ooaVar.b = kpaVar2;
            ooaVar.c = kpaVar3;
            kpaVar2.animate().cancel();
            ooaVar.b.l(charSequence, false);
            ooaVar.b.setVisibility(0);
            ooaVar.b.setAlpha(0.0f);
            ooaVar.b.setTranslationY(pm.M(6.0f));
            ViewPropertyAnimator duration = ooaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            kpaVar3.animate().cancel();
            kpaVar3.animate().alpha(0.0f).translationY(-pm.M(6.0f)).setDuration(380L).setInterpolator(t43Var).withEndAction(new noa(kpaVar3, (byte) 0)).start();
            ooaVar.requestLayout();
        } else if (!TextUtils.equals(ooaVar.d, charSequence)) {
            ooaVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        ooa ooaVar = this.c;
        int i = 0;
        ooaVar.c(0);
        kpa[] kpaVarArr = ooaVar.a;
        kpa kpaVar = kpaVarArr[1];
        if (kpaVar != null) {
            kpaVar.animate().cancel();
            kpaVarArr[1].setVisibility(8);
        }
        kpaVarArr[0].animate().cancel();
        kpaVarArr[0].setAlpha(1.0f);
        kpaVarArr[0].setTranslationY(0.0f);
        kpaVarArr[0].k(charSequence);
        kpa kpaVar2 = kpaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        kpaVar2.setVisibility(i);
        ooaVar.requestLayout();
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
        voa voaVar;
        voa voaVar2;
        float f2;
        voa voaVar3;
        voa voaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float V1 = pm.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        ooa ooaVar = this.c;
        a0(ooaVar, this.P0 * f5);
        ooaVar.setScaleX(V1);
        ooaVar.setScaleY(V1);
        s();
        voa voaVar5 = this.d;
        int i = 0;
        if (voaVar5 != null) {
            voaVar5.setTranslationX(-G(false));
            a0(this.d, f5);
            float V12 = pm.V1(0.7f, 1.0f, f5);
            this.d.setPivotX(voaVar3.getWidth() - pm.M(19.0f));
            this.d.setPivotY(voaVar4.getHeight() / 2.0f);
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
                    ((xg9) childAt).setSearchCloseMorph(f2);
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
        voa voaVar6 = this.e;
        if (voaVar6 != null) {
            a0(voaVar6, actionModeFactor);
            float V13 = pm.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(voaVar.getWidth() - pm.M(19.0f));
            this.e.setPivotY(voaVar2.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        xo xoVar = this.f;
        if (xoVar != null) {
            a0(xoVar, actionModeFactor);
            this.f.setTranslationX((-pm.M(16.0f)) * f3);
        }
        xo xoVar2 = this.h;
        if (xoVar2 != null) {
            a0(xoVar2, actionModeFactor);
            this.h.setTranslationX((-pm.M(16.0f)) * f3);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            if (this.J) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.H.setScaleX(pm.V1(0.5f, 1.0f, f));
            this.H.setScaleY(pm.V1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        moa moaVar = this.b;
        if (((Drawable) moaVar.b) != null) {
            moaVar.setVisibility(0);
            moaVar.setAlpha(1.0f);
            moaVar.setScaleX(1.0f);
            moaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            moaVar.setVisibility(i);
            moaVar.setAlpha(actionModeFactor);
            moaVar.setScaleX(pm.V1(0.6f, 1.0f, actionModeFactor));
            moaVar.setScaleY(pm.V1(0.6f, 1.0f, actionModeFactor));
        }
        moaVar.invalidate();
        invalidate();
    }

    public final void u() {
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
        voa voaVar = this.d;
        if (voaVar != null) {
            voaVar.h();
        }
        voa voaVar2 = this.e;
        if (voaVar2 != null) {
            voaVar2.h();
        }
        xo xoVar = this.f;
        if (xoVar != null) {
            xoVar.setTextColor(this.v0);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.d();
        }
        xo xoVar2 = this.h;
        if (xoVar2 != null) {
            xoVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            i0();
        }
        cn0 cn0Var = this.S;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.T;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        cn0 cn0Var3 = this.W;
        if (cn0Var3 != null) {
            cn0Var3.updateColors();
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
            if (((yj4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    public final void x(boolean z) {
        yoa yoaVar = this.i0;
        if (yoaVar != null) {
            yoaVar.a(z);
        }
    }

    public final void y(boolean z) {
        boolean z2;
        t43 t43Var;
        long j;
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    pm.x1(this.s);
                }
                voa voaVar = this.d;
                if (voaVar != null && voaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    t43Var = t43.h;
                } else {
                    t43Var = t43.f;
                }
                zn0 zn0Var = this.k0;
                zn0Var.c = t43Var;
                la4 la4Var = zn0Var.h;
                if (la4Var != null) {
                    la4Var.c = t43Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                zn0Var.d = j;
                if (la4Var != null) {
                    la4Var.d = j;
                }
                zn0Var.a(false, N());
                t();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((yj4) arrayList.get(i)).h) {
                            searchListener.j((yj4) arrayList.get(i));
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
        int M = pm.M(6.0f);
        float M2 = pm.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        voa voaVar = this.d;
        float f6 = 0.0f;
        if (voaVar != null && voaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        voa voaVar2 = this.e;
        if (voaVar2 != null) {
            f2 = voaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * pm.M(12.0f);
                float V1 = pm.V1(0.85f, 1.0f, f7) * M2;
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
            f = pm.V1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float V12 = pm.V1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - G(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float u = dd8.u(1.0f, V12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - u;
            width2 = f13 + u;
            float f15 = M2 * V12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(pm.V1(max, getSearchPillLeft(), f8), pm.V1(f4, f11, f8), pm.V1(width2, getWidth() - M, f8), pm.V1(f5, f12, f8));
        return pm.V1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
