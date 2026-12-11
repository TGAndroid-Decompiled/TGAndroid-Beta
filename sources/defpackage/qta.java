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
public class qta extends FrameLayout implements za4, nu7, bwb, v77, rz5 {
    public boolean A0;
    public tm0 B0;
    public t45 C0;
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
    public xta K;
    public int K0;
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
    public final fn V;
    public float W;
    public final ewb a;
    public tm0 a0;
    public final mta b;
    public xm0 b0;
    public final pta c;
    public jm0 c0;
    public wta d;
    public tm0 d0;
    public wta e;
    public pkc e0;
    public io f;
    public zta f0;
    public t7 g0;
    public io h;
    public final on0 h0;
    public final on0 i0;
    public final on0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public tta n;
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

    public qta(Context context, ewb ewbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        r63 r63Var = r63.h;
        this.V = new fn(this, 0L, 380L, r63Var);
        this.W = -1.0f;
        this.h0 = new on0(0, this, r63Var, 380L, false);
        this.i0 = new on0(1, this, r63Var, 380L, false);
        this.j0 = new on0(2, this, r63Var, 250L, false);
        this.l0 = true;
        this.A0 = true;
        this.D0 = -1;
        this.E0 = new RectF();
        this.F0 = new RectF();
        this.G0 = 1.0f;
        this.H0 = new Path();
        this.I0 = new RectF();
        this.K0 = -1;
        this.M0 = 1.0f;
        this.a = ewbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        pta ptaVar = new pta(this, context);
        this.c = ptaVar;
        addView(ptaVar, b1f.e(-1, -2, 51));
        mta mtaVar = new mta(this, context);
        this.b = mtaVar;
        mtaVar.setVisibility(8);
        mtaVar.setContentDescription(jh6.M0(2131754874, null));
        mtaVar.setOnClickListener(new lta(this, (byte) 0));
        addView(mtaVar, b1f.e(46, 46, 51));
    }

    public static float G(float f, float f2, float f3, int i) {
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
        int i = this.D0;
        if (i >= 0) {
            return i;
        }
        return a.getCurrentActionBarHeight();
    }

    private int getRowTop() {
        if (this.l0) {
            int i = this.K0;
            if (i >= 0) {
                return i;
            }
            return am.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        xta xtaVar = this.K;
        if (xtaVar != null) {
            return xtaVar.getSearchListener();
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
        return am.M(f);
    }

    public float getTitlePillLeft() {
        return H(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return J(this.c.a[0]);
    }

    public static float n(qta qtaVar) {
        return qtaVar.getTitlePillLeft();
    }

    public static float o(qta qtaVar) {
        return qtaVar.getTitlePillRight();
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
        marginLayoutParams.rightMargin = am.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final wta A() {
        if (this.e == null) {
            wta wtaVar = new wta(getContext(), this, true);
            this.e = wtaVar;
            View view = this.b;
            addView(wtaVar, indexOfChild(view), b1f.e(-2, -2, 53));
            io ioVar = new io(getContext(), true, true, true);
            this.f = ioVar;
            ioVar.setTextSize(am.M(18.0f));
            this.f.setTypeface(am.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, r63.h);
            addView(this.f, indexOfChild(view), b1f.e(-1, -2, 51));
            s();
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
        zr8.r(c, am.M(23.0f), 6.0f);
        this.P = c;
        rm0 c2 = tm0Var.c(this, null, false);
        c2.q(jm0Var);
        zr8.r(c2, am.M(23.0f), 6.0f);
        this.Q = c2;
        rm0 c3 = tm0Var.c(this, null, false);
        c3.q(jm0Var);
        zr8.r(c3, am.M(23.0f), 6.0f);
        this.R = c3;
        rm0 c4 = tm0Var.c(this, null, false);
        c4.q(jm0Var);
        zr8.r(c4, am.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            rm0Var = tm0Var.c(this, null, false);
            rm0Var.q(jm0Var);
            zr8.r(rm0Var, am.M(23.0f), 6.0f);
        }
        this.T = rm0Var;
        this.W = am.M(23.0f);
        invalidate();
    }

    public final tta C(int i, String str, sta staVar, rta rtaVar) {
        qta qtaVar;
        if (this.n == null) {
            Context context = getContext();
            if (staVar == null) {
                staVar = (sta) qqd.h.a();
            }
            sta staVar2 = staVar;
            if (rtaVar == null) {
                rtaVar = (rta) qqd.i.a();
            }
            qtaVar = this;
            tta ttaVar = new tta(context, qtaVar, i, str, staVar2, rtaVar);
            qtaVar.n = ttaVar;
            qtaVar.addView(ttaVar, qtaVar.indexOfChild(qtaVar.b), b1f.e(-2, 46, 53));
            qtaVar.s();
        } else {
            qtaVar = this;
        }
        return qtaVar.n;
    }

    public final wta D() {
        if (this.d == null) {
            wta wtaVar = new wta(getContext(), this, false);
            this.d = wtaVar;
            addView(wtaVar, indexOfChild(this.b), b1f.e(-2, -2, 53));
            s();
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
        addView(this.r, indexOfChild(this.b), b1f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, b1f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, b1f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, am.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, b1f.o(-2, -1));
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
        this.s.setCursorSize(am.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 26));
        this.s.addTextChangedListener(new rl6(this, (byte) 16));
        this.y.addView(this.s, b1f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(jh6.M0(2131752058, null));
        this.w.setOnClickListener(new lta(this, (byte) 1));
        this.r.addView(this.w, b1f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(jh6.M0(2131752000, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new lta(this, (byte) 2));
        addView(this.E, b1f.e(46, 46, 53));
        i0();
        t();
        q(2, this.j0.e, 0.0f, null);
    }

    public final float F(boolean z) {
        float actionModeFactor;
        tta ttaVar = this.n;
        if (ttaVar != null) {
            if (ttaVar.getVisibility() != 8 || !z) {
                tta ttaVar2 = this.n;
                if (z) {
                    actionModeFactor = ttaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * ttaVar2.getVisibleFactor();
                }
                return (am.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float H(kua kuaVar) {
        pta ptaVar;
        float width;
        float x = this.c.getX();
        if (kuaVar != null) {
            width = kuaVar.getTextStartX();
        } else {
            width = ptaVar.getWidth() / 2.0f;
        }
        return (x + width) - am.M(18.0f);
    }

    public final float J(kua kuaVar) {
        pta ptaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (kuaVar != null) {
            width = kuaVar.getTextStartX();
        } else {
            width = ptaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (kuaVar != null) {
            i = kuaVar.getSideDrawablesSize() + kuaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + am.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((bl4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        wta wtaVar = this.e;
        if (wtaVar != null && this.O) {
            this.O = false;
            wtaVar.f();
            this.i0.a(false, N());
            s();
            this.b.b(false, N());
            ru7.e().k(ru7.w4, new Object[0]);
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
        am.w1(this.s);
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
            bl4 bl4Var = (bl4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    s7Var = (s7) this.I.getChildAt(i2);
                    if (s7Var.getFilter() == bl4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                bl4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(bl4Var);
                s7Var2.setOnClickListener(new gx8(this, s7Var2, (byte) 15));
                this.I.addView(s7Var2, i, b1f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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
        t();
    }

    public final void T(xta xtaVar, t7 t7Var) {
        zta menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(xtaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.V();
            }
            t7Var.x0 = menuOverlay;
            t7Var.y0 = xtaVar;
            t7Var.U = false;
            menuOverlay.f(this, xtaVar, t7Var.getPopupLayout());
        }
    }

    public final void U(String str) {
        if (V(true, false) && str != null) {
            setSearchFieldText(str);
        }
    }

    public final boolean V(boolean z, boolean z2) {
        p7 searchListener;
        boolean z3;
        boolean z4;
        r63 r63Var;
        long j;
        wta wtaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        E();
        if (this.F != null && ((wtaVar = this.d) == null || wtaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        v();
        wta wtaVar2 = this.d;
        if (wtaVar2 != null) {
            wtaVar2.f();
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
            am.H3(this.s);
        }
        wta wtaVar3 = this.d;
        if (wtaVar3 != null && wtaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            r63Var = r63.h;
        } else {
            r63Var = r63.f;
        }
        on0 on0Var = this.h0;
        on0Var.c = r63Var;
        ab4 ab4Var = on0Var.h;
        if (ab4Var != null) {
            ab4Var.c = r63Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        on0Var.d = j;
        if (ab4Var != null) {
            ab4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        on0Var.a(true, z5);
        s();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            bl4 bl4Var = (bl4) arrayList.get(size);
            if (bl4Var.h) {
                X(bl4Var);
                return;
            }
        }
    }

    public final void X(bl4 bl4Var) {
        if (bl4Var.h && this.J.remove(bl4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(bl4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        ewb ewbVar = this.a;
        if (!z) {
            this.p0 = jwb.w0(jwb.G6, ewbVar);
        }
        if (!this.w0) {
            this.q0 = jwb.w0(jwb.y6, ewbVar);
        }
        if (!this.x0) {
            this.r0 = jwb.w0(jwb.G6, ewbVar);
        }
        this.s0 = jwb.w0(jwb.G6, ewbVar);
        if (!this.y0) {
            this.t0 = jwb.w0(jwb.i6, ewbVar);
        }
        this.u0 = jwb.w0(jwb.i6, ewbVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = jh6.E(i, ' ');
        A();
        io ioVar = this.f;
        if (z && N() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        ioVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(zta ztaVar, t7 t7Var) {
        this.f0 = ztaVar;
        this.g0 = t7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
        if (this.N0 == f && this.O0 == i && this.P0 == i2) {
            return;
        }
        this.N0 = f;
        this.O0 = i;
        this.P0 = i2;
        r();
        invalidate();
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        if (t7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = am.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            y(rectF);
            return true;
        }
        float M2 = am.M(23.0f);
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
        this.y0 = true;
        this.t0 = i;
        updateColors();
    }

    @Override
    public final void d(pz5 pz5Var) {
        tta ttaVar;
        if (this.P != null) {
            mta mtaVar = this.b;
            if (mtaVar.getVisibility() == 0 && mtaVar.getAlpha() > 0.0f) {
                p(mtaVar, pz5Var);
            }
        }
        if (this.R != null && (ttaVar = this.n) != null && ttaVar.c == sta.a && ttaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, pz5Var);
        }
        rm0 rm0Var = this.Q;
        RectF rectF = this.I0;
        if (rm0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            pz5Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            pz5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof rm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((rm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                pz5Var.a(this.H0);
            }
        }
    }

    public final void d0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.s4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        zta ztaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        tta ttaVar;
        this.n0 = this.o0;
        int M = am.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            mta mtaVar = this.b;
            if (mtaVar.getVisibility() == 0 && mtaVar.getAlpha() > 0.0f) {
                float width = (mtaVar.getWidth() / 2.0f) + mtaVar.getX();
                float height = (mtaVar.getHeight() / 2.0f) + mtaVar.getY();
                float scaleX = mtaVar.getScaleX() * (mtaVar.getWidth() / 2.0f);
                float scaleY = mtaVar.getScaleY() * (mtaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (mtaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (ttaVar = this.n) != null && ttaVar.c == sta.a && ttaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float G = G(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float G2 = G(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (G - scaleX2)) - M, ((int) (G2 - scaleY2)) - M, ((int) (G + scaleX2)) + M, ((int) (G2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        pta ptaVar = this.c;
        Runnable runnable = ptaVar.h;
        int[] iArr = ptaVar.r;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (ptaVar.getVisibility() == 0) {
                f3 = ptaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                kua kuaVar = ptaVar.a[i];
                if (kuaVar != null && kuaVar.getVisibility() == 0) {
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
                    float alpha = kuaVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (H(kuaVar) * f10) + f8;
                        f9 = (J(kuaVar) * f10) + f9;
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
                zta ztaVar2 = this.f0;
                if (ztaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && ztaVar2 != null && ztaVar2.getGlassAlpha() >= 1.0f) {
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
                if (z3 && (ztaVar = this.f0) != null && ztaVar.getGlassAlpha() >= 1.0f) {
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

    @Override
    public final boolean f(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    public final void f0(int i, Runnable runnable) {
        pta ptaVar = this.c;
        ptaVar.h = runnable;
        invalidate();
        if (ptaVar.n == i && ptaVar.r[0] == i) {
            return;
        }
        ptaVar.n = i;
        ptaVar.a(0);
        ptaVar.requestLayout();
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e != null && !this.O) {
            this.O = true;
            wta wtaVar = this.d;
            if (wtaVar != null) {
                wtaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.N) {
                am.w1(n7Var);
            }
            this.i0.a(true, N());
            s();
            this.b.b(true, N());
            ru7.e().k(ru7.w4, new Object[0]);
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public wta getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public io getActionModeTitle() {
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
            return jm0Var.b2();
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

    public tta getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public wta getMenu() {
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

    public zta getMenuOverlay() {
        pkc pkcVar = this.e0;
        if (pkcVar != null) {
            return (zta) pkcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override
    public ewb getMenuResourcesProvider() {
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
        kua kuaVar;
        if (this.f0 != null && this.g0 == null && (kuaVar = this.c.a[0]) != null) {
            return kuaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public zta getOpenMenuOverlay() {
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

    public kua getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        kua kuaVar = this.c.a[0];
        if (kuaVar != null) {
            charSequence = kuaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        pta ptaVar = this.c;
        ptaVar.c(0);
        return ptaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public kua getTitleTextView() {
        return this.c.a[0];
    }

    public kua getTitleTextView2() {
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
        zta ztaVar = this.f0;
        if (ztaVar != null) {
            ztaVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = jwb.G6;
        ewb ewbVar = this.a;
        n7Var.setTextColor(jwb.w0(i, ewbVar));
        this.x.setTextColor(jwb.w0(i, ewbVar));
        this.s.setHintTextColor(jwb.w0(jwb.H6, ewbVar));
        this.s.setCursorColor(jwb.w0(i, ewbVar));
        this.s.setHighlightColor(jwb.w0(jwb.lg, ewbVar));
        this.s.setHandlesColor(jwb.w0(jwb.mg, ewbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(jwb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(jwb.f0(this.t0, 1, -1));
    }

    @Override
    public final boolean j(t7 t7Var) {
        if (t7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final rm0 k(zta ztaVar) {
        tm0 tm0Var = this.B0;
        if (tm0Var == null) {
            tm0Var = this.a0;
        }
        if (tm0Var == null) {
            return null;
        }
        rm0 c = tm0Var.c(ztaVar, null, false);
        c.q(this.b0);
        zr8.r(c, am.M(23.0f), 6.0f);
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
        ru7.e().b(this, ru7.s4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        ru7.e().n(this, ru7.s4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int g;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        if (this.N0 > 0.0f) {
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
                    g = i7 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                } else {
                    int i9 = layoutParams.leftMargin;
                    if (absoluteGravity == 1) {
                        g = zr8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (zr8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (zr8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        int size = View.MeasureSpec.getSize(i);
        int rowTop = getRowTop();
        int rowHeight = getRowHeight();
        int i4 = rowTop + rowHeight + this.m0;
        mta mtaVar = this.b;
        boolean z2 = true;
        if (((Drawable) mtaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - am.M(46.0f)) / 2) + rowTop;
        e0(mtaVar, am.M(6.0f), M3, 0);
        wta wtaVar = this.d;
        float f2 = 0.0f;
        if (wtaVar != null && wtaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float F = F(true);
        if (z) {
            M = am.M(64.0f);
        } else {
            M = am.M(18.0f);
        }
        int max = Math.max(M, this.J0);
        if (f <= 0.0f && F <= 0.0f) {
            M2 = am.M(18.0f);
        } else {
            M2 = ((int) (f + F)) + am.M(18.0f);
        }
        int max2 = Math.max(M2, this.J0);
        pta ptaVar = this.c;
        if (ptaVar.e != max || ptaVar.f != max2) {
            ptaVar.e = max;
            ptaVar.f = max2;
            ptaVar.requestLayout();
        }
        e0(ptaVar, 0, rowTop, 0);
        ptaVar.getLayoutParams().height = rowHeight;
        wta wtaVar2 = this.d;
        if (wtaVar2 != null) {
            e0(wtaVar2, 0, rowTop, am.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        wta wtaVar3 = this.e;
        if (wtaVar3 != null) {
            e0(wtaVar3, 0, rowTop, am.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            wta wtaVar4 = this.e;
            if (wtaVar4 != null) {
                f2 = wtaVar4.getTargetPillWidth();
            }
            int M4 = am.M(18.0f) + ((int) f2);
            io ioVar = this.h;
            if (ioVar == null || ioVar.getTag() == null) {
                z2 = false;
            }
            io ioVar2 = this.f;
            if (z2) {
                int i5 = (rowHeight / 2) + rowTop;
                e0(ioVar2, am.M(66.0f), i5 - am.M(22.0f), M4);
                this.f.getLayoutParams().height = am.M(22.0f);
                e0(this.h, am.M(66.0f), am.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = am.M(18.0f);
            } else {
                e0(ioVar2, am.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = am.M(6.0f);
            if (this.G) {
                i3 = am.M(52.0f);
            } else {
                i3 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M3, am.M(6.0f));
        }
        tta ttaVar = this.n;
        if (ttaVar != null) {
            e0(ttaVar, 0, M3, am.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, pz5 pz5Var) {
        float G = G(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float G2 = G(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(G - scaleX, G2 - scaleY, G + scaleX, G2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        pz5Var.a(this.H0);
    }

    @Override
    public void q(int i, float f, float f2, ab4 ab4Var) {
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
        s();
    }

    public final void r() {
        float f;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        tta ttaVar = this.n;
        if (ttaVar.c == sta.a) {
            f = 0.6f;
        } else {
            visibleFactor = ttaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float U1 = am.U1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = am.M(46.0f);
            U1 *= am.U1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            tta ttaVar2 = this.n;
            ttaVar2.setPivotX(ttaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(am.U1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            tta ttaVar3 = this.n;
            ttaVar3.setPivotX(ttaVar3.getWidth() / 2.0f);
            tta ttaVar4 = this.n;
            ttaVar4.setPivotY(ttaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(U1);
        this.n.setScaleY(U1);
    }

    public final void s() {
        float f;
        wta wtaVar;
        wta wtaVar2;
        float f2;
        wta wtaVar3;
        wta wtaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float U1 = am.U1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        pta ptaVar = this.c;
        a0(ptaVar, this.M0 * f5);
        ptaVar.setScaleX(U1);
        ptaVar.setScaleY(U1);
        r();
        wta wtaVar5 = this.d;
        int i = 0;
        if (wtaVar5 != null) {
            wtaVar5.setTranslationX(-F(false));
            a0(this.d, f5);
            float U12 = am.U1(0.7f, 1.0f, f5);
            this.d.setPivotX(wtaVar3.getWidth() - am.M(19.0f));
            this.d.setPivotY(wtaVar4.getHeight() / 2.0f);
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
                    ((hk9) ((nta) childAt)).setSearchCloseMorph(f2);
                    if (this.G) {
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
        wta wtaVar6 = this.e;
        if (wtaVar6 != null) {
            a0(wtaVar6, actionModeFactor);
            float U13 = am.U1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(wtaVar.getWidth() - am.M(19.0f));
            this.e.setPivotY(wtaVar2.getHeight() / 2.0f);
            this.e.setScaleX(U13);
            this.e.setScaleY(U13);
        }
        io ioVar = this.f;
        if (ioVar != null) {
            a0(ioVar, actionModeFactor);
            this.f.setTranslationX((-am.M(16.0f)) * f3);
        }
        io ioVar2 = this.h;
        if (ioVar2 != null) {
            a0(ioVar2, actionModeFactor);
            this.h.setTranslationX((-am.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.E.setScaleX(am.U1(0.5f, 1.0f, f));
            this.E.setScaleY(am.U1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        mta mtaVar = this.b;
        if (((Drawable) mtaVar.b) != null) {
            mtaVar.setVisibility(0);
            mtaVar.setAlpha(1.0f);
            mtaVar.setScaleX(1.0f);
            mtaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            mtaVar.setVisibility(i);
            mtaVar.setAlpha(actionModeFactor);
            mtaVar.setScaleX(am.U1(0.6f, 1.0f, actionModeFactor));
            mtaVar.setScaleY(am.U1(0.6f, 1.0f, actionModeFactor));
        }
        mtaVar.invalidate();
        invalidate();
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.k0 = d6Var;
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
        mta mtaVar = this.b;
        Drawable drawable = (Drawable) mtaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        ab4 ab4Var = (ab4) mtaVar.f;
        if (drawable != null && ((qta) mtaVar.h).N()) {
            mtaVar.c(mutate);
            mtaVar.c = (Drawable) mtaVar.b;
            ab4Var.c(0.0f);
            ab4Var.a(1.0f);
        } else {
            mtaVar.c(mutate);
        }
        if (!z) {
            s();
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
        wta wtaVar = this.d;
        if (wtaVar != null) {
            wtaVar.setEnabled(z);
        }
        tta ttaVar = this.n;
        if (ttaVar != null) {
            ttaVar.setEnabled(z);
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
        t45 t45Var = this.C0;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(pkc pkcVar) {
        this.e0 = pkcVar;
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
        if (view != null && !(view instanceof nta)) {
            ih6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((hk9) ((nta) view2)).setSearchCloseMorph(0.0f);
            a0(this.F, 1.0f);
        }
        this.F = view;
        s();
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
        t();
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

    public void setSearchFilter(bl4 bl4Var) {
        E();
        this.J.add(bl4Var);
        S();
    }

    public void setSearchItem(xta xtaVar) {
        if (xtaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = xtaVar;
    }

    public void setStatusBarInset(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            requestLayout();
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.d(charSequence);
    }

    public void setSubtitleAnimated(CharSequence charSequence) {
        if (!N()) {
            setSubtitle(charSequence);
            return;
        }
        pta ptaVar = this.c;
        kua kuaVar = ptaVar.b;
        if (kuaVar != null && kuaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(ptaVar.d, charSequence)) {
            ptaVar.d = charSequence;
            kua kuaVar2 = ptaVar.c;
            if (kuaVar2 == null) {
                kuaVar2 = ptaVar.b();
                ptaVar.c = kuaVar2;
            }
            kua kuaVar3 = ptaVar.b;
            ptaVar.b = kuaVar2;
            ptaVar.c = kuaVar3;
            kuaVar2.animate().cancel();
            ptaVar.b.l(charSequence, false);
            ptaVar.b.setVisibility(0);
            ptaVar.b.setAlpha(0.0f);
            ptaVar.b.setTranslationY(am.M(6.0f));
            ViewPropertyAnimator duration = ptaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            kuaVar3.animate().cancel();
            kuaVar3.animate().alpha(0.0f).translationY(-am.M(6.0f)).setDuration(380L).setInterpolator(r63Var).withEndAction(new ota(kuaVar3, (byte) 0)).start();
            ptaVar.requestLayout();
        } else if (!TextUtils.equals(ptaVar.d, charSequence)) {
            ptaVar.d(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        pta ptaVar = this.c;
        int i = 0;
        ptaVar.c(0);
        kua[] kuaVarArr = ptaVar.a;
        kua kuaVar = kuaVarArr[1];
        if (kuaVar != null) {
            kuaVar.animate().cancel();
            kuaVarArr[1].setVisibility(8);
        }
        kuaVarArr[0].animate().cancel();
        kuaVarArr[0].setAlpha(1.0f);
        kuaVarArr[0].setTranslationY(0.0f);
        kuaVarArr[0].k(charSequence);
        kua kuaVar2 = kuaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        kuaVar2.setVisibility(i);
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.f();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            B();
        }
    }

    public void setTitleMinSideInset(int i) {
        if (this.J0 != i) {
            this.J0 = i;
            requestLayout();
        }
    }

    public void setTitlesAlpha(float f) {
        if (this.M0 != f) {
            this.M0 = f;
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
        if (!N() || !this.N) {
            z2 = false;
        }
        this.j0.a(z, z2);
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
        Y();
        this.c.f();
        this.b.d();
        wta wtaVar = this.d;
        if (wtaVar != null) {
            wtaVar.h();
        }
        wta wtaVar2 = this.e;
        if (wtaVar2 != null) {
            wtaVar2.h();
        }
        io ioVar = this.f;
        if (ioVar != null) {
            ioVar.setTextColor(this.s0);
        }
        tta ttaVar = this.n;
        if (ttaVar != null) {
            ttaVar.d();
        }
        io ioVar2 = this.h;
        if (ioVar2 != null) {
            ioVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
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
            if (((bl4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public final void w(boolean z) {
        zta ztaVar = this.f0;
        if (ztaVar != null) {
            ztaVar.a(z);
        }
    }

    public final void x(boolean z) {
        boolean z2;
        r63 r63Var;
        long j;
        if (this.N) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    am.w1(this.s);
                }
                wta wtaVar = this.d;
                if (wtaVar != null && wtaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    r63Var = r63.h;
                } else {
                    r63Var = r63.f;
                }
                on0 on0Var = this.h0;
                on0Var.c = r63Var;
                ab4 ab4Var = on0Var.h;
                if (ab4Var != null) {
                    ab4Var.c = r63Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                on0Var.d = j;
                if (ab4Var != null) {
                    ab4Var.d = j;
                }
                on0Var.a(false, N());
                s();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((bl4) arrayList.get(i)).h) {
                            searchListener.j((bl4) arrayList.get(i));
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
        int M = am.M(6.0f);
        float M2 = am.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        wta wtaVar = this.d;
        float f6 = 0.0f;
        if (wtaVar != null && wtaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        wta wtaVar2 = this.e;
        if (wtaVar2 != null) {
            f2 = wtaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * am.M(12.0f);
                float U1 = am.U1(0.85f, 1.0f, f7) * M2;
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
            f = am.U1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float U12 = am.U1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - F(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (U12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = xz6.B(1.0f, U12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = M2 * U12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(am.U1(max, getSearchPillLeft(), f8), am.U1(f4, f11, f8), am.U1(width2, getWidth() - M, f8), am.U1(f5, f12, f8));
        return am.U1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean z(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = am.M(6.0f);
            float M3 = am.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                hk9 hk9Var = (hk9) ((nta) view);
                float M4 = am.M(6.0f);
                rectF.set(M4, M4, hk9Var.getWidth() - M, hk9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(am.U1(rectF.left, f, actionModeFactor), am.U1(rectF.top, rowHeight - M3, actionModeFactor), am.U1(rectF.right, width, actionModeFactor), am.U1(rectF.bottom, rowHeight + M3, actionModeFactor));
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
    public final void I(float f, int i) {
    }
}
