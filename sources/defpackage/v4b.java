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
public class v4b extends FrameLayout implements hg4, f38, e8c, zf7, d76 {
    public boolean A0;
    public boolean B0;
    public ao0 C0;
    public boolean D0;
    public ko0 E0;
    public ib5 F0;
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
    public c5b N;
    public final int[] N0;
    public CharSequence O;
    public boolean O0;
    public CharSequence P;
    public float P0;
    public boolean Q;
    public float Q0;
    public boolean R;
    public int R0;
    public io0 S;
    public int S0;
    public io0 T;
    public io0 U;
    public io0 V;
    public io0 W;
    public final h8c a;
    public boolean a0;
    public final r4b b;
    public final io b0;
    public final u4b c;
    public float c0;
    public b5b d;
    public ko0 d0;
    public b5b e;
    public no0 e0;
    public kp f;
    public ao0 f0;
    public ko0 g0;
    public kp h;
    public cyc h0;
    public e5b i0;
    public t7 j0;
    public final fp0 k0;
    public final fp0 l0;
    public final fp0 m0;
    public y4b n;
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

    public v4b(Context context, h8c h8cVar) {
        super(context);
        this.K = new RectF();
        this.M = new ArrayList();
        m93 m93Var = m93.h;
        this.b0 = new io(this, 0L, 380L, m93Var);
        this.c0 = -1.0f;
        this.k0 = new fp0(0, this, m93Var, 380L, false);
        this.l0 = new fp0(1, this, m93Var, 380L, false);
        this.m0 = new fp0(2, this, m93Var, 250L, false);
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
        this.a = h8cVar;
        setClipChildren(false);
        setWillNotDraw(false);
        X();
        u4b u4bVar = new u4b(this, context);
        this.c = u4bVar;
        addView(u4bVar, mgf.e(-1, -2, 51));
        r4b r4bVar = new r4b(this, context);
        this.b = r4bVar;
        r4bVar.setVisibility(8);
        r4bVar.setContentDescription(xo6.M0(2131754874, null));
        r4bVar.setOnClickListener(new q4b(this, (byte) 0));
        addView(r4bVar, mgf.e(46, 46, 51));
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
            return cn.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        c5b c5bVar = this.N;
        if (c5bVar != null) {
            return c5bVar.getSearchListener();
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
        return cn.M(f);
    }

    public float getTitlePillLeft() {
        return I(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float o(v4b v4bVar) {
        return v4bVar.getTitlePillLeft();
    }

    public static float p(v4b v4bVar) {
        return v4bVar.getTitlePillRight();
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
        marginLayoutParams.rightMargin = cn.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final boolean A(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.J && actionModeFactor > 0.0f) {
            int M2 = cn.M(6.0f);
            float M3 = cn.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.I;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                du9 du9Var = (du9) ((s4b) view);
                float M4 = cn.M(6.0f);
                rectF.set(M4, M4, du9Var.getWidth() - M, du9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(cn.V1(rectF.left, f, actionModeFactor), cn.V1(rectF.top, rowHeight - M3, actionModeFactor), cn.V1(rectF.right, width, actionModeFactor), cn.V1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final b5b B() {
        if (this.e == null) {
            b5b b5bVar = new b5b(getContext(), this, true);
            this.e = b5bVar;
            View view = this.b;
            addView(b5bVar, indexOfChild(view), mgf.e(-2, -2, 53));
            kp kpVar = new kp(getContext(), true, true, true);
            this.f = kpVar;
            kpVar.setTextSize(cn.M(18.0f));
            this.f.setTypeface(cn.o());
            this.f.setTextColor(this.v0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, m93.h);
            addView(this.f, indexOfChild(view), mgf.e(-1, -2, 51));
            s();
        }
        return this.e;
    }

    public final void C() {
        ko0 ko0Var = this.g0;
        if (ko0Var == null) {
            ko0Var = this.d0;
        }
        if (ko0Var == null) {
            return;
        }
        ao0 ao0Var = this.f0;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        io0 io0Var = null;
        io0 c = ko0Var.c(this, null, false);
        c.q(ao0Var);
        j19.s(c, cn.M(23.0f), 6.0f);
        this.S = c;
        io0 c2 = ko0Var.c(this, null, false);
        c2.q(ao0Var);
        j19.s(c2, cn.M(23.0f), 6.0f);
        this.T = c2;
        io0 c3 = ko0Var.c(this, null, false);
        c3.q(ao0Var);
        j19.s(c3, cn.M(23.0f), 6.0f);
        this.U = c3;
        io0 c4 = ko0Var.c(this, null, false);
        c4.q(ao0Var);
        j19.s(c4, cn.M(23.0f), 6.0f);
        this.V = c4;
        if (this.a0) {
            io0Var = ko0Var.c(this, null, false);
            io0Var.q(ao0Var);
            j19.s(io0Var, cn.M(23.0f), 6.0f);
        }
        this.W = io0Var;
        this.c0 = cn.M(23.0f);
        invalidate();
    }

    public final y4b D(int i, String str, x4b x4bVar, w4b w4bVar) {
        v4b v4bVar;
        if (this.n == null) {
            Context context = getContext();
            if (x4bVar == null) {
                x4bVar = (x4b) s5e.h.a();
            }
            x4b x4bVar2 = x4bVar;
            if (w4bVar == null) {
                w4bVar = (w4b) s5e.i.a();
            }
            v4bVar = this;
            y4b y4bVar = new y4b(context, v4bVar, i, str, x4bVar2, w4bVar);
            v4bVar.n = y4bVar;
            v4bVar.addView(y4bVar, v4bVar.indexOfChild(v4bVar.b), mgf.e(-2, 46, 53));
            v4bVar.s();
        } else {
            v4bVar = this;
        }
        return v4bVar.n;
    }

    public final b5b E() {
        if (this.d == null) {
            b5b b5bVar = new b5b(getContext(), this, false);
            this.d = b5bVar;
            addView(b5bVar, indexOfChild(this.b), mgf.e(-2, -2, 53));
            s();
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
        addView(this.r, indexOfChild(this.b), mgf.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, mgf.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.L = linearLayout2;
        linearLayout2.setOrientation(0);
        this.L.setClipChildren(false);
        this.y.addView(this.L, mgf.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, cn.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, mgf.o(-2, -1));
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
        this.s.setCursorSize(cn.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.O;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new os6(this, (byte) 17));
        this.y.addView(this.s, mgf.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231278);
        this.w.setContentDescription(xo6.M0(2131752022, null));
        this.w.setOnClickListener(new q4b(this, (byte) 1));
        this.r.addView(this.w, mgf.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        this.H.setImageResource(2131231278);
        this.H.setContentDescription(xo6.M0(2131751964, null));
        this.H.setVisibility(8);
        this.H.setOnClickListener(new q4b(this, (byte) 2));
        addView(this.H, mgf.e(46, 46, 53));
        h0();
        t();
        w(2, this.m0.e, 0.0f, null);
    }

    public final float G(boolean z) {
        float actionModeFactor;
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            if (y4bVar.getVisibility() != 8 || !z) {
                y4b y4bVar2 = this.n;
                if (z) {
                    actionModeFactor = y4bVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * y4bVar2.getVisibleFactor();
                }
                return (cn.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float I(p5b p5bVar) {
        u4b u4bVar;
        float width;
        float x = this.c.getX();
        if (p5bVar != null) {
            width = p5bVar.getTextStartX();
        } else {
            width = u4bVar.getWidth() / 2.0f;
        }
        return (x + width) - cn.M(18.0f);
    }

    public final float J(p5b p5bVar) {
        u4b u4bVar;
        float width;
        int i;
        float x = this.c.getX();
        if (p5bVar != null) {
            width = p5bVar.getTextStartX();
        } else {
            width = u4bVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (p5bVar != null) {
            i = p5bVar.getSideDrawablesSize() + p5bVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + cn.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.M;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((nq4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        b5b b5bVar = this.e;
        if (b5bVar != null && this.R) {
            this.R = false;
            b5bVar.f();
            this.l0.a(false, N());
            s();
            this.b.b(false, N());
            j38.e().k(j38.A4, new Object[0]);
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
        cn.x1(this.s);
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean R() {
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

    public final void S() {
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
            nq4 nq4Var = (nq4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.L.getChildCount()) {
                    s7Var = (s7) this.L.getChildAt(i2);
                    if (s7Var.getFilter() == nq4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                nq4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(nq4Var);
                s7Var2.setOnClickListener(new s69(this, s7Var2, (byte) 15));
                this.L.addView(s7Var2, i, mgf.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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
        t();
    }

    public final void T(c5b c5bVar, t7 t7Var) {
        e5b menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(c5bVar) && menuOverlay.L) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.U;
            if (q7Var != null) {
                q7Var.t();
            }
            t7Var.A0 = menuOverlay;
            t7Var.B0 = c5bVar;
            t7Var.a0 = false;
            menuOverlay.f(this, c5bVar, t7Var.getPopupLayout());
        }
    }

    public final boolean U(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        m93 m93Var;
        long j;
        b5b b5bVar;
        boolean z5 = false;
        if (this.N == null || this.Q || this.R || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.I != null && ((b5bVar = this.d) == null || b5bVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.Q = true;
        v();
        b5b b5bVar2 = this.d;
        if (b5bVar2 != null) {
            b5bVar2.f();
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
            cn.I3(this.s);
        }
        b5b b5bVar3 = this.d;
        if (b5bVar3 != null && b5bVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            m93Var = m93.h;
        } else {
            m93Var = m93.f;
        }
        fp0 fp0Var = this.k0;
        fp0Var.c = m93Var;
        ig4 ig4Var = fp0Var.h;
        if (ig4Var != null) {
            ig4Var.c = m93Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        fp0Var.d = j;
        if (ig4Var != null) {
            ig4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        fp0Var.a(true, z5);
        s();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void V() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            nq4 nq4Var = (nq4) arrayList.get(size);
            if (nq4Var.h) {
                W(nq4Var);
                return;
            }
        }
    }

    public final void W(nq4 nq4Var) {
        if (nq4Var.h && this.M.remove(nq4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(nq4Var);
            searchListener.l(this.s);
        }
    }

    public final void X() {
        boolean z = this.y0;
        h8c h8cVar = this.a;
        if (!z) {
            this.s0 = l8c.u0(l8c.A6, h8cVar);
        }
        if (!this.z0) {
            this.t0 = l8c.u0(l8c.s6, h8cVar);
        }
        if (!this.A0) {
            this.u0 = l8c.u0(l8c.A6, h8cVar);
        }
        this.v0 = l8c.u0(l8c.A6, h8cVar);
        if (!this.B0) {
            this.w0 = l8c.u0(l8c.c6, h8cVar);
        }
        this.x0 = l8c.u0(l8c.c6, h8cVar);
    }

    public final void Y(int i, boolean z) {
        boolean z2;
        String E = xo6.E(i, ' ');
        B();
        kp kpVar = this.f;
        if (z && N() && this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        kpVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void a0(float f, int i, int i2) {
        if (this.Q0 == f && this.R0 == i && this.S0 == i2) {
            return;
        }
        this.Q0 = f;
        this.R0 = i;
        this.S0 = i2;
        r();
        invalidate();
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        this.i0 = e5bVar;
        this.j0 = t7Var;
        invalidate();
    }

    public final void b0(int i, boolean z) {
        this.B0 = true;
        this.w0 = i;
        updateColors();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = cn.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            z(rectF);
            return true;
        }
        float M2 = cn.M(23.0f);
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
        this.A0 = true;
        this.u0 = i;
        updateColors();
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.w4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        e5b e5bVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        y4b y4bVar;
        this.q0 = this.r0;
        int M = cn.M(6.0f);
        float f6 = 2.0f;
        if (this.S != null) {
            r4b r4bVar = this.b;
            if (r4bVar.getVisibility() == 0 && r4bVar.getAlpha() > 0.0f) {
                float width = (r4bVar.getWidth() / 2.0f) + r4bVar.getX();
                float height = (r4bVar.getHeight() / 2.0f) + r4bVar.getY();
                float scaleX = r4bVar.getScaleX() * (r4bVar.getWidth() / 2.0f);
                float scaleY = r4bVar.getScaleY() * (r4bVar.getHeight() / 2.0f);
                this.S.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.S.setAlpha((int) (r4bVar.getAlpha() * 255.0f));
                this.S.draw(canvas);
            }
        }
        if (this.U != null && (y4bVar = this.n) != null && y4bVar.c == x4b.a && y4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float H = H(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float H2 = H(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.U.setBounds(((int) (H - scaleX2)) - M, ((int) (H2 - scaleY2)) - M, ((int) (H + scaleX2)) + M, ((int) (H2 + scaleY2)) + M);
            this.U.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.U.draw(canvas);
        }
        u4b u4bVar = this.c;
        Runnable runnable = u4bVar.h;
        int[] iArr = u4bVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float e = this.b0.e(z);
        if (this.W != null) {
            if (u4bVar.getVisibility() == 0) {
                f3 = u4bVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                p5b p5bVar = u4bVar.a[i];
                if (p5bVar != null && p5bVar.getVisibility() == 0) {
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
                    float alpha = p5bVar.getAlpha();
                    if (i == 0) {
                        f5 = e;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (I(p5bVar) * f10) + f8;
                        f9 = (J(p5bVar) * f10) + f9;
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
                io0 io0Var = this.W;
                e5b e5bVar2 = this.i0;
                if (e5bVar2 != null && this.j0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && e5bVar2 != null && e5bVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                io0Var.setAlpha(i2);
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
                io0 io0Var2 = this.T;
                int i3 = (int) (z4 * f * this.J0);
                if (z3 && (e5bVar = this.i0) != null && e5bVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                io0Var2.setAlpha(i3);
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
    public final void e(b76 b76Var) {
        y4b y4bVar;
        if (this.S != null) {
            r4b r4bVar = this.b;
            if (r4bVar.getVisibility() == 0 && r4bVar.getAlpha() > 0.0f) {
                q(r4bVar, b76Var);
            }
        }
        if (this.U != null && (y4bVar = this.n) != null && y4bVar.c == x4b.a && y4bVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            q(this.n, b76Var);
        }
        io0 io0Var = this.T;
        RectF rectF = this.L0;
        if (io0Var != null && z(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b76Var.a(this.K0);
        }
        if (this.V != null && A(rectF)) {
            this.K0.rewind();
            this.K0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            b76Var.a(this.K0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof io0) && (childAt != this.I || !this.J || getSearchFactor() <= 0.0f)) {
                this.K0.rewind();
                this.K0.addPath(((io0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                b76Var.a(this.K0);
            }
        }
    }

    public final void e0(int i, Runnable runnable) {
        u4b u4bVar = this.c;
        u4bVar.h = runnable;
        invalidate();
        if (u4bVar.n == i && u4bVar.r[0] == i) {
            return;
        }
        u4bVar.n = i;
        u4bVar.a(0);
        u4bVar.requestLayout();
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0() {
        if (this.e != null && !this.R) {
            this.R = true;
            b5b b5bVar = this.d;
            if (b5bVar != null) {
                b5bVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.Q) {
                cn.x1(n7Var);
            }
            this.l0.a(true, N());
            s();
            this.b.b(true, N());
            j38.e().k(j38.A4, new Object[0]);
        }
    }

    @Override
    public final boolean g(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void g0() {
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.updateColors();
            this.T.updateColors();
            this.U.updateColors();
            this.V.updateColors();
        }
        io0 io0Var2 = this.W;
        if (io0Var2 != null) {
            io0Var2.updateColors();
        }
        invalidate();
        e5b e5bVar = this.i0;
        if (e5bVar != null) {
            e5bVar.invalidate();
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.n0;
    }

    public b5b getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.l0.e;
    }

    public kp getActionModeTitle() {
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
        ao0 ao0Var = this.f0;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        if (ao0Var != null) {
            return ao0Var.i();
        }
        return 0;
    }

    @Override
    public ao0 getButtonsGlassColorProvider() {
        ao0 ao0Var = this.f0;
        if (ao0Var != null) {
            return ao0Var;
        }
        return this.e0;
    }

    public y4b getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.p0;
    }

    public b5b getMenu() {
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
    public ao0 getMenuGlassColorProvider() {
        ao0 ao0Var = this.C0;
        if (ao0Var != null) {
            return ao0Var;
        }
        return this.e0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public e5b getMenuOverlay() {
        cyc cycVar = this.h0;
        if (cycVar != null) {
            return (e5b) cycVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.H0;
        z(rectF);
        return rectF.left;
    }

    @Override
    public h8c getMenuResourcesProvider() {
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
        p5b p5bVar;
        if (this.i0 != null && this.j0 == null && (p5bVar = this.c.a[0]) != null) {
            return p5bVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.o0;
    }

    @Override
    public e5b getOpenMenuOverlay() {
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

    public p5b getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        p5b p5bVar = this.c.a[0];
        if (p5bVar != null) {
            charSequence = p5bVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        u4b u4bVar = this.c;
        u4bVar.c(0);
        return u4bVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public p5b getTitleTextView() {
        return this.c.a[0];
    }

    public p5b getTitleTextView2() {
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
        n7 n7Var = this.s;
        int i = l8c.A6;
        h8c h8cVar = this.a;
        n7Var.setTextColor(l8c.u0(i, h8cVar));
        this.x.setTextColor(l8c.u0(i, h8cVar));
        this.s.setHintTextColor(l8c.u0(l8c.B6, h8cVar));
        this.s.setCursorColor(l8c.u0(i, h8cVar));
        this.s.setHighlightColor(l8c.u0(l8c.fg, h8cVar));
        this.s.setHandlesColor(l8c.u0(l8c.gg, h8cVar));
        ImageView imageView = this.w;
        int i2 = this.u0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(l8c.d0(this.w0, 1, -1));
        this.H.setColorFilter(new PorterDuffColorFilter(this.u0, mode));
        this.H.setBackground(l8c.d0(this.w0, 1, -1));
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(t7 t7Var) {
        if (t7Var == null && this.W == null) {
            return false;
        }
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        ko0 ko0Var = this.E0;
        if (ko0Var == null) {
            ko0Var = this.d0;
        }
        if (ko0Var == null) {
            return null;
        }
        io0 c = ko0Var.c(e5bVar, null, false);
        c.q(this.e0);
        j19.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r0 = true;
        j38.e().b(this, j38.w4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r0 = false;
        this.q0 = false;
        j38.e().n(this, j38.w4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int h;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.Q0 > 0.0f) {
            r();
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
                        h = j19.h(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int h2 = (j19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, h2, measuredWidth + i5, measuredHeight + h2);
                    }
                }
                i5 = h - i6;
                int h22 = (j19.h(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        r4b r4bVar = this.b;
        int i12 = 0;
        int i13 = 1;
        if (((Drawable) r4bVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - cn.M(46.0f)) / 2) + rowTop;
        d0(r4bVar, cn.M(6.0f), M3, 0);
        b5b b5bVar = this.d;
        int i14 = 8;
        float f3 = 0.0f;
        if (b5bVar != null && b5bVar.getVisibility() != 8) {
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
                        iArr[i10] = yz6.c(6.0f, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin, iArr[i10]);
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
            M = cn.M(64.0f);
        } else {
            M = cn.M(18.0f);
        }
        int max = Math.max(M, iArr4[i16]);
        if (f <= 0.0f && G <= 0.0f) {
            M2 = cn.M(18.0f);
        } else {
            M2 = ((int) (f + G)) + cn.M(18.0f);
        }
        int max2 = Math.max(M2, iArr4[i17]);
        u4b u4bVar = this.c;
        if (u4bVar.e != max || u4bVar.f != max2) {
            u4bVar.e = max;
            u4bVar.f = max2;
            u4bVar.requestLayout();
        }
        d0(u4bVar, i16, rowTop, i16);
        u4bVar.getLayoutParams().height = rowHeight;
        b5b b5bVar2 = this.d;
        if (b5bVar2 != null) {
            d0(b5bVar2, i16, rowTop, cn.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        b5b b5bVar3 = this.e;
        if (b5bVar3 != null) {
            d0(b5bVar3, i16, rowTop, cn.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            b5b b5bVar4 = this.e;
            if (b5bVar4 != null) {
                f3 = b5bVar4.getTargetPillWidth();
            }
            int M4 = cn.M(18.0f) + ((int) f3);
            kp kpVar = this.h;
            if (kpVar != null && kpVar.getTag() != null) {
                i5 = i17;
            } else {
                i5 = 0;
            }
            kp kpVar2 = this.f;
            if (i5 != 0) {
                int i18 = (rowHeight / 2) + rowTop;
                d0(kpVar2, cn.M(66.0f), i18 - cn.M(22.0f), M4);
                this.f.getLayoutParams().height = cn.M(22.0f);
                d0(this.h, cn.M(66.0f), cn.M(1.0f) + i18, M4);
                this.h.getLayoutParams().height = cn.M(18.0f);
            } else {
                d0(kpVar2, cn.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = cn.M(6.0f);
            if (this.J) {
                i4 = cn.M(52.0f);
            } else {
                i4 = 0;
            }
            d0(frameLayout, searchPillLeft, M3, M5 + i4);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            f2 = 6.0f;
            i3 = 0;
            d0(imageView, 0, M3, cn.M(6.0f));
        } else {
            i3 = 0;
            f2 = 6.0f;
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            d0(y4bVar, i3, M3, cn.M(f2));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.O0;
    }

    public final void q(View view, b76 b76Var) {
        float H = H(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float H2 = H(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.L0;
        rectF.set(H - scaleX, H2 - scaleY, H + scaleX, H2 + scaleY);
        this.K0.rewind();
        this.K0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        b76Var.a(this.K0);
    }

    public final void r() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        Z(this.n, visibleFactor);
        y4b y4bVar = this.n;
        if (y4bVar.c == x4b.a) {
            f = 0.6f;
        } else {
            visibleFactor = y4bVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float V1 = cn.V1(f, 1.0f, visibleFactor);
        if (this.Q0 > 0.0f && this.R0 > 0) {
            int M = cn.M(46.0f);
            V1 *= cn.V1(1.0f, Math.min(1.0f, this.R0 / M), this.Q0);
            y4b y4bVar2 = this.n;
            y4bVar2.setPivotX(y4bVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(cn.V1(0.0f, this.S0 - ((getRowHeight() - M) / 2.0f), this.Q0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            y4b y4bVar3 = this.n;
            y4bVar3.setPivotX(y4bVar3.getWidth() / 2.0f);
            y4b y4bVar4 = this.n;
            y4bVar4.setPivotY(y4bVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(V1);
        this.n.setScaleY(V1);
    }

    public final void s() {
        float f;
        b5b b5bVar;
        b5b b5bVar2;
        float f2;
        b5b b5bVar3;
        b5b b5bVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float V1 = cn.V1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        u4b u4bVar = this.c;
        Z(u4bVar, this.P0 * f5);
        u4bVar.setScaleX(V1);
        u4bVar.setScaleY(V1);
        r();
        b5b b5bVar5 = this.d;
        int i = 0;
        if (b5bVar5 != null) {
            b5bVar5.setTranslationX(-G(false));
            Z(this.d, f5);
            float V12 = cn.V1(0.7f, 1.0f, f5);
            this.d.setPivotX(b5bVar3.getWidth() - cn.M(19.0f));
            this.d.setPivotY(b5bVar4.getHeight() / 2.0f);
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
                    ((du9) ((s4b) childAt)).setSearchCloseMorph(f2);
                    if (this.J) {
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
        b5b b5bVar6 = this.e;
        if (b5bVar6 != null) {
            Z(b5bVar6, actionModeFactor);
            float V13 = cn.V1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(b5bVar.getWidth() - cn.M(19.0f));
            this.e.setPivotY(b5bVar2.getHeight() / 2.0f);
            this.e.setScaleX(V13);
            this.e.setScaleY(V13);
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            Z(kpVar, actionModeFactor);
            this.f.setTranslationX((-cn.M(16.0f)) * f3);
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            Z(kpVar2, actionModeFactor);
            this.h.setTranslationX((-cn.M(16.0f)) * f3);
        }
        ImageView imageView = this.H;
        if (imageView != null) {
            if (this.J) {
                f = f4;
            } else {
                f = 0.0f;
            }
            Z(imageView, f);
            this.H.setScaleX(cn.V1(0.5f, 1.0f, f));
            this.H.setScaleY(cn.V1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            Z(frameLayout, f4);
            RectF rectF = this.H0;
            z(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        r4b r4bVar = this.b;
        if (((Drawable) r4bVar.b) != null) {
            r4bVar.setVisibility(0);
            r4bVar.setAlpha(1.0f);
            r4bVar.setScaleX(1.0f);
            r4bVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            r4bVar.setVisibility(i);
            r4bVar.setAlpha(actionModeFactor);
            r4bVar.setScaleX(cn.V1(0.6f, 1.0f, actionModeFactor));
            r4bVar.setScaleY(cn.V1(0.6f, 1.0f, actionModeFactor));
        }
        r4bVar.invalidate();
        invalidate();
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.n0 = d6Var;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        this.b.setContentDescription(charSequence);
    }

    public void setBackButtonDrawable(Drawable drawable) {
        this.b.c(drawable);
        s();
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
        r4b r4bVar = this.b;
        Drawable drawable = (Drawable) r4bVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        ig4 ig4Var = (ig4) r4bVar.f;
        if (drawable != null && ((v4b) r4bVar.h).N()) {
            r4bVar.c(mutate);
            r4bVar.c = (Drawable) r4bVar.b;
            ig4Var.c(0.0f);
            ig4Var.a(1.0f);
        } else {
            r4bVar.c(mutate);
        }
        if (!z) {
            s();
            requestLayout();
        }
    }

    public void setButtonsGlass(ko0 ko0Var) {
        this.g0 = ko0Var;
        if (this.d0 != null) {
            C();
        }
    }

    public void setButtonsGlassColorProvider(ao0 ao0Var) {
        this.f0 = ao0Var;
        if (ao0Var == null) {
            ao0Var = this.e0;
        }
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.q(ao0Var);
            this.T.q(ao0Var);
            this.U.q(ao0Var);
            this.V.q(ao0Var);
        }
        io0 io0Var2 = this.W;
        if (io0Var2 != null) {
            io0Var2.q(ao0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.setEnabled(z);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(ao0 ao0Var) {
        this.C0 = ao0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = this.F0;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.D0 = z;
    }

    public void setMenuOverlayProvider(cyc cycVar) {
        this.h0 = cycVar;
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
        if (view != null && !(view instanceof s4b)) {
            wo6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.I;
        if (view2 != null && view2 != view) {
            ((du9) ((s4b) view2)).setSearchCloseMorph(0.0f);
            Z(this.I, 1.0f);
        }
        this.I = view;
        s();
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
        t();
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

    public void setSearchFilter(nq4 nq4Var) {
        F();
        this.M.add(nq4Var);
        S();
    }

    public void setSearchItem(c5b c5bVar) {
        if (c5bVar == null && this.N != null && this.Q) {
            y(true);
        }
        this.N = c5bVar;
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
        u4b u4bVar = this.c;
        p5b p5bVar = u4bVar.b;
        if (p5bVar != null && p5bVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(u4bVar.d, charSequence)) {
            u4bVar.d = charSequence;
            p5b p5bVar2 = u4bVar.c;
            if (p5bVar2 == null) {
                p5bVar2 = u4bVar.b();
                u4bVar.c = p5bVar2;
            }
            p5b p5bVar3 = u4bVar.b;
            u4bVar.b = p5bVar2;
            u4bVar.c = p5bVar3;
            p5bVar2.animate().cancel();
            u4bVar.b.l(charSequence, false);
            u4bVar.b.setVisibility(0);
            u4bVar.b.setAlpha(0.0f);
            u4bVar.b.setTranslationY(cn.M(6.0f));
            ViewPropertyAnimator duration = u4bVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            p5bVar3.animate().cancel();
            p5bVar3.animate().alpha(0.0f).translationY(-cn.M(6.0f)).setDuration(380L).setInterpolator(m93Var).withEndAction(new t4b(p5bVar3, (byte) 0)).start();
            u4bVar.requestLayout();
        } else if (!TextUtils.equals(u4bVar.d, charSequence)) {
            u4bVar.e(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.z0 = true;
        this.t0 = i;
        this.c.g();
    }

    public void setTitle(CharSequence charSequence) {
        u4b u4bVar = this.c;
        int i = 0;
        u4bVar.c(0);
        p5b[] p5bVarArr = u4bVar.a;
        p5b p5bVar = p5bVarArr[1];
        if (p5bVar != null) {
            p5bVar.animate().cancel();
            p5bVarArr[1].setVisibility(8);
        }
        p5bVarArr[0].animate().cancel();
        p5bVarArr[0].setAlpha(1.0f);
        p5bVarArr[0].setTranslationY(0.0f);
        p5bVarArr[0].k(charSequence);
        p5b p5bVar2 = p5bVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        p5bVar2.setVisibility(i);
        u4bVar.requestLayout();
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
            s();
        }
    }

    public final void t() {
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

    public final void u() {
        p7 searchListener = getSearchListener();
        if (searchListener == null || searchListener.a()) {
            this.x.setVisibility(8);
            t();
            if (searchListener != null) {
                searchListener.f();
            }
        }
    }

    @Override
    public final void updateColors() {
        X();
        this.c.g();
        this.b.d();
        b5b b5bVar = this.d;
        if (b5bVar != null) {
            b5bVar.h();
        }
        b5b b5bVar2 = this.e;
        if (b5bVar2 != null) {
            b5bVar2.h();
        }
        kp kpVar = this.f;
        if (kpVar != null) {
            kpVar.setTextColor(this.v0);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.d();
        }
        kp kpVar2 = this.h;
        if (kpVar2 != null) {
            kpVar2.setTextColor(this.t0);
        }
        if (this.s != null) {
            h0();
        }
        io0 io0Var = this.S;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        io0 io0Var2 = this.T;
        if (io0Var2 != null) {
            io0Var2.updateColors();
        }
        io0 io0Var3 = this.W;
        if (io0Var3 != null) {
            io0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        ArrayList arrayList = this.M;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((nq4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public void w(int i, float f, float f2, ig4 ig4Var) {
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
        s();
    }

    public final void x(boolean z) {
        e5b e5bVar = this.i0;
        if (e5bVar != null) {
            e5bVar.a(z);
        }
    }

    public final void y(boolean z) {
        boolean z2;
        m93 m93Var;
        long j;
        if (this.Q) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.Q = false;
                this.s.clearFocus();
                if (z) {
                    cn.x1(this.s);
                }
                b5b b5bVar = this.d;
                if (b5bVar != null && b5bVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    m93Var = m93.h;
                } else {
                    m93Var = m93.f;
                }
                fp0 fp0Var = this.k0;
                fp0Var.c = m93Var;
                ig4 ig4Var = fp0Var.h;
                if (ig4Var != null) {
                    ig4Var.c = m93Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                fp0Var.d = j;
                if (ig4Var != null) {
                    ig4Var.d = j;
                }
                fp0Var.a(false, N());
                s();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.M;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((nq4) arrayList.get(i)).h) {
                            searchListener.j((nq4) arrayList.get(i));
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

    public final float z(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = cn.M(6.0f);
        float M2 = cn.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        b5b b5bVar = this.d;
        float f6 = 0.0f;
        if (b5bVar != null && b5bVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        b5b b5bVar2 = this.e;
        if (b5bVar2 != null) {
            f2 = b5bVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * cn.M(12.0f);
                float V1 = cn.V1(0.85f, 1.0f, f7) * M2;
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
            f = cn.V1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float V12 = cn.V1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - G(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (V12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float d = dg9.d(1.0f, V12, M2, (width2 - max) / 2.0f);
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
        rectF.set(cn.V1(max, getSearchPillLeft(), f8), cn.V1(f4, f11, f8), cn.V1(width2, getWidth() - M, f8), cn.V1(f5, f12, f8));
        return cn.V1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
