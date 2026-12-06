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
public class ata extends FrameLayout implements wa4, ut7, kvb, d77, py5 {
    public boolean A0;
    public nm0 B0;
    public o35 C0;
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
    public hta K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public lm0 P;
    public int P0;
    public lm0 Q;
    public lm0 R;
    public lm0 S;
    public lm0 T;
    public boolean U;
    public final zm V;
    public float W;
    public final nvb a;
    public nm0 a0;
    public final wsa b;
    public rm0 b0;
    public final zsa c;
    public dm0 c0;
    public gta d;
    public nm0 d0;
    public gta e;
    public ekc e0;
    public ao f;
    public jta f0;
    public t7 g0;
    public ao h;
    public final in0 h0;
    public final in0 i0;
    public final in0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public dta n;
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
    public dm0 z0;

    public ata(Context context, nvb nvbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        n63 n63Var = n63.h;
        this.V = new zm(this, 0L, 380L, n63Var);
        this.W = -1.0f;
        this.h0 = new in0(0, this, n63Var, 380L, false);
        this.i0 = new in0(1, this, n63Var, 380L, false);
        this.j0 = new in0(2, this, n63Var, 250L, false);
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
        this.a = nvbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        zsa zsaVar = new zsa(this, context);
        this.c = zsaVar;
        addView(zsaVar, n0f.e(-1, -2, 51));
        wsa wsaVar = new wsa(this, context);
        this.b = wsaVar;
        wsaVar.setVisibility(8);
        wsaVar.setContentDescription(fg6.M0(2131754874, null));
        wsaVar.setOnClickListener(new vsa(this, (byte) 0));
        addView(wsaVar, n0f.e(46, 46, 51));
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
            return ul.m;
        }
        return 0;
    }

    public p7 getSearchListener() {
        hta htaVar = this.K;
        if (htaVar != null) {
            return htaVar.getSearchListener();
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
        return ul.M(f);
    }

    public float getTitlePillLeft() {
        return H(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return I(this.c.a[0]);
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
        marginLayoutParams.rightMargin = ul.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final gta A() {
        if (this.e == null) {
            gta gtaVar = new gta(getContext(), this, true);
            this.e = gtaVar;
            View view = this.b;
            addView(gtaVar, indexOfChild(view), n0f.e(-2, -2, 53));
            ao aoVar = new ao(getContext(), true, true, true);
            this.f = aoVar;
            aoVar.setTextSize(ul.M(18.0f));
            this.f.setTypeface(ul.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, n63.h);
            addView(this.f, indexOfChild(view), n0f.e(-1, -2, 51));
            s();
        }
        return this.e;
    }

    public final void B() {
        nm0 nm0Var = this.d0;
        if (nm0Var == null) {
            nm0Var = this.a0;
        }
        if (nm0Var == null) {
            return;
        }
        dm0 dm0Var = this.c0;
        if (dm0Var == null) {
            dm0Var = this.b0;
        }
        lm0 lm0Var = null;
        lm0 c = nm0Var.c(this, null, false);
        c.q(dm0Var);
        er8.r(c, ul.M(23.0f), 6.0f);
        this.P = c;
        lm0 c2 = nm0Var.c(this, null, false);
        c2.q(dm0Var);
        er8.r(c2, ul.M(23.0f), 6.0f);
        this.Q = c2;
        lm0 c3 = nm0Var.c(this, null, false);
        c3.q(dm0Var);
        er8.r(c3, ul.M(23.0f), 6.0f);
        this.R = c3;
        lm0 c4 = nm0Var.c(this, null, false);
        c4.q(dm0Var);
        er8.r(c4, ul.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            lm0Var = nm0Var.c(this, null, false);
            lm0Var.q(dm0Var);
            er8.r(lm0Var, ul.M(23.0f), 6.0f);
        }
        this.T = lm0Var;
        this.W = ul.M(23.0f);
        invalidate();
    }

    public final dta C(int i, String str, cta ctaVar, bta btaVar) {
        ata ataVar;
        if (this.n == null) {
            Context context = getContext();
            if (ctaVar == null) {
                ctaVar = (cta) eqd.i.a();
            }
            cta ctaVar2 = ctaVar;
            if (btaVar == null) {
                btaVar = (bta) eqd.j.a();
            }
            ataVar = this;
            dta dtaVar = new dta(context, ataVar, i, str, ctaVar2, btaVar);
            ataVar.n = dtaVar;
            ataVar.addView(dtaVar, ataVar.indexOfChild(ataVar.b), n0f.e(-2, 46, 53));
            ataVar.s();
        } else {
            ataVar = this;
        }
        return ataVar.n;
    }

    public final gta D() {
        if (this.d == null) {
            gta gtaVar = new gta(getContext(), this, false);
            this.d = gtaVar;
            addView(gtaVar, indexOfChild(this.b), n0f.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), n0f.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, n0f.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, n0f.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, ul.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, n0f.o(-2, -1));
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
        this.s.setCursorSize(ul.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new t6(this, (byte) 24));
        this.s.addTextChangedListener(new fm6(this, (byte) 14));
        this.y.addView(this.s, n0f.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(fg6.M0(2131752057, null));
        this.w.setOnClickListener(new vsa(this, (byte) 1));
        this.r.addView(this.w, n0f.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(fg6.M0(2131751999, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new vsa(this, (byte) 2));
        addView(this.E, n0f.e(46, 46, 53));
        i0();
        t();
        q(2, this.j0.e, 0.0f, null);
    }

    public final float F(boolean z) {
        float actionModeFactor;
        dta dtaVar = this.n;
        if (dtaVar != null) {
            if (dtaVar.getVisibility() != 8 || !z) {
                dta dtaVar2 = this.n;
                if (z) {
                    actionModeFactor = dtaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * dtaVar2.getVisibleFactor();
                }
                return (ul.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float H(tta ttaVar) {
        zsa zsaVar;
        float width;
        float x = this.c.getX();
        if (ttaVar != null) {
            width = ttaVar.getTextStartX();
        } else {
            width = zsaVar.getWidth() / 2.0f;
        }
        return (x + width) - ul.M(18.0f);
    }

    public final float I(tta ttaVar) {
        zsa zsaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (ttaVar != null) {
            width = ttaVar.getTextStartX();
        } else {
            width = zsaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (ttaVar != null) {
            i = ttaVar.getSideDrawablesSize() + ttaVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + ul.M(18.0f);
    }

    public final boolean K() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((xk4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void L() {
        gta gtaVar = this.e;
        if (gtaVar != null && this.O) {
            this.O = false;
            gtaVar.f();
            this.i0.a(false, N());
            s();
            this.b.b(false, N());
            yt7.e().k(yt7.w4, new Object[0]);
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
        ul.v1(this.s);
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
            xk4 xk4Var = (xk4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    s7Var = (s7) this.I.getChildAt(i2);
                    if (s7Var.getFilter() == xk4Var) {
                        break;
                    }
                    i2++;
                } else {
                    s7Var = null;
                    break;
                }
            }
            if (s7Var == null) {
                xk4Var.getClass();
                s7 s7Var2 = new s7(getContext(), this.a);
                s7Var2.setData(xk4Var);
                s7Var2.setOnClickListener(new x39(this, s7Var2, (byte) 14));
                this.I.addView(s7Var2, i, n0f.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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

    public final void T(hta htaVar, t7 t7Var) {
        jta menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            t7Var.U(null, null);
        } else if (menuOverlay.d(htaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            t7Var.z();
            q7 q7Var = t7Var.R;
            if (q7Var != null) {
                q7Var.Q();
            }
            t7Var.x0 = menuOverlay;
            t7Var.y0 = htaVar;
            t7Var.U = false;
            menuOverlay.f(this, htaVar, t7Var.getPopupLayout());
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
        n63 n63Var;
        long j;
        gta gtaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        E();
        if (this.F != null && ((gtaVar = this.d) == null || gtaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        v();
        gta gtaVar2 = this.d;
        if (gtaVar2 != null) {
            gtaVar2.f();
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
            ul.G3(this.s);
        }
        gta gtaVar3 = this.d;
        if (gtaVar3 != null && gtaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            n63Var = n63.h;
        } else {
            n63Var = n63.f;
        }
        in0 in0Var = this.h0;
        in0Var.c = n63Var;
        xa4 xa4Var = in0Var.h;
        if (xa4Var != null) {
            xa4Var.c = n63Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        in0Var.d = j;
        if (xa4Var != null) {
            xa4Var.d = j;
        }
        if (z2 && N()) {
            z5 = true;
        }
        in0Var.a(true, z5);
        s();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xk4 xk4Var = (xk4) arrayList.get(size);
            if (xk4Var.h) {
                X(xk4Var);
                return;
            }
        }
    }

    public final void X(xk4 xk4Var) {
        if (xk4Var.h && this.J.remove(xk4Var)) {
            S();
        }
        p7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(xk4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        nvb nvbVar = this.a;
        if (!z) {
            this.p0 = svb.w0(svb.G6, nvbVar);
        }
        if (!this.w0) {
            this.q0 = svb.w0(svb.y6, nvbVar);
        }
        if (!this.x0) {
            this.r0 = svb.w0(svb.G6, nvbVar);
        }
        this.s0 = svb.w0(svb.G6, nvbVar);
        if (!this.y0) {
            this.t0 = svb.w0(svb.i6, nvbVar);
        }
        this.u0 = svb.w0(svb.i6, nvbVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = fg6.E(i, ' ');
        A();
        ao aoVar = this.f;
        if (z && N() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        aoVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(jta jtaVar, t7 t7Var) {
        this.f0 = jtaVar;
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
            float M = ul.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (t7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            y(rectF);
            return true;
        }
        float M2 = ul.M(23.0f);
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
    public final boolean d() {
        return true;
    }

    public final void d0(int i, boolean z) {
        this.x0 = true;
        this.r0 = i;
        updateColors();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.s4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        jta jtaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        dta dtaVar;
        this.n0 = this.o0;
        int M = ul.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            wsa wsaVar = this.b;
            if (wsaVar.getVisibility() == 0 && wsaVar.getAlpha() > 0.0f) {
                float width = (wsaVar.getWidth() / 2.0f) + wsaVar.getX();
                float height = (wsaVar.getHeight() / 2.0f) + wsaVar.getY();
                float scaleX = wsaVar.getScaleX() * (wsaVar.getWidth() / 2.0f);
                float scaleY = wsaVar.getScaleY() * (wsaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (wsaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (dtaVar = this.n) != null && dtaVar.c == cta.a && dtaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float G = G(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float G2 = G(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (G - scaleX2)) - M, ((int) (G2 - scaleY2)) - M, ((int) (G + scaleX2)) + M, ((int) (G2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        zsa zsaVar = this.c;
        Runnable runnable = zsaVar.f;
        int[] iArr = zsaVar.n;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (zsaVar.getVisibility() == 0) {
                f3 = zsaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                tta ttaVar = zsaVar.a[i];
                if (ttaVar != null && ttaVar.getVisibility() == 0) {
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
                    float alpha = ttaVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (H(ttaVar) * f10) + f8;
                        f9 = (I(ttaVar) * f10) + f9;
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
                lm0 lm0Var = this.T;
                jta jtaVar2 = this.f0;
                if (jtaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && jtaVar2 != null && jtaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                lm0Var.setAlpha(i2);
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
                lm0 lm0Var2 = this.Q;
                int i3 = (int) (y * f * this.G0);
                if (z3 && (jtaVar = this.f0) != null && jtaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                lm0Var2.setAlpha(i3);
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
    public final boolean e(t7 t7Var) {
        if (t7Var == null) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(ny5 ny5Var) {
        dta dtaVar;
        if (this.P != null) {
            wsa wsaVar = this.b;
            if (wsaVar.getVisibility() == 0 && wsaVar.getAlpha() > 0.0f) {
                p(wsaVar, ny5Var);
            }
        }
        if (this.R != null && (dtaVar = this.n) != null && dtaVar.c == cta.a && dtaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, ny5Var);
        }
        lm0 lm0Var = this.Q;
        RectF rectF = this.I0;
        if (lm0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            ny5Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            ny5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!O(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof lm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((lm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                ny5Var.a(this.H0);
            }
        }
    }

    public final void f0(int i, Runnable runnable) {
        zsa zsaVar = this.c;
        zsaVar.f = runnable;
        invalidate();
        if (zsaVar.h == i && zsaVar.n[0] == i) {
            return;
        }
        zsaVar.h = i;
        zsaVar.a(0);
        zsaVar.requestLayout();
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e != null && !this.O) {
            this.O = true;
            gta gtaVar = this.d;
            if (gtaVar != null) {
                gtaVar.f();
            }
            n7 n7Var = this.s;
            if (n7Var != null && this.N) {
                ul.v1(n7Var);
            }
            this.i0.a(true, N());
            s();
            this.b.b(true, N());
            yt7.e().k(yt7.w4, new Object[0]);
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public gta getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public ao getActionModeTitle() {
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
        dm0 dm0Var = this.c0;
        if (dm0Var == null) {
            dm0Var = this.b0;
        }
        if (dm0Var != null) {
            return dm0Var.a2();
        }
        return 0;
    }

    @Override
    public dm0 getButtonsGlassColorProvider() {
        dm0 dm0Var = this.c0;
        if (dm0Var != null) {
            return dm0Var;
        }
        return this.b0;
    }

    public dta getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public gta getMenu() {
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
    public dm0 getMenuGlassColorProvider() {
        dm0 dm0Var = this.z0;
        if (dm0Var != null) {
            return dm0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public jta getMenuOverlay() {
        ekc ekcVar = this.e0;
        if (ekcVar != null) {
            return (jta) ekcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override
    public nvb getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public View getMenuView() {
        tta ttaVar;
        if (this.f0 != null && this.g0 == null && (ttaVar = this.c.a[0]) != null) {
            return ttaVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public jta getOpenMenuOverlay() {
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

    public tta getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        tta ttaVar = this.c.a[0];
        if (ttaVar != null) {
            charSequence = ttaVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        zsa zsaVar = this.c;
        zsaVar.c(0);
        return zsaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public tta getTitleTextView() {
        return this.c.a[0];
    }

    public tta getTitleTextView2() {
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
        lm0 lm0Var = this.P;
        if (lm0Var != null) {
            lm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        lm0 lm0Var2 = this.T;
        if (lm0Var2 != null) {
            lm0Var2.updateColors();
        }
        invalidate();
        jta jtaVar = this.f0;
        if (jtaVar != null) {
            jtaVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        n7 n7Var = this.s;
        int i = svb.G6;
        nvb nvbVar = this.a;
        n7Var.setTextColor(svb.w0(i, nvbVar));
        this.x.setTextColor(svb.w0(i, nvbVar));
        this.s.setHintTextColor(svb.w0(svb.H6, nvbVar));
        this.s.setCursorColor(svb.w0(i, nvbVar));
        this.s.setHighlightColor(svb.w0(svb.lg, nvbVar));
        this.s.setHandlesColor(svb.w0(svb.mg, nvbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(svb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(svb.f0(this.t0, 1, -1));
    }

    @Override
    public final boolean j(t7 t7Var) {
        if (t7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final lm0 k(jta jtaVar) {
        nm0 nm0Var = this.B0;
        if (nm0Var == null) {
            nm0Var = this.a0;
        }
        if (nm0Var == null) {
            return null;
        }
        lm0 c = nm0Var.c(jtaVar, null, false);
        c.q(this.b0);
        er8.r(c, ul.M(23.0f), 6.0f);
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
        yt7.e().b(this, yt7.s4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        yt7.e().n(this, yt7.s4);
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
                        g = er8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (er8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (er8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        wsa wsaVar = this.b;
        boolean z2 = true;
        if (((Drawable) wsaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - ul.M(46.0f)) / 2) + rowTop;
        e0(wsaVar, ul.M(6.0f), M3, 0);
        gta gtaVar = this.d;
        float f2 = 0.0f;
        if (gtaVar != null && gtaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float F = F(true);
        if (z) {
            M = ul.M(64.0f);
        } else {
            M = ul.M(18.0f);
        }
        if (f <= 0.0f && F <= 0.0f) {
            M2 = 0;
        } else {
            M2 = ul.M(18.0f) + ((int) (f + F));
        }
        int max = Math.max(Math.max(M, M2), this.J0);
        zsa zsaVar = this.c;
        if (zsaVar.e != max) {
            zsaVar.e = max;
            zsaVar.requestLayout();
        }
        e0(zsaVar, 0, rowTop, 0);
        zsaVar.getLayoutParams().height = rowHeight;
        gta gtaVar2 = this.d;
        if (gtaVar2 != null) {
            e0(gtaVar2, 0, rowTop, ul.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        gta gtaVar3 = this.e;
        if (gtaVar3 != null) {
            e0(gtaVar3, 0, rowTop, ul.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            gta gtaVar4 = this.e;
            if (gtaVar4 != null) {
                f2 = gtaVar4.getTargetPillWidth();
            }
            int M4 = ul.M(18.0f) + ((int) f2);
            ao aoVar = this.h;
            if (aoVar == null || aoVar.getTag() == null) {
                z2 = false;
            }
            ao aoVar2 = this.f;
            if (z2) {
                int i5 = (rowHeight / 2) + rowTop;
                e0(aoVar2, ul.M(66.0f), i5 - ul.M(22.0f), M4);
                this.f.getLayoutParams().height = ul.M(22.0f);
                e0(this.h, ul.M(66.0f), ul.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = ul.M(18.0f);
            } else {
                e0(aoVar2, ul.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = ul.M(6.0f);
            if (this.G) {
                i3 = ul.M(52.0f);
            } else {
                i3 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M3, ul.M(6.0f));
        }
        dta dtaVar = this.n;
        if (dtaVar != null) {
            e0(dtaVar, 0, M3, ul.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, ny5 ny5Var) {
        float G = G(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float G2 = G(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(G - scaleX, G2 - scaleY, G + scaleX, G2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        ny5Var.a(this.H0);
    }

    @Override
    public void q(int i, float f, float f2, xa4 xa4Var) {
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
        dta dtaVar = this.n;
        if (dtaVar.c == cta.a) {
            f = 0.6f;
        } else {
            visibleFactor = dtaVar.getShownFactor() * actionModeFactor;
            f = 0.8f;
        }
        float T1 = ul.T1(f, 1.0f, visibleFactor);
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = ul.M(46.0f);
            T1 *= ul.T1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            dta dtaVar2 = this.n;
            dtaVar2.setPivotX(dtaVar2.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(ul.T1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            dta dtaVar3 = this.n;
            dtaVar3.setPivotX(dtaVar3.getWidth() / 2.0f);
            dta dtaVar4 = this.n;
            dtaVar4.setPivotY(dtaVar4.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(T1);
        this.n.setScaleY(T1);
    }

    public final void s() {
        float f;
        gta gtaVar;
        gta gtaVar2;
        float f2;
        gta gtaVar3;
        gta gtaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float T1 = ul.T1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        zsa zsaVar = this.c;
        a0(zsaVar, this.M0 * f5);
        zsaVar.setScaleX(T1);
        zsaVar.setScaleY(T1);
        r();
        gta gtaVar5 = this.d;
        int i = 0;
        if (gtaVar5 != null) {
            gtaVar5.setTranslationX(-F(false));
            a0(this.d, f5);
            float T12 = ul.T1(0.7f, 1.0f, f5);
            this.d.setPivotX(gtaVar3.getWidth() - ul.M(19.0f));
            this.d.setPivotY(gtaVar4.getHeight() / 2.0f);
            this.d.setScaleX(T12);
            this.d.setScaleY(T12);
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
                    ((sj9) ((xsa) childAt)).setSearchCloseMorph(f2);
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
        gta gtaVar6 = this.e;
        if (gtaVar6 != null) {
            a0(gtaVar6, actionModeFactor);
            float T13 = ul.T1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(gtaVar.getWidth() - ul.M(19.0f));
            this.e.setPivotY(gtaVar2.getHeight() / 2.0f);
            this.e.setScaleX(T13);
            this.e.setScaleY(T13);
        }
        ao aoVar = this.f;
        if (aoVar != null) {
            a0(aoVar, actionModeFactor);
            this.f.setTranslationX((-ul.M(16.0f)) * f3);
        }
        ao aoVar2 = this.h;
        if (aoVar2 != null) {
            a0(aoVar2, actionModeFactor);
            this.h.setTranslationX((-ul.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.E.setScaleX(ul.T1(0.5f, 1.0f, f));
            this.E.setScaleY(ul.T1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        wsa wsaVar = this.b;
        if (((Drawable) wsaVar.b) != null) {
            wsaVar.setVisibility(0);
            wsaVar.setAlpha(1.0f);
            wsaVar.setScaleX(1.0f);
            wsaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            wsaVar.setVisibility(i);
            wsaVar.setAlpha(actionModeFactor);
            wsaVar.setScaleX(ul.T1(0.6f, 1.0f, actionModeFactor));
            wsaVar.setScaleY(ul.T1(0.6f, 1.0f, actionModeFactor));
        }
        wsaVar.invalidate();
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
        wsa wsaVar = this.b;
        Drawable drawable = (Drawable) wsaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        xa4 xa4Var = (xa4) wsaVar.f;
        if (drawable != null && ((ata) wsaVar.h).N()) {
            wsaVar.c(mutate);
            wsaVar.c = (Drawable) wsaVar.b;
            xa4Var.c(0.0f);
            xa4Var.a(1.0f);
        } else {
            wsaVar.c(mutate);
        }
        if (!z) {
            s();
            requestLayout();
        }
    }

    public void setButtonsGlass(nm0 nm0Var) {
        this.d0 = nm0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(dm0 dm0Var) {
        this.c0 = dm0Var;
        if (dm0Var == null) {
            dm0Var = this.b0;
        }
        lm0 lm0Var = this.P;
        if (lm0Var != null) {
            lm0Var.q(dm0Var);
            this.Q.q(dm0Var);
            this.R.q(dm0Var);
            this.S.q(dm0Var);
        }
        lm0 lm0Var2 = this.T;
        if (lm0Var2 != null) {
            lm0Var2.q(dm0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        gta gtaVar = this.d;
        if (gtaVar != null) {
            gtaVar.setEnabled(z);
        }
        dta dtaVar = this.n;
        if (dtaVar != null) {
            dtaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(dm0 dm0Var) {
        this.z0 = dm0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = this.C0;
        if (o35Var != null) {
            o35Var.j(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(ekc ekcVar) {
        this.e0 = ekcVar;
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
        if (view != null && !(view instanceof xsa)) {
            eg6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((sj9) ((xsa) view2)).setSearchCloseMorph(0.0f);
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

    public void setSearchFilter(xk4 xk4Var) {
        E();
        this.J.add(xk4Var);
        S();
    }

    public void setSearchItem(hta htaVar) {
        if (htaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = htaVar;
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
        zsa zsaVar = this.c;
        tta ttaVar = zsaVar.b;
        if (ttaVar != null && ttaVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(zsaVar.d, charSequence)) {
            zsaVar.d = charSequence;
            tta ttaVar2 = zsaVar.c;
            if (ttaVar2 == null) {
                ttaVar2 = zsaVar.b();
                zsaVar.c = ttaVar2;
            }
            tta ttaVar3 = zsaVar.b;
            zsaVar.b = ttaVar2;
            zsaVar.c = ttaVar3;
            ttaVar2.animate().cancel();
            zsaVar.b.l(charSequence, false);
            zsaVar.b.setVisibility(0);
            zsaVar.b.setAlpha(0.0f);
            zsaVar.b.setTranslationY(ul.M(6.0f));
            ViewPropertyAnimator duration = zsaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            ttaVar3.animate().cancel();
            ttaVar3.animate().alpha(0.0f).translationY(-ul.M(6.0f)).setDuration(380L).setInterpolator(n63Var).withEndAction(new ysa(ttaVar3, (byte) 0)).start();
            zsaVar.requestLayout();
        } else if (!TextUtils.equals(zsaVar.d, charSequence)) {
            zsaVar.d(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        zsa zsaVar = this.c;
        int i = 0;
        zsaVar.c(0);
        tta[] ttaVarArr = zsaVar.a;
        tta ttaVar = ttaVarArr[1];
        if (ttaVar != null) {
            ttaVar.animate().cancel();
            ttaVarArr[1].setVisibility(8);
        }
        ttaVarArr[0].animate().cancel();
        ttaVarArr[0].setAlpha(1.0f);
        ttaVarArr[0].setTranslationY(0.0f);
        ttaVarArr[0].k(charSequence);
        tta ttaVar2 = ttaVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        ttaVar2.setVisibility(i);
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
        gta gtaVar = this.d;
        if (gtaVar != null) {
            gtaVar.h();
        }
        gta gtaVar2 = this.e;
        if (gtaVar2 != null) {
            gtaVar2.h();
        }
        ao aoVar = this.f;
        if (aoVar != null) {
            aoVar.setTextColor(this.s0);
        }
        dta dtaVar = this.n;
        if (dtaVar != null) {
            dtaVar.d();
        }
        ao aoVar2 = this.h;
        if (aoVar2 != null) {
            aoVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
        }
        lm0 lm0Var = this.P;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        lm0 lm0Var2 = this.Q;
        if (lm0Var2 != null) {
            lm0Var2.updateColors();
        }
        lm0 lm0Var3 = this.T;
        if (lm0Var3 != null) {
            lm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((xk4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        S();
    }

    public final void w(boolean z) {
        jta jtaVar = this.f0;
        if (jtaVar != null) {
            jtaVar.a(z);
        }
    }

    public final void x(boolean z) {
        boolean z2;
        n63 n63Var;
        long j;
        if (this.N) {
            p7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    ul.v1(this.s);
                }
                gta gtaVar = this.d;
                if (gtaVar != null && gtaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    n63Var = n63.h;
                } else {
                    n63Var = n63.f;
                }
                in0 in0Var = this.h0;
                in0Var.c = n63Var;
                xa4 xa4Var = in0Var.h;
                if (xa4Var != null) {
                    xa4Var.c = n63Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                in0Var.d = j;
                if (xa4Var != null) {
                    xa4Var.d = j;
                }
                in0Var.a(false, N());
                s();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((xk4) arrayList.get(i)).h) {
                            searchListener.j((xk4) arrayList.get(i));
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
        int M = ul.M(6.0f);
        float M2 = ul.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        gta gtaVar = this.d;
        float f6 = 0.0f;
        if (gtaVar != null && gtaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        gta gtaVar2 = this.e;
        if (gtaVar2 != null) {
            f2 = gtaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * ul.M(12.0f);
                float T1 = ul.T1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, rowHeight - T1, (width - f6) - M3, rowHeight + T1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = ul.T1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float T12 = ul.T1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - F(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (T12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = ez6.B(1.0f, T12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = M2 * T12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(ul.T1(max, getSearchPillLeft(), f8), ul.T1(f4, f11, f8), ul.T1(width2, getWidth() - M, f8), ul.T1(f5, f12, f8));
        return ul.T1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean z(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = ul.M(6.0f);
            float M3 = ul.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                sj9 sj9Var = (sj9) ((xsa) view);
                float M4 = ul.M(6.0f);
                rectF.set(M4, M4, sj9Var.getWidth() - M, sj9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(ul.T1(rectF.left, f, actionModeFactor), ul.T1(rectF.top, rowHeight - M3, actionModeFactor), ul.T1(rectF.right, width, actionModeFactor), ul.T1(rectF.bottom, rowHeight + M3, actionModeFactor));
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
    public final void J(float f, int i) {
    }
}
