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
public class ara extends FrameLayout implements sa4, zr7, otb, l67, yx5 {
    public boolean A0;
    public im0 B0;
    public y25 C0;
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
    public hra K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public CharSequence M;
    public float M0;
    public boolean N;
    public float N0;
    public boolean O;
    public int O0;
    public gm0 P;
    public int P0;
    public gm0 Q;
    public gm0 R;
    public gm0 S;
    public gm0 T;
    public boolean U;
    public final tm V;
    public float W;
    public final rtb a;
    public im0 a0;
    public final wqa b;
    public lm0 b0;
    public final zqa c;
    public yl0 c0;
    public gra d;
    public im0 d0;
    public gra e;
    public hic e0;
    public un f;
    public jra f0;
    public r7 g0;
    public un h;
    public final cn0 h0;
    public final cn0 i0;
    public final cn0 j0;
    public d6 k0;
    public boolean l0;
    public int m0;
    public dra n;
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
    public yl0 z0;

    public ara(Context context, rtb rtbVar) {
        super(context);
        this.H = new RectF();
        this.J = new ArrayList();
        j63 j63Var = j63.h;
        this.V = new tm(this, 0L, 380L, j63Var);
        this.W = -1.0f;
        this.h0 = new cn0(0, this, j63Var, 380L, false);
        this.i0 = new cn0(1, this, j63Var, 380L, false);
        this.j0 = new cn0(2, this, j63Var, 250L, false);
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
        this.a = rtbVar;
        setClipChildren(false);
        setWillNotDraw(false);
        Y();
        zqa zqaVar = new zqa(this, context);
        this.c = zqaVar;
        addView(zqaVar, sye.e(-1, -2, 51));
        wqa wqaVar = new wqa(this, context);
        this.b = wqaVar;
        wqaVar.setVisibility(8);
        wqaVar.setContentDescription(of6.M0(2131754874, null));
        wqaVar.setOnClickListener(new vqa(this, (byte) 0));
        addView(wqaVar, sye.e(46, 46, 51));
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
            return ol.m;
        }
        return 0;
    }

    public n7 getSearchListener() {
        hra hraVar = this.K;
        if (hraVar != null) {
            return hraVar.getSearchListener();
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
        return ol.M(f);
    }

    public float getTitlePillLeft() {
        return J(this.c.a[0]);
    }

    public float getTitlePillRight() {
        return K(this.c.a[0]);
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
        marginLayoutParams.rightMargin = ol.M(f);
        this.y.setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final void A() {
        im0 im0Var = this.d0;
        if (im0Var == null) {
            im0Var = this.a0;
        }
        if (im0Var == null) {
            return;
        }
        yl0 yl0Var = this.c0;
        if (yl0Var == null) {
            yl0Var = this.b0;
        }
        gm0 gm0Var = null;
        gm0 c = im0Var.c(this, null, false);
        c.q(yl0Var);
        np8.r(c, ol.M(23.0f), 6.0f);
        this.P = c;
        gm0 c2 = im0Var.c(this, null, false);
        c2.q(yl0Var);
        np8.r(c2, ol.M(23.0f), 6.0f);
        this.Q = c2;
        gm0 c3 = im0Var.c(this, null, false);
        c3.q(yl0Var);
        np8.r(c3, ol.M(23.0f), 6.0f);
        this.R = c3;
        gm0 c4 = im0Var.c(this, null, false);
        c4.q(yl0Var);
        np8.r(c4, ol.M(23.0f), 6.0f);
        this.S = c4;
        if (this.U) {
            gm0Var = im0Var.c(this, null, false);
            gm0Var.q(yl0Var);
            np8.r(gm0Var, ol.M(23.0f), 6.0f);
        }
        this.T = gm0Var;
        this.W = ol.M(23.0f);
        invalidate();
    }

    public final dra B(int i, String str, cra craVar, bra braVar) {
        ara araVar;
        if (this.n == null) {
            Context context = getContext();
            if (craVar == null) {
                craVar = (cra) kod.j.a();
            }
            cra craVar2 = craVar;
            if (braVar == null) {
                braVar = (bra) kod.k.a();
            }
            araVar = this;
            dra draVar = new dra(context, araVar, i, str, craVar2, braVar);
            araVar.n = draVar;
            araVar.addView(draVar, araVar.indexOfChild(araVar.b), sye.e(-2, 46, 53));
            araVar.r();
        } else {
            araVar = this;
        }
        return araVar.n;
    }

    public final dra C(String str) {
        return B(1, str, null, null);
    }

    @Override
    public void D(int i, float f, float f2, ta4 ta4Var) {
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

    public final gra E() {
        if (this.d == null) {
            gra graVar = new gra(getContext(), this, false);
            this.d = graVar;
            addView(graVar, indexOfChild(this.b), sye.e(-2, -2, 53));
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
        addView(this.r, indexOfChild(this.b), sye.e(-1, 46, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.y = linearLayout;
        linearLayout.setOrientation(0);
        this.r.addView(this.y, sye.d(-1, -1.0f, 51, 18.0f, 0.0f, 42.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(0);
        this.I.setClipChildren(false);
        this.y.addView(this.I, sye.r(-2, 32, 16));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextSize(1, 17.0f);
        this.x.setSingleLine(true);
        this.x.setEllipsize(TextUtils.TruncateAt.END);
        this.x.setGravity(19);
        this.x.setPadding(0, 0, ol.M(4.0f), 0);
        this.x.setVisibility(8);
        this.y.addView(this.x, sye.o(-2, -1));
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
        this.s.setCursorSize(ol.M(20.0f));
        this.s.setCursorWidth(1.5f);
        CharSequence charSequence = this.L;
        if (charSequence != null) {
            this.s.setHint(charSequence);
        }
        this.s.setOnEditorActionListener(new j(this, (byte) 25));
        this.s.addTextChangedListener(new ol6(this, (byte) 14));
        this.y.addView(this.s, sye.l(1.0f, 0, -1));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.w.setImageResource(2131231275);
        this.w.setContentDescription(of6.M0(2131752056, null));
        this.w.setOnClickListener(new vqa(this, (byte) 1));
        this.r.addView(this.w, sye.d(42, 42.0f, 21, 0.0f, 0.0f, 2.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        this.E.setImageResource(2131231275);
        this.E.setContentDescription(of6.M0(2131751998, null));
        this.E.setVisibility(8);
        this.E.setOnClickListener(new vqa(this, (byte) 2));
        addView(this.E, sye.e(46, 46, 53));
        i0();
        s();
        D(2, this.j0.e, 0.0f, null);
    }

    public final float H(boolean z) {
        float actionModeFactor;
        dra draVar = this.n;
        if (draVar != null) {
            if (draVar.getVisibility() != 8 || !z) {
                dra draVar2 = this.n;
                if (z) {
                    actionModeFactor = draVar2.getTargetVisibleFactor();
                } else {
                    actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor()) * draVar2.getVisibleFactor();
                }
                return (ol.M(12.0f) + this.n.getButtonWidth()) * actionModeFactor;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float J(tra traVar) {
        zqa zqaVar;
        float width;
        float x = this.c.getX();
        if (traVar != null) {
            width = traVar.getTextStartX();
        } else {
            width = zqaVar.getWidth() / 2.0f;
        }
        return (x + width) - ol.M(18.0f);
    }

    public final float K(tra traVar) {
        zqa zqaVar;
        float width;
        int i;
        float x = this.c.getX();
        if (traVar != null) {
            width = traVar.getTextStartX();
        } else {
            width = zqaVar.getWidth() / 2.0f;
        }
        float f = x + width;
        if (traVar != null) {
            i = traVar.getSideDrawablesSize() + traVar.getTextWidth();
        } else {
            i = 0;
        }
        return f + i + ol.M(18.0f);
    }

    public final boolean L() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.J;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((jk4) arrayList.get(i)).h) {
                return true;
            }
            i++;
        }
    }

    public final void M() {
        gra graVar = this.e;
        if (graVar != null && this.O) {
            this.O = false;
            graVar.f();
            this.i0.a(false, O());
            r();
            this.b.b(false, O());
            ds7.e().k(ds7.u4, new Object[0]);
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
        ol.u1(this.s);
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.k(this.s);
        }
    }

    public final boolean S() {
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
            jk4 jk4Var = (jk4) arrayList.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < this.I.getChildCount()) {
                    q7Var = (q7) this.I.getChildAt(i2);
                    if (q7Var.getFilter() == jk4Var) {
                        break;
                    }
                    i2++;
                } else {
                    q7Var = null;
                    break;
                }
            }
            if (q7Var == null) {
                jk4Var.getClass();
                q7 q7Var2 = new q7(getContext(), this.a);
                q7Var2.setData(jk4Var);
                q7Var2.setOnClickListener(new v29(this, q7Var2, (byte) 13));
                this.I.addView(q7Var2, i, sye.k(0.0f, 0.0f, 6.0f, 0.0f, -2, -1));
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

    public final void U(hra hraVar, r7 r7Var) {
        jra menuOverlay = getMenuOverlay();
        if (menuOverlay == null) {
            r7Var.U(null, null);
        } else if (menuOverlay.d(hraVar) && menuOverlay.I) {
            menuOverlay.a(true);
        } else {
            r7Var.z();
            o7 o7Var = r7Var.R;
            if (o7Var != null) {
                o7Var.Z();
            }
            r7Var.x0 = menuOverlay;
            r7Var.y0 = hraVar;
            r7Var.U = false;
            menuOverlay.f(this, hraVar, r7Var.getPopupLayout());
        }
    }

    public final boolean V(boolean z, boolean z2) {
        n7 searchListener;
        boolean z3;
        boolean z4;
        j63 j63Var;
        long j;
        gra graVar;
        boolean z5 = false;
        if (this.K == null || this.N || this.O || ((searchListener = getSearchListener()) != null && !searchListener.c())) {
            return false;
        }
        F();
        if (this.F != null && ((graVar = this.d) == null || graVar.getVisibility() == 8 || this.d.getPillWidth() <= 0.0f)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setSearchCloseCircle(z3);
        this.N = true;
        u();
        gra graVar2 = this.d;
        if (graVar2 != null) {
            graVar2.f();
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
            ol.F3(this.s);
        }
        gra graVar3 = this.d;
        if (graVar3 != null && graVar3.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            j63Var = j63.h;
        } else {
            j63Var = j63.f;
        }
        cn0 cn0Var = this.h0;
        cn0Var.c = j63Var;
        ta4 ta4Var = cn0Var.h;
        if (ta4Var != null) {
            ta4Var.c = j63Var;
        }
        if (z4) {
            j = 380;
        } else {
            j = 220;
        }
        cn0Var.d = j;
        if (ta4Var != null) {
            ta4Var.d = j;
        }
        if (z2 && O()) {
            z5 = true;
        }
        cn0Var.a(true, z5);
        r();
        if (searchListener != null) {
            searchListener.i();
        }
        return true;
    }

    public final void W() {
        ArrayList arrayList = this.J;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jk4 jk4Var = (jk4) arrayList.get(size);
            if (jk4Var.h) {
                X(jk4Var);
                return;
            }
        }
    }

    public final void X(jk4 jk4Var) {
        if (jk4Var.h && this.J.remove(jk4Var)) {
            T();
        }
        n7 searchListener = getSearchListener();
        if (searchListener != null) {
            searchListener.j(jk4Var);
            searchListener.l(this.s);
        }
    }

    public final void Y() {
        boolean z = this.v0;
        rtb rtbVar = this.a;
        if (!z) {
            this.p0 = wtb.v0(wtb.G6, rtbVar);
        }
        if (!this.w0) {
            this.q0 = wtb.v0(wtb.y6, rtbVar);
        }
        if (!this.x0) {
            this.r0 = wtb.v0(wtb.G6, rtbVar);
        }
        this.s0 = wtb.v0(wtb.G6, rtbVar);
        if (!this.y0) {
            this.t0 = wtb.v0(wtb.i6, rtbVar);
        }
        this.u0 = wtb.v0(wtb.i6, rtbVar);
    }

    public final void Z(int i, boolean z) {
        boolean z2;
        String E = of6.E(i, ' ');
        z();
        un unVar = this.f;
        if (z && O() && this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        unVar.c(E, z2, true);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(jra jraVar, r7 r7Var) {
        this.f0 = jraVar;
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
            float M = ol.M(23.0f);
            rectF.set(getTitlePillLeft(), rowHeight - M, getTitlePillRight(), rowHeight + M);
            return true;
        }
        float f = 0.0f;
        if (r7Var.getParent() == this.d && getSearchFactor() == 0.0f && getActionModeFactor() == 0.0f) {
            x(rectF);
            return true;
        }
        float M2 = ol.M(23.0f);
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
        if (i == ds7.q4) {
            updateColors();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        jra jraVar;
        float f3;
        boolean z2;
        float f4;
        float f5;
        dra draVar;
        this.n0 = this.o0;
        int M = ol.M(6.0f);
        float f6 = 2.0f;
        if (this.P != null) {
            wqa wqaVar = this.b;
            if (wqaVar.getVisibility() == 0 && wqaVar.getAlpha() > 0.0f) {
                float width = (wqaVar.getWidth() / 2.0f) + wqaVar.getX();
                float height = (wqaVar.getHeight() / 2.0f) + wqaVar.getY();
                float scaleX = wqaVar.getScaleX() * (wqaVar.getWidth() / 2.0f);
                float scaleY = wqaVar.getScaleY() * (wqaVar.getHeight() / 2.0f);
                this.P.setBounds(((int) (width - scaleX)) - M, ((int) (height - scaleY)) - M, ((int) (width + scaleX)) + M, ((int) (height + scaleY)) + M);
                this.P.setAlpha((int) (wqaVar.getAlpha() * 255.0f));
                this.P.draw(canvas);
            }
        }
        if (this.R != null && (draVar = this.n) != null && draVar.c == cra.a && draVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            float I = I(this.n.getX(), this.n.getPivotX(), this.n.getScaleX(), this.n.getWidth());
            float I2 = I(this.n.getY(), this.n.getPivotY(), this.n.getScaleY(), this.n.getHeight());
            float scaleX2 = this.n.getScaleX() * (this.n.getWidth() / 2.0f);
            float scaleY2 = this.n.getScaleY() * (this.n.getHeight() / 2.0f);
            this.R.setBounds(((int) (I - scaleX2)) - M, ((int) (I2 - scaleY2)) - M, ((int) (I + scaleX2)) + M, ((int) (I2 + scaleY2)) + M);
            this.R.setAlpha((int) (this.n.getAlpha() * 255.0f));
            this.R.draw(canvas);
        }
        zqa zqaVar = this.c;
        Runnable runnable = zqaVar.f;
        int[] iArr = zqaVar.n;
        boolean z3 = false;
        if (runnable != null && iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        float d = this.V.d(z);
        if (this.T != null) {
            if (zqaVar.getVisibility() == 0) {
                f3 = zqaVar.getAlpha();
            } else {
                f3 = 0.0f;
            }
            f = 255.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            int i = 0;
            while (i < 2) {
                tra traVar = zqaVar.a[i];
                if (traVar != null && traVar.getVisibility() == 0) {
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
                    float alpha = traVar.getAlpha();
                    if (i == 0) {
                        f5 = d;
                    } else {
                        f5 = 1.0f;
                    }
                    float f10 = alpha * f5;
                    if (f10 > 0.0f) {
                        f7 += f10;
                        f8 = (J(traVar) * f10) + f8;
                        f9 = (K(traVar) * f10) + f9;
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
                gm0 gm0Var = this.T;
                jra jraVar2 = this.f0;
                if (jraVar2 != null && this.g0 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i2 = (int) (min * 255.0f);
                if (z2 && jraVar2 != null && jraVar2.getGlassAlpha() >= 1.0f) {
                    i2 = Math.min(1, i2);
                }
                gm0Var.setAlpha(i2);
                this.T.draw(canvas);
            }
        } else {
            f = 255.0f;
            f2 = 2.0f;
        }
        if (this.Q != null) {
            RectF rectF2 = this.E0;
            float x = x(rectF2);
            r7 r7Var = this.g0;
            if (r7Var != null && r7Var.getParent() == this.d) {
                z3 = true;
            }
            if (x > 0.0f && rectF2.width() > 0.0f) {
                float height2 = rectF2.height() / f2;
                if (Math.abs(height2 - this.W) > 0.5f) {
                    this.W = height2;
                    this.Q.s(height2);
                }
                this.Q.setBounds(((int) rectF2.left) - M, ((int) rectF2.top) - M, ((int) rectF2.right) + M, ((int) rectF2.bottom) + M);
                gm0 gm0Var2 = this.Q;
                int i3 = (int) (x * f * this.G0);
                if (z3 && (jraVar = this.f0) != null && jraVar.getGlassAlpha() >= 1.0f) {
                    i3 = Math.min(1, i3);
                }
                gm0Var2.setAlpha(i3);
                this.Q.draw(canvas);
            }
        }
        if (this.S != null) {
            RectF rectF3 = this.H;
            if (y(rectF3)) {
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
    public final boolean e(r7 r7Var) {
        if (r7Var == null) {
            return true;
        }
        return false;
    }

    @Override
    public final void f(wx5 wx5Var) {
        dra draVar;
        if (this.P != null) {
            wqa wqaVar = this.b;
            if (wqaVar.getVisibility() == 0 && wqaVar.getAlpha() > 0.0f) {
                p(wqaVar, wx5Var);
            }
        }
        if (this.R != null && (draVar = this.n) != null && draVar.c == cra.a && draVar.getVisibility() == 0 && this.n.getAlpha() > 0.0f) {
            p(this.n, wx5Var);
        }
        gm0 gm0Var = this.Q;
        RectF rectF = this.I0;
        if (gm0Var != null && x(rectF) > 0.0f && rectF.width() > 0.0f) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wx5Var.a(this.H0);
        }
        if (this.S != null && y(rectF)) {
            this.H0.rewind();
            this.H0.addRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
            wx5Var.a(this.H0);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!P(childAt) && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && (childAt.getBackground() instanceof gm0) && (childAt != this.F || !this.G || getSearchFactor() <= 0.0f)) {
                this.H0.rewind();
                this.H0.addPath(((gm0) childAt.getBackground()).m(), childAt.getX(), childAt.getY());
                wx5Var.a(this.H0);
            }
        }
    }

    public final void f0(int i, Runnable runnable) {
        zqa zqaVar = this.c;
        zqaVar.f = runnable;
        invalidate();
        if (zqaVar.h == i && zqaVar.n[0] == i) {
            return;
        }
        zqaVar.h = i;
        zqaVar.a(0);
        zqaVar.requestLayout();
    }

    @Override
    public final boolean g() {
        return this.A0;
    }

    public final void g0() {
        if (this.e != null && !this.O) {
            this.O = true;
            gra graVar = this.d;
            if (graVar != null) {
                graVar.f();
            }
            l7 l7Var = this.s;
            if (l7Var != null && this.N) {
                ol.u1(l7Var);
            }
            this.i0.a(true, O());
            r();
            this.b.b(true, O());
            ds7.e().k(ds7.u4, new Object[0]);
        }
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.k0;
    }

    public gra getActionMode() {
        return this.e;
    }

    public float getActionModeFactor() {
        return this.i0.e;
    }

    public un getActionModeTitle() {
        z();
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
        yl0 yl0Var = this.c0;
        if (yl0Var == null) {
            yl0Var = this.b0;
        }
        if (yl0Var != null) {
            return yl0Var.Q1();
        }
        return 0;
    }

    @Override
    public yl0 getButtonsGlassColorProvider() {
        yl0 yl0Var = this.c0;
        if (yl0Var != null) {
            return yl0Var;
        }
        return this.b0;
    }

    public dra getDoneButton() {
        return this.n;
    }

    public int getExtraHeight() {
        return this.m0;
    }

    public gra getMenu() {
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
    public yl0 getMenuGlassColorProvider() {
        yl0 yl0Var = this.z0;
        if (yl0Var != null) {
            return yl0Var;
        }
        return this.b0;
    }

    @Override
    public int getMenuMaxHeight() {
        return 0;
    }

    public jra getMenuOverlay() {
        hic hicVar = this.e0;
        if (hicVar != null) {
            return (jra) hicVar.run();
        }
        return null;
    }

    public float getMenuPillLeft() {
        RectF rectF = this.E0;
        x(rectF);
        return rectF.left;
    }

    @Override
    public rtb getMenuResourcesProvider() {
        return this.a;
    }

    @Override
    public int getMenuRise() {
        return 0;
    }

    @Override
    public View getMenuView() {
        tra traVar;
        if (this.f0 != null && this.g0 == null && (traVar = this.c.a[0]) != null) {
            return traVar;
        }
        return this.d;
    }

    public boolean getOccupyStatusBar() {
        return this.l0;
    }

    @Override
    public jra getOpenMenuOverlay() {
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

    public tra getSubtitleTextView() {
        return this.c.b;
    }

    public String getTitle() {
        CharSequence charSequence;
        tra traVar = this.c.a[0];
        if (traVar != null) {
            charSequence = traVar.getText();
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        zqa zqaVar = this.c;
        zqaVar.c(0);
        return zqaVar.a[0].getTextPaint().getFontMetricsInt();
    }

    public tra getTitleTextView() {
        return this.c.a[0];
    }

    public tra getTitleTextView2() {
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
        gm0 gm0Var = this.P;
        if (gm0Var != null) {
            gm0Var.updateColors();
            this.Q.updateColors();
            this.R.updateColors();
            this.S.updateColors();
        }
        gm0 gm0Var2 = this.T;
        if (gm0Var2 != null) {
            gm0Var2.updateColors();
        }
        invalidate();
        jra jraVar = this.f0;
        if (jraVar != null) {
            jraVar.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0() {
        l7 l7Var = this.s;
        int i = wtb.G6;
        rtb rtbVar = this.a;
        l7Var.setTextColor(wtb.v0(i, rtbVar));
        this.x.setTextColor(wtb.v0(i, rtbVar));
        this.s.setHintTextColor(wtb.v0(wtb.H6, rtbVar));
        this.s.setCursorColor(wtb.v0(i, rtbVar));
        this.s.setHighlightColor(wtb.v0(wtb.lg, rtbVar));
        this.s.setHandlesColor(wtb.v0(wtb.mg, rtbVar));
        ImageView imageView = this.w;
        int i2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, mode));
        this.w.setBackground(wtb.f0(this.t0, 1, -1));
        this.E.setColorFilter(new PorterDuffColorFilter(this.r0, mode));
        this.E.setBackground(wtb.f0(this.t0, 1, -1));
    }

    @Override
    public final boolean j(r7 r7Var) {
        if (r7Var == null && this.T == null) {
            return false;
        }
        return true;
    }

    @Override
    public final gm0 k(jra jraVar) {
        im0 im0Var = this.B0;
        if (im0Var == null) {
            im0Var = this.a0;
        }
        if (im0Var == null) {
            return null;
        }
        gm0 c = im0Var.c(jraVar, null, false);
        c.q(this.b0);
        np8.r(c, ol.M(23.0f), 6.0f);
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
        ds7.e().b(this, ds7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0 = false;
        this.n0 = false;
        ds7.e().n(this, ds7.q4);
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
                        g = np8.g(i7, measuredWidth, 2, i9);
                        i6 = layoutParams.rightMargin;
                    } else {
                        i5 = i9;
                        int g2 = (np8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                        childAt.layout(i5, g2, measuredWidth + i5, measuredHeight + g2);
                    }
                }
                i5 = g - i6;
                int g22 = (np8.g(rowHeight, measuredHeight, 2, rowTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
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
        wqa wqaVar = this.b;
        boolean z2 = true;
        if (((Drawable) wqaVar.b) != null) {
            z = true;
        } else {
            z = false;
        }
        int M3 = ((rowHeight - ol.M(46.0f)) / 2) + rowTop;
        e0(wqaVar, ol.M(6.0f), M3, 0);
        gra graVar = this.d;
        float f2 = 0.0f;
        if (graVar != null && graVar.getVisibility() != 8) {
            f = this.d.getTargetPillWidth();
        } else {
            f = 0.0f;
        }
        float H = H(true);
        if (z) {
            M = ol.M(64.0f);
        } else {
            M = ol.M(18.0f);
        }
        if (f <= 0.0f && H <= 0.0f) {
            M2 = 0;
        } else {
            M2 = ol.M(18.0f) + ((int) (f + H));
        }
        int max = Math.max(Math.max(M, M2), this.J0);
        zqa zqaVar = this.c;
        if (zqaVar.e != max) {
            zqaVar.e = max;
            zqaVar.requestLayout();
        }
        e0(zqaVar, 0, rowTop, 0);
        zqaVar.getLayoutParams().height = rowHeight;
        gra graVar2 = this.d;
        if (graVar2 != null) {
            e0(graVar2, 0, rowTop, ol.M(10.0f));
            this.d.getLayoutParams().height = rowHeight;
        }
        gra graVar3 = this.e;
        if (graVar3 != null) {
            e0(graVar3, 0, rowTop, ol.M(10.0f));
            this.e.getLayoutParams().height = rowHeight;
        }
        if (this.f != null) {
            gra graVar4 = this.e;
            if (graVar4 != null) {
                f2 = graVar4.getTargetPillWidth();
            }
            int M4 = ol.M(18.0f) + ((int) f2);
            un unVar = this.h;
            if (unVar == null || unVar.getTag() == null) {
                z2 = false;
            }
            un unVar2 = this.f;
            if (z2) {
                int i5 = (rowHeight / 2) + rowTop;
                e0(unVar2, ol.M(66.0f), i5 - ol.M(22.0f), M4);
                this.f.getLayoutParams().height = ol.M(22.0f);
                e0(this.h, ol.M(66.0f), ol.M(1.0f) + i5, M4);
                this.h.getLayoutParams().height = ol.M(18.0f);
            } else {
                e0(unVar2, ol.M(66.0f), rowTop, M4);
                this.f.getLayoutParams().height = rowHeight;
            }
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            int searchPillLeft = (int) getSearchPillLeft();
            int M5 = ol.M(6.0f);
            if (this.G) {
                i3 = ol.M(52.0f);
            } else {
                i3 = 0;
            }
            e0(frameLayout, searchPillLeft, M3, M5 + i3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            e0(imageView, 0, M3, ol.M(6.0f));
        }
        dra draVar = this.n;
        if (draVar != null) {
            e0(draVar, 0, M3, ol.M(6.0f));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return !this.L0;
    }

    public final void p(View view, wx5 wx5Var) {
        float I = I(view.getX(), view.getPivotX(), view.getScaleX(), view.getWidth());
        float I2 = I(view.getY(), view.getPivotY(), view.getScaleY(), view.getHeight());
        float scaleX = view.getScaleX() * (view.getWidth() / 2.0f);
        float scaleY = view.getScaleY() * (view.getHeight() / 2.0f);
        RectF rectF = this.I0;
        rectF.set(I - scaleX, I2 - scaleY, I + scaleX, I2 + scaleY);
        this.H0.rewind();
        this.H0.addRoundRect(rectF, scaleY, scaleY, Path.Direction.CW);
        wx5Var.a(this.H0);
    }

    public final void q() {
        float S1;
        if (this.n == null) {
            return;
        }
        float actionModeFactor = (1.0f - getActionModeFactor()) * (1.0f - getSearchFactor());
        float visibleFactor = this.n.getVisibleFactor() * actionModeFactor;
        a0(this.n, visibleFactor);
        if (this.n.c == cra.a) {
            S1 = ol.S1(0.6f, 1.0f, visibleFactor);
        } else {
            S1 = ol.S1(0.8f, 1.0f, actionModeFactor);
        }
        if (this.N0 > 0.0f && this.O0 > 0) {
            int M = ol.M(46.0f);
            S1 *= ol.S1(1.0f, Math.min(1.0f, this.O0 / M), this.N0);
            dra draVar = this.n;
            draVar.setPivotX(draVar.getWidth());
            this.n.setPivotY(0.0f);
            this.n.setTranslationY(ol.S1(0.0f, this.P0 - ((getRowHeight() - M) / 2.0f), this.N0));
        } else if (this.n.getTranslationY() != 0.0f || (this.n.getPivotY() == 0.0f && this.n.getHeight() > 0)) {
            dra draVar2 = this.n;
            draVar2.setPivotX(draVar2.getWidth() / 2.0f);
            dra draVar3 = this.n;
            draVar3.setPivotY(draVar3.getHeight() / 2.0f);
            this.n.setTranslationY(0.0f);
        }
        this.n.setScaleX(S1);
        this.n.setScaleY(S1);
    }

    public final void r() {
        float f;
        gra graVar;
        gra graVar2;
        float f2;
        gra graVar3;
        gra graVar4;
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        float f3 = 1.0f - actionModeFactor;
        float f4 = searchFactor * f3;
        float f5 = (1.0f - searchFactor) * f3;
        float S1 = ol.S1(1.0f, 0.94f, Math.max(searchFactor, actionModeFactor));
        zqa zqaVar = this.c;
        a0(zqaVar, this.M0 * f5);
        zqaVar.setScaleX(S1);
        zqaVar.setScaleY(S1);
        q();
        gra graVar5 = this.d;
        int i = 0;
        if (graVar5 != null) {
            graVar5.setTranslationX(-H(false));
            a0(this.d, f5);
            float S12 = ol.S1(0.7f, 1.0f, f5);
            this.d.setPivotX(graVar3.getWidth() - ol.M(19.0f));
            this.d.setPivotY(graVar4.getHeight() / 2.0f);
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
                    ((ai9) ((xqa) childAt)).setSearchCloseMorph(f2);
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
        gra graVar6 = this.e;
        if (graVar6 != null) {
            a0(graVar6, actionModeFactor);
            float S13 = ol.S1(0.7f, 1.0f, actionModeFactor);
            this.e.setPivotX(graVar.getWidth() - ol.M(19.0f));
            this.e.setPivotY(graVar2.getHeight() / 2.0f);
            this.e.setScaleX(S13);
            this.e.setScaleY(S13);
        }
        un unVar = this.f;
        if (unVar != null) {
            a0(unVar, actionModeFactor);
            this.f.setTranslationX((-ol.M(16.0f)) * f3);
        }
        un unVar2 = this.h;
        if (unVar2 != null) {
            a0(unVar2, actionModeFactor);
            this.h.setTranslationX((-ol.M(16.0f)) * f3);
        }
        ImageView imageView = this.E;
        if (imageView != null) {
            if (this.G) {
                f = f4;
            } else {
                f = 0.0f;
            }
            a0(imageView, f);
            this.E.setScaleX(ol.S1(0.5f, 1.0f, f));
            this.E.setScaleY(ol.S1(0.5f, 1.0f, f));
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            a0(frameLayout, f4);
            RectF rectF = this.E0;
            x(rectF);
            this.r.setTranslationX(Math.max(0.0f, rectF.left - getSearchPillLeft()));
        }
        wqa wqaVar = this.b;
        if (((Drawable) wqaVar.b) != null) {
            wqaVar.setVisibility(0);
            wqaVar.setAlpha(1.0f);
            wqaVar.setScaleX(1.0f);
            wqaVar.setScaleY(1.0f);
        } else {
            if (actionModeFactor <= 0.0f) {
                i = 8;
            }
            wqaVar.setVisibility(i);
            wqaVar.setAlpha(actionModeFactor);
            wqaVar.setScaleX(ol.S1(0.6f, 1.0f, actionModeFactor));
            wqaVar.setScaleY(ol.S1(0.6f, 1.0f, actionModeFactor));
        }
        wqaVar.invalidate();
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
        wqa wqaVar = this.b;
        Drawable drawable = (Drawable) wqaVar.b;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        ta4 ta4Var = (ta4) wqaVar.f;
        if (drawable != null && ((ara) wqaVar.h).O()) {
            wqaVar.c(mutate);
            wqaVar.c = (Drawable) wqaVar.b;
            ta4Var.c(0.0f);
            ta4Var.a(1.0f);
        } else {
            wqaVar.c(mutate);
        }
        if (!z) {
            r();
            requestLayout();
        }
    }

    public void setButtonsGlass(im0 im0Var) {
        this.d0 = im0Var;
        if (this.a0 != null) {
            A();
        }
    }

    public void setButtonsGlassColorProvider(yl0 yl0Var) {
        this.c0 = yl0Var;
        if (yl0Var == null) {
            yl0Var = this.b0;
        }
        gm0 gm0Var = this.P;
        if (gm0Var != null) {
            gm0Var.q(yl0Var);
            this.Q.q(yl0Var);
            this.R.q(yl0Var);
            this.S.q(yl0Var);
        }
        gm0 gm0Var2 = this.T;
        if (gm0Var2 != null) {
            gm0Var2.q(yl0Var);
        }
        invalidate();
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setEnabled(z);
        gra graVar = this.d;
        if (graVar != null) {
            graVar.setEnabled(z);
        }
        dra draVar = this.n;
        if (draVar != null) {
            draVar.setEnabled(z);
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

    public void setMenuGlassColorProvider(yl0 yl0Var) {
        this.z0 = yl0Var;
    }

    @Override
    public void setMenuGlassFrostedProgress(float f) {
        y25 y25Var = this.C0;
        if (y25Var != null) {
            y25Var.k(f);
        }
    }

    public void setMenuGlassStroke(boolean z) {
        this.A0 = z;
    }

    public void setMenuOverlayProvider(hic hicVar) {
        this.e0 = hicVar;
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
        if (view != null && !(view instanceof xqa)) {
            nf6.i("the anchor must implement SearchCloseAnchor");
            return;
        }
        View view2 = this.F;
        if (view2 != null && view2 != view) {
            ((ai9) ((xqa) view2)).setSearchCloseMorph(0.0f);
            a0(this.F, 1.0f);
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

    public void setSearchFilter(jk4 jk4Var) {
        F();
        this.J.add(jk4Var);
        T();
    }

    public void setSearchItem(hra hraVar) {
        if (hraVar == null && this.K != null && this.N) {
            w(true);
        }
        this.K = hraVar;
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
        zqa zqaVar = this.c;
        tra traVar = zqaVar.b;
        if (traVar != null && traVar.getVisibility() != 8 && !TextUtils.isEmpty(charSequence) && !TextUtils.equals(zqaVar.d, charSequence)) {
            zqaVar.d = charSequence;
            tra traVar2 = zqaVar.c;
            if (traVar2 == null) {
                traVar2 = zqaVar.b();
                zqaVar.c = traVar2;
            }
            tra traVar3 = zqaVar.b;
            zqaVar.b = traVar2;
            zqaVar.c = traVar3;
            traVar2.animate().cancel();
            zqaVar.b.l(charSequence, false);
            zqaVar.b.setVisibility(0);
            zqaVar.b.setAlpha(0.0f);
            zqaVar.b.setTranslationY(ol.M(6.0f));
            ViewPropertyAnimator duration = zqaVar.b.animate().alpha(1.0f).translationY(0.0f).setDuration(380L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            traVar3.animate().cancel();
            traVar3.animate().alpha(0.0f).translationY(-ol.M(6.0f)).setDuration(380L).setInterpolator(j63Var).withEndAction(new yqa(traVar3, (byte) 0)).start();
            zqaVar.requestLayout();
        } else if (!TextUtils.equals(zqaVar.d, charSequence)) {
            zqaVar.d(charSequence);
        }
    }

    public void setSubtitleColor(int i) {
        this.w0 = true;
        this.q0 = i;
        this.c.f();
    }

    public void setTitle(CharSequence charSequence) {
        zqa zqaVar = this.c;
        int i = 0;
        zqaVar.c(0);
        tra[] traVarArr = zqaVar.a;
        tra traVar = traVarArr[1];
        if (traVar != null) {
            traVar.animate().cancel();
            traVarArr[1].setVisibility(8);
        }
        traVarArr[0].animate().cancel();
        traVarArr[0].setAlpha(1.0f);
        traVarArr[0].setTranslationY(0.0f);
        traVarArr[0].k(charSequence);
        tra traVar2 = traVarArr[0];
        if (TextUtils.isEmpty(charSequence)) {
            i = 4;
        }
        traVar2.setVisibility(i);
    }

    public void setTitleColor(int i) {
        this.v0 = true;
        this.p0 = i;
        this.c.f();
    }

    public void setTitleGlass(boolean z) {
        if (this.U != z) {
            this.U = z;
            A();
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
            if (((jk4) arrayList.get(size)).h) {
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
        gra graVar = this.d;
        if (graVar != null) {
            graVar.h();
        }
        gra graVar2 = this.e;
        if (graVar2 != null) {
            graVar2.h();
        }
        un unVar = this.f;
        if (unVar != null) {
            unVar.setTextColor(this.s0);
        }
        dra draVar = this.n;
        if (draVar != null) {
            draVar.c();
        }
        un unVar2 = this.h;
        if (unVar2 != null) {
            unVar2.setTextColor(this.q0);
        }
        if (this.s != null) {
            i0();
        }
        gm0 gm0Var = this.P;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        gm0 gm0Var2 = this.Q;
        if (gm0Var2 != null) {
            gm0Var2.updateColors();
        }
        gm0 gm0Var3 = this.T;
        if (gm0Var3 != null) {
            gm0Var3.updateColors();
        }
        invalidate();
    }

    public final void v(boolean z) {
        jra jraVar = this.f0;
        if (jraVar != null) {
            jraVar.a(z);
        }
    }

    public final void w(boolean z) {
        boolean z2;
        j63 j63Var;
        long j;
        if (this.N) {
            n7 searchListener = getSearchListener();
            if (searchListener == null || searchListener.b()) {
                int i = 0;
                this.N = false;
                this.s.clearFocus();
                if (z) {
                    ol.u1(this.s);
                }
                gra graVar = this.d;
                if (graVar != null && graVar.getVisibility() != 8 && this.d.getPillWidth() > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    j63Var = j63.h;
                } else {
                    j63Var = j63.f;
                }
                cn0 cn0Var = this.h0;
                cn0Var.c = j63Var;
                ta4 ta4Var = cn0Var.h;
                if (ta4Var != null) {
                    ta4Var.c = j63Var;
                }
                if (z2) {
                    j = 380;
                } else {
                    j = 220;
                }
                cn0Var.d = j;
                if (ta4Var != null) {
                    ta4Var.d = j;
                }
                cn0Var.a(false, O());
                r();
                if (searchListener != null) {
                    while (true) {
                        ArrayList arrayList = this.J;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        if (((jk4) arrayList.get(i)).h) {
                            searchListener.j((jk4) arrayList.get(i));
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
        int M = ol.M(6.0f);
        float M2 = ol.M(23.0f);
        float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
        float searchFactor = getSearchFactor();
        float actionModeFactor = getActionModeFactor();
        gra graVar = this.d;
        float f6 = 0.0f;
        if (graVar != null && graVar.getVisibility() != 8) {
            f = this.d.getPillWidth();
        } else {
            f = 0.0f;
        }
        gra graVar2 = this.e;
        if (graVar2 != null) {
            f2 = graVar2.getPillWidth();
        } else {
            f2 = 0.0f;
        }
        if (f <= 0.0f) {
            if (f2 <= 0.0f) {
                float f7 = (1.0f - actionModeFactor) * searchFactor;
                float M3 = (1.0f - f7) * ol.M(12.0f);
                float S1 = ol.S1(0.85f, 1.0f, f7) * M2;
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
            f = ol.S1(f, f2, actionModeFactor);
            f3 = 1.0f;
        }
        float f8 = (1.0f - actionModeFactor) * searchFactor;
        float f9 = M2 * 2.0f;
        float f10 = f / f9;
        float S12 = ol.S1(0.8f, 1.0f, f3) * Math.min(1.0f, f10);
        float width2 = (getWidth() - M) - H(false);
        float max = width2 - Math.max(f, f9);
        float f11 = rowHeight - M2;
        float f12 = rowHeight + M2;
        if (S12 < 1.0f) {
            float f13 = (max + width2) / 2.0f;
            float B = my6.B(1.0f, S12, M2, (width2 - max) / 2.0f);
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
        rectF.set(ol.S1(max, getSearchPillLeft(), f8), ol.S1(f4, f11, f8), ol.S1(width2, getWidth() - M, f8), ol.S1(f5, f12, f8));
        return ol.S1(Math.min(1.0f, f10) * f3, 1.0f, f8);
    }

    public final boolean y(RectF rectF) {
        int M;
        float actionModeFactor = (1.0f - getActionModeFactor()) * getSearchFactor();
        if (this.G && actionModeFactor > 0.0f) {
            int M2 = ol.M(6.0f);
            float M3 = ol.M(23.0f);
            float rowHeight = (getRowHeight() / 2.0f) + getRowTop();
            float width = getWidth() - M2;
            float f = width - (2.0f * M3);
            View view = this.F;
            if (view != null && view.getParent() == this && view.getVisibility() != 8) {
                ai9 ai9Var = (ai9) ((xqa) view);
                float M4 = ol.M(6.0f);
                rectF.set(M4, M4, ai9Var.getWidth() - M, ai9Var.getHeight() - M);
                rectF.offset(view.getX(), view.getY());
            } else {
                rectF.set(f, rowHeight - M3, width, rowHeight + M3);
            }
            rectF.set(ol.S1(rectF.left, f, actionModeFactor), ol.S1(rectF.top, rowHeight - M3, actionModeFactor), ol.S1(rectF.right, width, actionModeFactor), ol.S1(rectF.bottom, rowHeight + M3, actionModeFactor));
            return true;
        }
        return false;
    }

    public final gra z() {
        if (this.e == null) {
            gra graVar = new gra(getContext(), this, true);
            this.e = graVar;
            View view = this.b;
            addView(graVar, indexOfChild(view), sye.e(-2, -2, 53));
            un unVar = new un(getContext(), true, true, true);
            this.f = unVar;
            unVar.setTextSize(ol.M(18.0f));
            this.f.setTypeface(ol.o());
            this.f.setTextColor(this.s0);
            this.f.setGravity(19);
            this.f.setEllipsizeByGradient(true);
            this.f.b(0.6f, 320L, j63.h);
            addView(this.f, indexOfChild(view), sye.e(-1, -2, 51));
            r();
        }
        return this.e;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public View getMenuHostView() {
        return this;
    }

    @Override
    public final void G(float f, int i) {
    }
}
