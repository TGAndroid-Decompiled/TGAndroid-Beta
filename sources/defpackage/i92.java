package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i92 extends k22 implements ax7 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final fs9 N;
    public final ks9 O;
    public sve P;
    public u54 Q;
    public boolean R;
    public boolean S;
    public int T;
    public wp9 U;
    public int V;
    public h16 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final a92 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public be7 o0;
    public final a92 p0;

    public i92(int i, w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        kq6 kq6Var = new kq6(this, (byte) 21);
        this.b0 = -1;
        this.h0 = new a92(this, (byte) 3);
        this.i0 = true;
        this.p0 = new a92(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        fs9 fs9Var = new fs9(context, i, uleVar, new gj2(this, uleVar, false, (byte) 16));
        this.N = fs9Var;
        fs9Var.setAdaptiveLinkDialogs(false);
        fs9Var.setAllowTapAboveContent(false);
        addView(fs9Var, euh.e(-1, -1, 119));
        addView(fs9Var.getOverlayView(), euh.e(-1, -1, 119));
        a(fs9Var);
        fs9Var.K4();
        uq9 uq9Var = fs9Var.U3;
        if (uq9Var != null) {
            uq9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        ks9 ks9Var = new ks9(context, kq6Var);
        this.O = ks9Var;
        ks9Var.setBackVisible(false);
        ks9Var.setTopGradientVisible(false);
        w0();
        addView(ks9Var, euh.e(-1, -1, 119));
        ks9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, (byte) 0));
    }

    private int getEmojiPanelHeight() {
        String str;
        w22 w22Var = this.d;
        int J = w22Var.B2.J();
        if (J <= 0) {
            SharedPreferences f1 = mk7.f1();
            if (w22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = f1.getInt(str, nm.M(200.0f));
        }
        if (J <= 0) {
            J = nm.M(200.0f);
        }
        return J + w22Var.W.e;
    }

    public static void p0(Context context, final String str, final ubf ubfVar, ule uleVar) {
        String str2;
        dz0 h = y69.h(1, uleVar, context, true);
        LinearLayout j = y69.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        int M = nm.M(8.0f);
        int i = yle.A6;
        ShapeDrawable Z = yle.Z(M, yle.q1(0.05f, yle.u0(i, uleVar)));
        wme K = ane.K(0.05f, i);
        imageView.setBackground(Z);
        ane.j(imageView, Z, K, null, uleVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, euh.t(-1, -2, 49, 12, 2, 12, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lp0 lp0Var = new lp0((Object) strArr, (Object) horizontalScrollView, (Object) h2, (Serializable) zArr2, (Object) new d(strArr, (byte) 29), (Object) imageView, (Object) uleVar, (Object) new int[]{6}, (byte) 2);
        final qx3 qx3Var = new qx3(context, fj6.M0(2131753961, null), true, false, -1, uleVar);
        px3 px3Var = qx3Var.d;
        px3Var.setImeOptions(6);
        px3Var.setMaxLines(5);
        int M2 = nm.M(24.0f);
        int i2 = yle.X5;
        ShapeDrawable Z2 = yle.Z(M2, yle.u0(i2, uleVar));
        wme M3 = ane.M(i2);
        qx3Var.setBackground(Z2);
        ane.j(qx3Var, Z2, M3, null, uleVar);
        qx3Var.setText(strArr[0]);
        px3Var.addTextChangedListener(new q00(strArr, lp0Var, false, (byte) 3));
        j.addView(qx3Var, euh.t(-1, -2, 55, 12, 8, 12, 0));
        h2.setText(fj6.M0(2131751277, null));
        j.addView(h2, euh.t(-1, 48, 55, 12, 12, 12, 12));
        lp0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                px3 px3Var2 = qx3.this.d;
                px3Var2.clearFocus();
                nm.x1(px3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        ubfVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i3 = yle.U6;
        h.q0(i3);
        h.F(i3);
        h2.setOnClickListener(new yi(h2, zArr, ubfVar, strArr, h, (byte) 6));
        nm.i3(new y82(qx3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        fs9 fs9Var = this.N;
        if (fs9Var.getTranslationY() != f2) {
            fs9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override
    public final void B() {
        this.N.removeCallbacks(this.h0);
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        this.d0 = false;
        setListTopProgress(1.0f);
        this.b0 = -1;
    }

    @Override
    public final void C() {
        this.b0 = -1;
        sve sveVar = this.P;
        if (sveVar != null) {
            sveVar.b();
        }
        if (this.R) {
            i0(false);
        }
    }

    @Override
    public final void E() {
        this.N.removeCallbacks(this.h0);
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        this.d0 = false;
        setListTopProgress(1.0f);
        this.b0 = -1;
    }

    @Override
    public final void F(float f, float f2) {
        this.n0 = f2;
        this.g0++;
        f0(f);
        k0();
    }

    @Override
    public final void H() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                q0();
            } else {
                this.d0 = false;
                f0(1.0f);
            }
        }
        this.k0 = this.d.x0();
        k0();
        y0();
    }

    @Override
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.k0 = z;
        w22 w22Var = this.d;
        int i = w22Var.e0;
        if (i < 0) {
            i = w22Var.W.g;
        }
        this.n0 = Math.max(0, i - w22Var.W.e) - w22Var.r3.a;
        int h0 = h0();
        int i2 = this.b0;
        fs9 fs9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = h0 + fs9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (fs9Var.getChildCount() > 0) {
            f = translationY - h0;
        } else {
            f = 0.0f;
        }
        this.c0 = f;
        this.e0 = z;
        if (f != 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d0 = z2;
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        if (!z) {
            f2 = 1.0f;
        }
        f0(f2);
        this.g0 = 0;
        if (this.d0) {
            a92 a92Var = this.h0;
            fs9Var.removeCallbacks(a92Var);
            fs9Var.postOnAnimation(a92Var);
        }
        k0();
        if (z && this.R && !this.S) {
            i0(false);
        }
        y0();
    }

    @Override
    public final void M(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        h16 h16Var;
        boolean z = this.k0;
        w22 w22Var = this.d;
        boolean x0 = w22Var.x0();
        this.k0 = x0;
        if (!x0 && z && (h16Var = this.W) != null) {
            h16Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= nm.M(20.0f)) {
            if (w22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - nm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            w22Var.M = true;
        } else {
            M = nm.M(52.0f);
            w22Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + w22Var.W.c + M;
        fs9 fs9Var = this.N;
        if (!fs9Var.p3() && !this.R && w22Var.e2) {
            i3 = nm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = w22Var.W.e;
        } else {
            i4 = 0;
        }
        int v = y69.v(110.0f, i4, i3) + this.T;
        if (fs9Var.getPaddingTop() != currentActionBarHeight || fs9Var.getPaddingBottom() != v) {
            this.m0 = true;
            fs9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        y0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(k22 k22Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        s0(false);
        post(new a92(this, (byte) 5));
    }

    @Override
    public final void W() {
        this.N.E0(0);
    }

    @Override
    public final boolean X(boolean z, int i, int i2, long j, boolean z2) {
        dc7 dc7Var;
        pv1 pv1Var;
        zea zeaVar;
        long j2;
        dc7 dc7Var2;
        ts1 ts1Var;
        zz1 zz1Var;
        ts1 ts1Var2;
        int i3 = this.M;
        boolean I4 = mk7.w1(i3).I4();
        fs9 fs9Var = this.N;
        if (!I4 && !t9f.h(i3).p() && kt9.d(fs9Var.w3, fs9Var.x3)) {
            qq9.z0(this.c, getContext(), new c92(fs9Var, (byte) 0), new a92(this, (byte) 2));
            return false;
        }
        if (fs9Var.p3() && !fs9Var.r3()) {
            if (!fs9Var.R3()) {
                ks9 ks9Var = this.O;
                if (ks9Var != null) {
                    ks9Var.setSendEnabled(fs9Var.R3());
                    return false;
                }
            } else {
                boolean I42 = mk7.w1(i3).I4();
                w22 w22Var = this.d;
                if (!I42) {
                    e eVar = w22Var.n1;
                    if ((eVar instanceof yv1) && (ts1Var2 = ((yv1) eVar).e0) != null) {
                        ts1Var2.J1(kt9.g(fs9Var.w3), z, i, i2);
                        w22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList e3 = fs9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = fs9Var.G2();
                        ArrayList D2 = fs9Var.D2();
                        ArrayList a = jt9.a(i3, e3);
                        e eVar2 = w22Var.n1;
                        if (eVar2 instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar2;
                            dc7 dc7Var3 = yv1Var.K5;
                            dc7 dc7Var4 = yv1Var.q4;
                            pv1 pv1Var2 = yv1Var.I5;
                            long t7 = yv1Var.t7();
                            zeaVar = yv1Var.h7();
                            dc7Var = dc7Var4;
                            pv1Var = pv1Var2;
                            j2 = t7;
                            dc7Var2 = dc7Var3;
                        } else {
                            dc7Var = null;
                            pv1Var = null;
                            zeaVar = null;
                            j2 = 0;
                            dc7Var2 = null;
                        }
                        oha.Q(j5.a(w22Var.Q2), e3, G2, D2, a, w22Var.k0(), dc7Var2, dc7Var, pv1Var, z, i, i2, zeaVar, j, j2, 0L);
                        e eVar3 = w22Var.n1;
                        if ((eVar3 instanceof yv1) && (ts1Var = ((yv1) eVar3).e0) != null && (zz1Var = ts1Var.R3) != null) {
                            zz1Var.o(null, z, i, i2, 0L);
                        }
                        w22Var.W(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean Y() {
        return !this.N.p3();
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        fs9 fs9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof yv1) && fs9Var.v2() && m0()) {
                eu2.v(null, 2131745531, new v41(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!fs9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        u54 u54Var;
        fs9 fs9Var = this.N;
        tr9 tr9Var = fs9Var.y3;
        jke jkeVar = fs9Var.z3;
        if (!tr9Var.w() || !jkeVar.onTouchEvent(motionEvent)) {
            if (this.S && (u54Var = this.Q) != null) {
                height = (int) u54Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - nm.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                i0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > nm.M(60.0f) && motionEvent.getY() < M)) && jkeVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && fs9Var.n3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(h16 h16Var, nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, h16 h16Var2) {
        boolean z;
        if (nm0Var != null && nm0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        h16Var.i(z, i, null, str, new qp1(this, nm0Var, pageBlock, h16Var2, (byte) 7));
        h16Var.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        h16Var.B().a.setTextSize(1, i2);
    }

    public final void f0(float f) {
        if (this.f0 != null) {
            return;
        }
        if (!this.e0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean g0() {
        fs9 fs9Var = this.N;
        if (fs9Var == null || !fs9Var.p3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = fj6.M0(2131753946, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131753947, null);
        alertDialog$Builder.g(fj6.M0(2131751521, null), new re(this) {
            public final i92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                i92 i92Var = this.b;
                switch (b) {
                    case 0:
                        i92Var.m0();
                        i92Var.d.dismiss();
                        return;
                    default:
                        i92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(fj6.M0(2131745475, null), new re(this) {
            public final i92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                i92 i92Var = this.b;
                switch (b) {
                    case 0:
                        i92Var.m0();
                        i92Var.d.dismiss();
                        return;
                    default:
                        i92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    @Override
    public int getCurrentItemTop() {
        fs9 fs9Var = this.N;
        if (fs9Var.getChildCount() <= 0) {
            int paddingTop = fs9Var.getPaddingTop();
            this.a0 = paddingTop;
            fs9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < fs9Var.getChildCount(); i2++) {
            View childAt = fs9Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U == 0) {
                z = true;
            }
            if (U >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        boolean z2 = this.d0;
        w22 w22Var = this.d;
        if (!z2 && fs9Var.getTranslationY() == 0.0f && !w22Var.k() && !w22Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) fs9Var.getTranslationY());
        fs9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - w22Var.W.c;
        int M = nm.M(7.0f);
        if (i3 < nm.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        w22 w22Var = this.d;
        w22Var.getClass();
        return (paddingTop - w22Var.W.c) - a.getCurrentActionBarHeight();
    }

    public yje getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final int h0() {
        fs9 fs9Var = this.N;
        if (fs9Var.getChildCount() <= 0) {
            return fs9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < fs9Var.getChildCount(); i2++) {
            View childAt = fs9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return fs9Var.getPaddingTop();
        }
        return i;
    }

    public final void i0(boolean z) {
        if (this.S) {
            this.S = false;
            u54 u54Var = this.Q;
            if (u54Var != null) {
                u54Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        u54 u54Var2 = this.Q;
        if (u54Var2 != null) {
            u54Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        ks9 ks9Var = this.O;
        if (ks9Var != null) {
            ks9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void j(ArrayList arrayList) {
        fs9 fs9Var = this.N;
        arrayList.add(fs9Var);
        arrayList.add(fs9Var.getOverlayView());
    }

    public final void j0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.S) {
            i = nm.M(245.0f);
        } else {
            i = this.T;
        }
        u54 u54Var = this.Q;
        float f4 = 0.0f;
        if (u54Var != null) {
            if (this.R) {
                float f5 = this.T - i;
                if (this.S) {
                    f3 = this.n0;
                } else {
                    f3 = 0.0f;
                }
                f2 = f5 + f3;
            } else {
                f2 = 0.0f;
            }
            u54Var.setTranslationY(f2);
        }
        ks9 ks9Var = this.O;
        if (ks9Var != null) {
            boolean z = this.R;
            if (z) {
                f = i;
            } else {
                if (!this.k0 && this.T <= 0) {
                    i2 = this.d.W.e;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.S) {
                f -= this.n0;
            }
            ks9Var.getBottomContainer().animate().cancel();
            ks9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            ks9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = ks9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(i63.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        w22 w22Var = this.d;
        if (w22Var.n1 == null) {
            return;
        }
        w22 w22Var2 = new w22(getContext(), w22Var.n1, false, false, true, this.c);
        w22Var2.g3 = new c57(this, w22Var2, false, (byte) 15);
        w22Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        w22Var2.X0(1, true);
        w22Var2.a0(i);
        w22Var2.y4 = new b92(this, w22Var2);
        w22Var2.c1 = new b92(this, w22Var2);
        w22Var2.b1 = new g92(this, w22Var2);
        w22Var2.v0();
        if (i2 != 0) {
            w22Var2.I0(i2);
        }
        w22Var2.u(true, false);
        w22Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.n1;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            fs9 fs9Var = this.N;
            if (!fs9Var.v2()) {
                return false;
            }
            qoc n2 = fs9Var.n2();
            zz6.e0(j5.a(this.M).a).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), "", null, null, null, null, 0L, false, false, n2);
            ts1 ts1Var = yv1Var.e0;
            if (ts1Var != null) {
                ts1Var.setRichDraftPreview(n2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final wp9 n0() {
        fs9 fs9Var = this.N;
        wp9 focusedEditTextOrNull = fs9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wp9 wp9Var = this.U;
        if (wp9Var != null) {
            return wp9Var;
        }
        return fs9Var.U2();
    }

    public final int o0(wp9 wp9Var) {
        if (wp9Var == this.U && this.N.getFocusedEditTextOrNull() != wp9Var) {
            return Math.min(this.V, wp9Var.length());
        }
        return Math.max(0, wp9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.M).b(this, ex7.o5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.M).n(this, ex7.o5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new jt1(this, (byte) 8));
        ofFloat.addListener(new sz0(this, (byte) 23));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i63.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.R;
        w22 w22Var = this.d;
        fs9 fs9Var = this.N;
        if (z) {
            wp9 U2 = fs9Var.U2();
            if (U2 != null) {
                U2.P();
                w22Var.v(U2);
            }
            i0(true);
            return;
        }
        if (this.Q == null) {
            u54 u54Var = new u54(w22Var.n1, true, false, false, getContext(), true, null, w22Var.B2, true, this.c, false, false);
            this.Q = u54Var;
            u54Var.setVisibility(8);
            u54 u54Var2 = this.Q;
            u54Var2.z2 = false;
            u54Var2.setBottomInset(w22Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new h92(this));
            addView(this.Q, euh.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        wp9 U22 = fs9Var.U2();
        if (U22 != null) {
            w22Var.j(U22);
        }
        ks9 ks9Var = this.O;
        if (ks9Var != null) {
            ks9Var.setEmojiOpened(true);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        boolean z = this.S;
        if (z) {
            if (z) {
                this.S = false;
                u54 u54Var = this.Q;
                if (u54Var != null) {
                    u54Var.r(false);
                    this.Q.y();
                }
                k0();
                return false;
            }
        } else if (this.R) {
            i0(false);
            return false;
        } else if (!this.N.K2() && !g0()) {
            return true;
        }
        return false;
    }

    public final void s0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.N.p3() && !this.R) {
            z2 = false;
        } else {
            z2 = true;
        }
        w22 w22Var = this.d;
        t12 t12Var = w22Var.E2;
        if (w22Var.z4 != z2) {
            w22Var.z4 = z2;
            if (w22Var.e2) {
                t12Var.animate().cancel();
                if (!z2) {
                    t12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = t12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = nm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new j12(w22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    t12Var.setAlpha(f);
                    if (z2) {
                        f2 = nm.M(48.0f);
                    }
                    t12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    t12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !w22Var.V0 && w22Var.e2) {
            i2 = nm.M(62.0f);
        }
        this.j0 = i2;
        k0();
        if (this.i0 == z2) {
            this.i0 = !z2;
            requestLayout();
        }
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    public final void t0() {
        boolean z;
        int i = 0;
        if (!this.N.p3() && !this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            w22 w22Var = this.d;
            if (!w22Var.V0 && w22Var.e2) {
                i = nm.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            k0();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i92.u0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        ks9 ks9Var = this.O;
        if (ks9Var != null) {
            fs9 fs9Var = this.N;
            boolean v2 = fs9Var.v2();
            uq9 uq9Var = fs9Var.U3;
            if (uq9Var != null && !uq9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = ks9Var.r;
            ImageView imageView2 = ks9Var.n;
            imageView2.setEnabled(v2);
            float f2 = 0.35f;
            if (v2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
            imageView.setEnabled(z);
            if (z) {
                f2 = 1.0f;
            }
            imageView.setAlpha(f2);
        }
    }

    @Override
    public final void w() {
        be7 be7Var = this.o0;
        if (be7Var != null) {
            be7Var.g();
            this.o0 = null;
        }
        sve sveVar = this.P;
        if (sveVar != null) {
            sveVar.b();
        }
        fs9 fs9Var = this.N;
        if (fs9Var != null) {
            fs9Var.A2();
        }
        u54 u54Var = this.Q;
        if (u54Var != null) {
            u54Var.z();
        }
    }

    public final void w0() {
        boolean z;
        ks9 ks9Var = this.O;
        if (ks9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!mk7.w1(i).I4() && !t9f.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            f02 sendButton = ks9Var.getSendButton();
            if (z) {
                fs9 fs9Var = this.N;
                if (kt9.d(fs9Var.w3, fs9Var.x3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            ks9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean x() {
        fs9 fs9Var = this.N;
        if (fs9Var != null) {
            fs9Var.A2();
            return false;
        }
        return false;
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i92.x0():void");
    }

    public final void y0() {
        ks9 ks9Var = this.O;
        if (ks9Var == null) {
            return;
        }
        w22 w22Var = this.d;
        int i = w22Var.W.c;
        w22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - nm.M(44.0f)) / 2) + i) - nm.M(8.0f);
        ks9Var.setTopButtonsOffset(currentActionBarHeight);
        ks9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }
}
