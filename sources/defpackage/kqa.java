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
public class kqa extends FrameLayout implements z94, jr7, vsb, t57, fx5 {
    public boolean A0;
    public wl0 B0;
    public f25 C0;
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
    public rqa K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public ul0 P;
    public int P0;
    public ul0 Q;
    public ul0 R;
    public ul0 S;
    public ul0 T;
    public boolean U;
    public final lm V;
    public float W;
    public final ysb a;
    public wl0 a0;
    public final gqa b;
    public zl0 b0;
    public final jqa c;
    public ml0 c0;
    public qqa d;
    public wl0 d0;
    public qqa e;
    public khc e0;
    public hn f;
    public tqa f0;
    public r7 g0;
    public hn h;
    public final qm0 h0;
    public final qm0 i0;
    public final qm0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public nqa n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public FrameLayout r;
    public int r0;
    public l7 s;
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
    public ml0 z0;

    public kqa(Context context, ysb ysbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        q53 q53Var = q53.h;
        this.V = new lm(this, 0L, 380L, q53Var);
        this.W = -1.0f;
        this.h0 = new qm0(0, this, q53Var, 380L, false);
        this.i0 = new qm0(1, this, q53Var, 380L, false);
        this.j0 = new qm0(2, this, q53Var, 250L, false);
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
        this.a = ysbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        jqa jqaVar = new jqa(this, context);
        this.c = jqaVar;
        addView(jqaVar, uxe.e(-1, -2, 51));
        gqa gqaVar = new gqa(this, context);
        this.b = gqaVar;
        gqaVar.setVisibility(8);
        gqaVar.setContentDescription(ve6.M0(2131754874, null));
        gqaVar.setOnClickListener(new fqa(this, (byte) 0));
        addView(gqaVar, uxe.e(46, 46, 51));
    }

    public static float I(float f, float f2, float f3, int i) {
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
            return gl.m;
        }
        return 0;
    }

    public n7 getSearchListener() {
        rqa rqaVar = this.K;
        if (rqaVar != null) {
            return rqaVar.getSearchListener();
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
        return gl.M(f);
    }

    public float getTitlePillLeft() {
        return J(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return K(this.c.a[0]);
    }

    public static float n(kqa kqaVar) {
        return kqaVar.getTitlePillLeft();
    }

    public static float o(kqa kqaVar) {
        return kqaVar.getTitlePillRight();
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
        marginLayoutParams.rightMargin = gl.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final qqa A() {
        if (this.e == null) {
            qqa qqaVar = new qqa(getContext(), this, true);
            this.e = qqaVar;
            View view = this.b;
            addView(qqaVar, indexOfChild(view), uxe.e(-2, -2, 53));
            hn hnVar = new hn(getContext(), true, true, true);
            this.f = hnVar;
            hnVar.setTextSize(gl.M(18.0f));
            this.f.setTypeface(gl.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, q53.h);
            addView(this.f, indexOfChild(view), uxe.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    public final void B() {
        wl0 wl0Var = this.d0;
        if (wl0Var == null) {
            wl0Var = this.a0;
        }
        if (wl0Var == null) {
            return;
        }
        ml0 ml0Var = this.c0;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        ul0 ul0Var = null;
        ul0 c = wl0Var.c(this, null, false);
        c.q(ml0Var);
        yo8.r(c, gl.M(23.0f), 6.0f);
        this.P = c;
        ul0 c2 = wl0Var.c(this, null, false);
        c2.q(ml0Var);
        yo8.r(c2, gl.M(23.0f), 6.0f);
        this.Q = c2;
        ul0 c3 = wl0Var.c(this, null, false);
        c3.q(ml0Var);
        yo8.r(c3, gl.M(23.0f), 6.0f);
        this.R = c3;
        ul0 c4 = wl0Var.c(this, null, false);
        c4.q(ml0Var);
        yo8.r(c4, gl.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            ul0Var = wl0Var.c(this, null, false);
            ul0Var.q(ml0Var);
            yo8.r(ul0Var, gl.M(23.0f), 6.0f);
        }
        this.T = ul0Var;
        this.W = gl.M(23.0f);
        invalidate();
    }

    public final nqa C(int i, String str, mqa mqaVar, lqa lqaVar) {
        kqa kqaVar;
        if (this.n == null) {
            Context context = getContext();
            if (mqaVar == null) {
                mqaVar = (mqa) knd.j.a();
            }
            mqa mqaVar2 = mqaVar;
            if (lqaVar == null) {
                lqaVar = (lqa) knd.k.a();
            }
            kqaVar = this;
            nqa nqaVar = new nqa(context, kqaVar, i, str, mqaVar2, lqaVar);
            kqaVar.n = nqaVar;
            kqaVar.addView(nqaVar, kqaVar.indexOfChild(kqaVar.b), uxe.e(-2, 46, 53));
            kqaVar.r();
        } else {
            kqaVar = this;
        }
        return kqaVar.n;
    }

    public final nqa E(String str) {
        return C(1, str, null, null);
    }

    public final qqa F() {
        if (this.d == null) {
            qqa qqaVar = new qqa(getContext(), this, false);
            this.d = qqaVar;
            addView(qqaVar, indexOfChild(this.b), uxe.e(-2, -2, 53));
            r();
        }
        return this.d;
    }

    public final void G() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setVisibility(4);
        addView(this.r, indexOfChild(this.b), uxe.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, uxe.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, uxe.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, gl.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, uxe.o(-2, -1));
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
        this.s.setCursorSize(gl.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 25));
        this.s.addTextChangedListener(new vk6(this, (byte) 14));
        this.y.addView(this.s, uxe.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(ve6.M0(2131752056, null));
        this.w.setOnClickListener(new fqa(this, (byte) 1));
        this.r.addView(this.w, uxe.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(ve6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new fqa(this, (byte) 2));
        addView(this.E, uxe.e(46, 46, 53));
        i0();
        s();
        v(2, this.j0.e, 0.0f, null);
    }

    public final float H(boolean z) {
        float actionModeFactor;
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            if (nqaVar.getVisibility() != 8 || !z) {
                nqa nqaVar2 = this.n;
                if (z) {
                    actionModeFactor = nqaVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * nqaVar2.getVisibleFactor();
                }
                return (gl.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float J(dra draVar) {
        jqa jqaVar;
        float width;
        float x = this.c.getX();
        if (draVar != null) {
            width = draVar.getTextStartX();
        } else {
            width = jqaVar.getWidth() / 2.0f;
        }
        return (x + width) - gl.M(18.0f);
    }

    public final float K(dra draVar) {
        jqa jqaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (draVar != null) {
            width = draVar.getTextStartX();
        } else {
            width = jqaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (draVar != null) {
            i = draVar.getSideDrawablesSize() + draVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + gl.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((qj4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        qqa qqaVar = this.e;
        if (qqaVar != null && this.O) {
            this.O = false;
            qqaVar.f();
            this.i0.a(false, O());
            r();
            this.b.b(false, O());
            nr7.e().k(nr7.u4, new Object[0]);
        }
    }

    public final boolean N() {
        if (this.e != null && this.O) {
            return true;
        }
        return false;
    }

    public final boolean O() {
        if (this.n0 && this.o0) {
            return true;
        }
        return false;
    }

    public final boolean P(View view) {
        if (view != this.b && view != this.c && view != this.d && view != this.e && view != this.f && view != this.h && view != this.r && view != this.n && view != this.E) {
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
        gl.u1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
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

    public final void T() {
        ArrayList arrayList;
        boolean z;
        q7 q7Var;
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
            if (!arrayList.contains(((q7) this.I.getChildAt(childCount)).getFilter())) {
                this.I.removeViewAt(childCount);
            }
            childCount--;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            qj4 qj4Var = (qj4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    q7Var = (q7) this.I.getChildAt(i2);
                    if (q7Var.getFilter() == qj4Var) {
                        break;
                    }
                    i2++;
                } else {
                    q7Var = null;
                    break;
                }
            }
            if (q7Var == null) {
                qj4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(qj4Var);
                q7Var2.setOnClickListener(new e29(this, q7Var2, (byte) 13));
                this.I.addView(q7Var2, i, uxe.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
            }
        }
        for (int i3 = 0; i3 < this.I.getChildCount(); i3++) {
            q7 q7Var3 = (q7) this.I.getChildAt(i3);
            if (i3 == this.I.getChildCount() - 1) {
                z = true;
            } else {
                z = false;
            }
            q7Var3.setExpanded(z);
        }
        s();
    }

    public final void U(rqa rqaVar, r7 r7Var) {
        tqa menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.U(null, null);
        } else if (menuOverlay.d(rqaVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            r7Var.z();
            o7 o7Var = r7Var.R;
            if (o7Var != null) {
                o7Var.h2();
            }
            r7Var.x0 = menuOverlay;
            r7Var.y0 = rqaVar;
            r7Var.U = false;
            menuOverlay.f(this, rqaVar, r7Var.getPopupLayout());
        }
    }

    public final boolean V(boolean z, boolean z2) {
        n7 searchListener;
        boolean z3;
        boolean z4;
        q53 q53Var;
        long j;
        qqa qqaVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        G();
        if (this.F != null && ((qqaVar = this.d) == null || qqaVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        u();
        qqa qqaVar2 = this.d;
        if (qqaVar2 != null) {
            qqaVar2.f();
        }
        l7 l7Var = this.s;
        CharSequence charSequence = this.M;
        if (charSequence == null) {
            charSequence = "";
        }
        l7Var.setText(charSequence);
        this.M = null;
        this.s.requestFocus();
        if (z) {
            gl.F3(this.s);
        }
        qqa qqaVar3 = this.d;
        if (qqaVar3 != null && qqaVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            q53Var = q53.h;
        } else {
            q53Var = q53.f;
        }
        qm0 qm0Var = this.h0;
        qm0Var.c = q53Var;
        aa4 aa4Var = qm0Var.h;
        if (aa4Var != null) {
            aa4Var.c = q53Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        qm0Var.d = j;
        if (aa4Var != null) {
            aa4Var.d = j;
        }
        if (z2 && O()) {
            z5 = true;
        }
        qm0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qj4 qj4Var = (qj4) arrayList.get(size);
            if (qj4Var.h) {
                X(qj4Var);
                return;
            }
        }
    }

    public final void X(qj4 qj4Var) {
        if (qj4Var.h && this.J.remove(qj4Var)) {
            T();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(qj4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        ysb ysbVar = this.a;
        if (!z) {
            this.p0 = ctb.v0(ctb.G6, ysbVar);
        }
        if (!this.w0) {
            this.q0 = ctb.v0(ctb.y6, ysbVar);
        }
        if (!this.x0) {
            this.r0 = ctb.v0(ctb.G6, ysbVar);
        }
        this.s0 = ctb.v0(ctb.G6, ysbVar);
        if (!this.y0) {
            this.t0 = ctb.v0(ctb.i6, ysbVar);
        }
        this.u0 = ctb.v0(ctb.i6, ysbVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = ve6.E(i, ' ');
        A();
        hn hnVar = this.f;
        if (z && O() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        hnVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(tqa tqaVar, r7 r7Var) {
        this.f0 = tqaVar;
        this.g0 = r7Var;
        invalidate();
    }

    public final void b0(float f, int i, int i2) {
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
    public final boolean c(r7 r7Var, RectF rectF) {
        if (r7Var == null) {
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float M = gl.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            y(rectF);
            return true;
        }
        float M2 = gl.M(23.0f);
        View view = (View) r7Var.getParent();
        if (view != null) {
            f = view.getX();
        }
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + f;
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
        if (i == nr7.q4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        tqa tqaVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        nqa nqaVar;
        this.n0 = this.o0;
        int M = gl.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            gqa gqaVar = this.b;
            if (gqaVar.getVisibility() == 0 && gqaVar.getAlpha() > 0.0f) {
                float width = (gqaVar.getWidth() / 2.0f) + gqaVar.getX();
                float height = (gqaVar.getHeight() / 2.0f) + gqaVar.getY();
                float scaleX = gqaVar.getScaleX() * (gqaVar.getWidth() / 2.0f);
                float scaleY = gqaVar.getScaleY() * (gqaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (gqaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (nqaVar = this.n) != null && nqaVar.c == mqa.a && nqaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        jqa jqaVar = this.c;
        Runnable runnable = jqaVar.f;
        int[] iArr = jqaVar.n;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (jqaVar.getVisibility() == 0) {
                f3 = jqaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                dra draVar = jqaVar.a[i];
                if (draVar != null && draVar.getVisibility() == 0) {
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
                    float alpha = draVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (J(draVar) * f10) + f8;
                        f9 = (K(draVar) * f10) + f9;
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
                ul0 ul0Var = this.T;
                tqa tqaVar2 = this.f0;
                if (tqaVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && tqaVar2 != null && tqaVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                ul0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float y = y(rectF2);
            r7 r7Var = this.g0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z3 = true;
            }
            if (y > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                ul0 ul0Var2 = this.Q;
                int i3 = (int) (y * f * this.G0);
                if (z3 && (tqaVar = this.f0) != null && tqaVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                ul0Var2.setAlpha(i3);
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
        r7 r7Var;
        if (view != this.d || (r7Var = this.g0) == null || r7Var.getParent() != this.d) {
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
    public final boolean e(r7 r7Var) {
        if (r7Var == null) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(dx5 dx5Var) {
        nqa nqaVar;
        if (this.P != null) {
            gqa gqaVar = this.b;
            if (gqaVar.getVisibility() == 0 && gqaVar.getAlpha() > 0.0f) {
                p(gqaVar, dx5Var);
            }
        }
        if (this.R != null && (nqaVar = this.n) != null && nqaVar.c == mqa.a && nqaVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, dx5Var);
        }
        ul0 ul0Var = this.Q;
        RectF rectF = this.I0;
        if (ul0Var != null && y(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            dx5Var.a(this.H0);
        }
        if (this.S != null && z(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            dx5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof ul0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((ul0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                dx5Var.a(this.H0);
            }
        }
    }

    public final void f0(int i, Runnable runnable) {
        jqa jqaVar = this.c;
        jqaVar.f = runnable;
        invalidate();
        if (jqaVar.h == i && jqaVar.n[0] == i) {
            return;
        }
        jqaVar.h = i;
        jqaVar.a(0);
        jqaVar.requestLayout();
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e != null && !this.O) {
            this.O = true;
            qqa qqaVar = this.d;
            if (qqaVar != null) {
                qqaVar.f();
            }
            l7 l7Var = this.s;
            if (l7Var != null && this.N) {
                gl.u1(l7Var);
            }
            this.i0.a(true, O());
            r();
            this.b.b(true, O());
            nr7.e().k(nr7.u4, new Object[0]);
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public qqa getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public hn getActionModeTitle() {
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
        ml0 ml0Var = this.c0;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        if (ml0Var != null) {
            return ml0Var.K1();
        }
        return 0;
    }

    @Override
    public ml0 getButtonsGlassColorProvider() {
        ml0 ml0Var = this.c0;
        if (ml0Var != null) {
            return ml0Var;
        }
        return this.b0;
    }

    public nqa getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public qqa getMenu() {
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
    public ml0 getMenuGlassColorProvider() {
        ml0 ml0Var = this.z0;
        if (ml0Var != null) {
            return ml0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public tqa getMenuOverlay() {
        khc khcVar = this.e0;
        if (khcVar != null) {
            return (tqa) khcVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        y(rectF);
        return rectF.left;
    }

    @Override
    public ysb getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public View getMenuView() {
        dra draVar;
        if (this.f0 != null && this.g0 == null && (draVar = this.c.a[0]) != null) {
            return draVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public tqa getOpenMenuOverlay() {
        return this.f0;
    }

    public float getSearchFactor() {
        return this.h0.e;
    }

    public EditTextBoldCursor getSearchField() {
        G();
        return this.s;
    }

    public String getSubtitle() {
        CharSequence charSequence = this.c.d;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public dra getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        dra draVar = this.c.a[0];
        if (draVar != null) {
            charSequence = draVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        jqa jqaVar = this.c;
        jqaVar.c(0);
        return jqaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public dra getTitleTextView() {
        return this.c.a[0];
    }

    public dra getTitleTextView2() {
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
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        ul0 ul0Var2 = this.T;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        invalidate();
        tqa tqaVar = this.f0;
        if (tqaVar != null) {
            tqaVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        l7 l7Var = this.s;
        int i = ctb.G6;
        ysb ysbVar = this.a;
        l7Var.setTextColor(ctb.v0(i, ysbVar));
        this.x.setTextColor(ctb.v0(i, ysbVar));
        this.s.setHintTextColor(ctb.v0(ctb.H6, ysbVar));
        this.s.setCursorColor(ctb.v0(i, ysbVar));
        this.s.setHighlightColor(ctb.v0(ctb.lg, ysbVar));
        this.s.setHandlesColor(ctb.v0(ctb.mg, ysbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(ctb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(ctb.f0(this.t0, 1, -1));
    }

    @Override
    public final boolean j(r7 r7Var) {
        if (r7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final ul0 k(tqa tqaVar) {
        wl0 wl0Var = this.B0;
        if (wl0Var == null) {
            wl0Var = this.a0;
        }
        if (wl0Var == null) {
            return null;
        }
        ul0 c = wl0Var.c(tqaVar, null, false);
        c.q(this.b0);
        yo8.r(c, gl.M(23.0f), 6.0f);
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
        nr7.e().b(this, nr7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        nr7.e().n(this, nr7.q4);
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
            if (!P(childAt) && childAt.getVisibility() != 8) {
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
                        g = yo8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (yo8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (yo8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        gqa gqaVar = this.b;
        boolean z2 = true;
        if (((Drawable) gqaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - gl.M(46.0f)) / 2) + rowTop;
        e0(gqaVar, gl.M(6.0f), M3, 0);
        qqa qqaVar = this.d;
        float f2 = 0.0f;
        if (qqaVar != null && qqaVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float H = H(true);
        if (z) {
            M = gl.M(64.0f);
        } else {
            M = gl.M(18.0f);
        }
        if (f <= 0.0f && H <= 0.0f) {
            M2 = 0;
        } else {
            M2 = gl.M(18.0f) + ((int) (f + H));
        }
        int max = Math.max(Math.max(M, M2), this.J0);
        jqa jqaVar = this.c;
        if (jqaVar.e != max) {
            jqaVar.e = max;
            jqaVar.requestLayout();
        }
        e0(jqaVar, 0, rowTop, 0);
        jqaVar.getLayoutParams().height = rowHeight;
        qqa qqaVar2 = this.d;
        if (qqaVar2 != null) {
            e0(qqaVar2, 0, rowTop, gl.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        qqa qqaVar3 = this.e;
        if (qqaVar3 != null) {
            e0(qqaVar3, 0, rowTop, gl.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            qqa qqaVar4 = this.e;
            if (qqaVar4 != null) {
                f2 = qqaVar4.getTargetPillWidth();
            }
            int M4 = gl.M(18.0f) + ((int) f2);
            hn hnVar = this.h;
            if (hnVar == null || hnVar.getTag() == null) {
                z2 = false;
            }
            hn hnVar2 = this.f;
            if (z2) {
                int i5 = (rowHeight / 2) + rowTop;
                e0(hnVar2, gl.M(66.0f), i5 - gl.M(22.0f), M4);
                this.f.getLayoutParams().height = gl.M(22.0f);
                e0(this.h, gl.M(66.0f), gl.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = gl.M(18.0f);
            } else {
                e0(hnVar2, gl.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = gl.M(6.0f);
            if (this.G) {
                i3 = gl.M(52.0f);
            } else {
                i3 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M3, gl.M(6.0f));
        }
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            e0(nqaVar, 0, M3, gl.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, dx5 dx5Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        dx5Var.a(this.H0);
    }

    public final void q() {
        float S1;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        if (this.n.c == mqa.a) {
            S1 = gl.S1(0.6f, 1.0f, visibleFactor);
        } else {
            S1 = gl.S1(0.8f, 1.0f, actionModeFactor);
        }
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = gl.M(46.0f);
            S1 *= gl.S1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            nqa nqaVar = this.n;
            nqaVar.setPivotX(nqaVar.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(gl.S1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            nqa nqaVar2 = this.n;
            nqaVar2.setPivotX(nqaVar2.getWidth() / 2.0f);
            nqa nqaVar3 = this.n;
            nqaVar3.setPivotY(nqaVar3.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(S1);
        this.n.setScaleY(S1);
    }

    public final void r() {
        float f;
        qqa qqaVar;
        qqa qqaVar2;
        float f2;
        qqa qqaVar3;
        qqa qqaVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float S1 = gl.S1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        jqa jqaVar = this.c;
        a0(jqaVar, this.M0 * f5);
        jqaVar.setScaleX(S1);
        jqaVar.setScaleY(S1);
        q();
        qqa qqaVar5 = this.d;
        int i = 0;
        if (qqaVar5 != null) {
            qqaVar5.setTranslationX(-H(false));
            a0(this.d, f5);
            float S12 = gl.S1(0.7f, 1.0f, f5);
            this.d.setPivotX(qqaVar3.getWidth() - gl.M(19.0f));
            this.d.setPivotY(qqaVar4.getHeight() / 2.0f);
            this.d.setScaleX(S12);
            this.d.setScaleY(S12);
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
                if (childAt == this.F) {
                    if (this.G) {
                        f2 = f4;
                    } else {
                        f2 = 0.0f;
                    }
                    ((lh9) ((hqa) childAt)).setSearchCloseMorph(f2);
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
        qqa qqaVar6 = this.e;
        if (qqaVar6 != null) {
            a0(qqaVar6, actionModeFactor);
            float S13 = gl.S1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(qqaVar.getWidth() - gl.M(19.0f));
            this.e.setPivotY(qqaVar2.getHeight() / 2.0f);
            this.e.setScaleX(S13);
            this.e.setScaleY(S13);
        }
        hn hnVar = this.f;
        if (hnVar != null) {
            a0(hnVar, actionModeFactor);
            this.f.setTranslationX((-gl.M(16.0f)) * f3);
        }
        hn hnVar2 = this.h;
        if (hnVar2 != null) {
            a0(hnVar2, actionModeFactor);
            this.h.setTranslationX((-gl.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.E.setScaleX(gl.S1(0.5f, 1.0f, f));
            this.E.setScaleY(gl.S1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.E0;
            y(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        gqa gqaVar = this.b;
        if (((Drawable) gqaVar.b) != null) {
            gqaVar.setVisibility(0);
            gqaVar.setAlpha(1.0f);
            gqaVar.setScaleX(1.0f);
            gqaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            gqaVar.setVisibility(i);
            gqaVar.setAlpha(actionModeFactor);
            gqaVar.setScaleX(gl.S1(0.6f, 1.0f, actionModeFactor));
            gqaVar.setScaleY(gl.S1(0.6f, 1.0f, actionModeFactor));
        }
        gqaVar.invalidate();
        invalidate();
    }

    public final void s() {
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
        if (!O() || !this.N) {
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
        gqa gqaVar = this.b;
        Drawable drawable = (Drawable) gqaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        aa4 aa4Var = (aa4) gqaVar.f;
        if (drawable != null && ((kqa) gqaVar.h).O()) {
            gqaVar.c(mutate);
            gqaVar.c = (Drawable) gqaVar.b;
            aa4Var.c(0.0f);
            aa4Var.a(1.0f);
        } else {
            gqaVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(wl0 wl0Var) {
        this.d0 = wl0Var;
        if (this.a0 != null) {
            B();
        }
    }

    public void setButtonsGlassColorProvider(ml0 ml0Var) {
        this.c0 = ml0Var;
        if (ml0Var == null) {
            ml0Var = this.b0;
        }
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.q(ml0Var);
            this.Q.q(ml0Var);
            this.R.q(ml0Var);
            this.S.q(ml0Var);
        }
        ul0 ul0Var2 = this.T;
        if (ul0Var2 != null) {
            ul0Var2.q(ml0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        qqa qqaVar = this.d;
        if (qqaVar != null) {
            qqaVar.setEnabled(z);
        }
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            nqaVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(ml0 ml0Var) {
        this.z0 = ml0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        f25 f25Var = this.C0;
        if (f25Var != null) {
            f25Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(khc khcVar) {
        this.e0 = khcVar;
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
        if (view != null && !(view instanceof hqa)) {
            ue6.j("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((lh9) ((hqa) view2)).setSearchCloseMorph(0.0f);
            a0(this.F, 1.0f);
        }
        this.F = view;
        r();
    }

    public void setSearchFieldCaption(CharSequence charSequence) {
        int i;
        G();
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
        l7 l7Var = this.s;
        if (l7Var != null) {
            l7Var.setHint(charSequence);
        }
    }

    public void setSearchFieldText(CharSequence charSequence) {
        l7 l7Var = this.s;
        if (l7Var == null) {
            this.M = charSequence;
            return;
        }
        l7Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            this.s.setSelection(charSequence.length());
        }
    }

    public void setSearchFilter(qj4 qj4Var) {
        G();
        this.J.add(qj4Var);
        T();
    }

    public void setSearchItem(rqa rqaVar) {
        if (rqaVar == null && this.K != null && this.N) {
            x(true);
        }
        this.K = rqaVar;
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
        if (!O()) {
            setSubtitle(charSequence);
            return;
        }
        jqa jqaVar = this.c;
        dra draVar = jqaVar.b;
        if (draVar != null && draVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(jqaVar.d, charSequence)) {
            jqaVar.d = charSequence;
            dra draVar2 = jqaVar.c;
            if (draVar2 == null) {
                draVar2 = jqaVar.b();
                jqaVar.c = draVar2;
            }
            dra draVar3 = jqaVar.b;
            jqaVar.b = draVar2;
            jqaVar.c = draVar3;
            draVar2.animate().cancel();
            jqaVar.b.l(charSequence, false);
            jqaVar.b.setVisibility(0);
            jqaVar.b.setAlpha(0.0f);
            jqaVar.b.setTranslationY(gl.M(6.0f));
            ViewPropertyAnimator duration = jqaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            draVar3.animate().cancel();
            draVar3.animate().alpha(0.0f).translationY(-gl.M(6.0f)).setDuration(380L).setInterpolator(q53Var).withEndAction(new iqa(draVar3, (byte) 0)).start();
            jqaVar.requestLayout();
        } else if (!TextUtils.equals(jqaVar.d, charSequence)) {
            jqaVar.d(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        jqa jqaVar = this.c;
        int i = 0;
        jqaVar.c(0);
        dra[] draVarArr = jqaVar.a;
        dra draVar = draVarArr[1];
        if (draVar != null) {
            draVar.animate().cancel();
            draVarArr[1].setVisibility(8);
        }
        draVarArr[0].animate().cancel();
        draVarArr[0].setAlpha(1.0f);
        draVarArr[0].setTranslationY(0.0f);
        draVarArr[0].k(charSequence);
        dra draVar2 = draVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        draVar2.setVisibility(i);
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
            r();
        }
    }

    public final void t() {
        n7 searchListener = getSearchListener();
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
            if (((qj4) arrayList.get(size)).h) {
                arrayList.remove(size);
            }
        }
        T();
    }

    @Override
    public final void updateColors() {
        Y();
        this.c.f();
        this.b.d();
        qqa qqaVar = this.d;
        if (qqaVar != null) {
            qqaVar.h();
        }
        qqa qqaVar2 = this.e;
        if (qqaVar2 != null) {
            qqaVar2.h();
        }
        hn hnVar = this.f;
        if (hnVar != null) {
            hnVar.setTextColor(this.s0);
        }
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            nqaVar.c();
        }
        hn hnVar2 = this.h;
        if (hnVar2 != null) {
            hnVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
        }
        ul0 ul0Var = this.P;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.Q;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.T;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        invalidate();
    }

    @Override
    public void v(int i, float f, float f2, aa4 aa4Var) {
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

    public final void w(boolean z) {
        tqa tqaVar = this.f0;
        if (tqaVar != null) {
            tqaVar.a(z);
        }
    }

    public final void x(boolean z) {
        boolean z2;
        q53 q53Var;
        long j;
        if (this.N) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    gl.u1(this.s);
                }
                qqa qqaVar = this.d;
                if (qqaVar != null && qqaVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    q53Var = q53.h;
                } else {
                    q53Var = q53.f;
                }
                qm0 qm0Var = this.h0;
                qm0Var.c = q53Var;
                aa4 aa4Var = qm0Var.h;
                if (aa4Var != null) {
                    aa4Var.c = q53Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                qm0Var.d = j;
                if (aa4Var != null) {
                    aa4Var.d = j;
                }
                qm0Var.a(false, O());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((qj4) arrayList.get(i)).h) {
                            searchListener.j((qj4) arrayList.get(i));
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

    public final float y(RectF rectF) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int M = gl.M(6.0f);
        float M2 = gl.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        qqa qqaVar = this.d;
        float f6 = 0.0f;
        if (qqaVar != null && qqaVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        qqa qqaVar2 = this.e;
        if (qqaVar2 != null) {
            f2 = qqaVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * gl.M(12.0f);
                float S1 = gl.S1(0.85f, 1.0f, f7) * M2;
                float width = getWidth() - M;
                if (this.G) {
                    f6 = (M2 * 2.0f) + M;
                }
                rectF.set(getSearchPillLeft() + M3, rowHeight - S1, (width - f6) - M3, rowHeight + S1);
                return f7;
            }
            f3 = actionModeFactor;
            f = f2;
        } else if (f2 <= 0.0f) {
            f3 = 1.0f - actionModeFactor;
        } else {
            f = gl.S1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float S12 = gl.S1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - H(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (S12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = sw6.B(1.0f, S12, M2, (width2 - max) / 2.0f);
            float f14 = f13 - B;
            width2 = f13 + B;
            float f15 = M2 * S12;
            float f16 = rowHeight - f15;
            f5 = rowHeight + f15;
            f4 = f16;
            max = f14;
        } else {
            f4 = f11;
            f5 = f12;
        }
        rectF.set(gl.S1(max, getSearchPillLeft(), f8), gl.S1(f4, f11, f8), gl.S1(width2, getWidth() - M, f8), gl.S1(f5, f12, f8));
        return gl.S1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean z(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = gl.M(6.0f);
            float M3 = gl.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                lh9 lh9Var = (lh9) ((hqa) view);
                float M4 = gl.M(6.0f);
                rectF.set(M4, M4, lh9Var.getWidth() - M, lh9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(gl.S1(rectF.left, f, actionModeFactor), gl.S1(rectF.top, rowHeight - M3, actionModeFactor), gl.S1(rectF.right, width, actionModeFactor), gl.S1(rectF.bottom, rowHeight + M3, actionModeFactor));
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
    public final void D(float f, int i) {
    }
}
