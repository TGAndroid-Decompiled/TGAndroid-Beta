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
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ob2 extends m42 implements r28 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final az9 N;
    public final fz9 O;
    public ehc P;
    public n94 Q;
    public boolean R;
    public boolean S;
    public int T;
    public pw9 U;
    public int V;
    public d76 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final eb2 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public qj7 o0;
    public final eb2 p0;

    public ob2(int i, y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        kb2 kb2Var = new kb2(this);
        this.b0 = -1;
        this.h0 = new eb2(this, (byte) 3);
        this.i0 = true;
        this.p0 = new eb2(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        az9 az9Var = new az9(context, i, z6cVar, new la7(this, z6cVar, false, (byte) 14));
        this.N = az9Var;
        az9Var.setAdaptiveLinkDialogs(false);
        az9Var.setAllowTapAboveContent(false);
        addView(az9Var, eff.e(-1, -1, 119));
        addView(az9Var.getOverlayView(), eff.e(-1, -1, 119));
        a(az9Var);
        az9Var.K4();
        ox9 ox9Var = az9Var.U3;
        if (ox9Var != null) {
            ox9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        fz9 fz9Var = new fz9(context, kb2Var);
        this.O = fz9Var;
        fz9Var.setBackVisible(false);
        fz9Var.setTopGradientVisible(false);
        w0();
        addView(fz9Var, eff.e(-1, -1, 119));
        fz9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new ib2(this, (byte) 0));
    }

    public static void c0(ob2 ob2Var) {
        ob2Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        y42 y42Var = this.d;
        int J = y42Var.B2.J();
        if (J <= 0) {
            SharedPreferences f1 = cq7.f1();
            if (y42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = f1.getInt(str, cn.M(200.0f));
        }
        if (J <= 0) {
            J = cn.M(200.0f);
        }
        return J + y42Var.W.e;
    }

    public static void o0(Context context, final String str, final cxc cxcVar, z6c z6cVar) {
        String str2;
        h01 h = hd9.h(1, z6cVar, context, true);
        LinearLayout j = hd9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        int M = cn.M(8.0f);
        int i = d7c.A6;
        ShapeDrawable Z = d7c.Z(M, d7c.q1(0.05f, d7c.u0(i, z6cVar)));
        b8c K = f8c.K(0.05f, i);
        imageView.setBackground(Z);
        f8c.j(imageView, Z, K, null, z6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, eff.t(-1, -2, 49, 12, 2, 12, 0));
        d81 g = bxb.g(24, z6cVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lq0 lq0Var = new lq0(strArr, horizontalScrollView, g, zArr2, new c(strArr, (byte) 29), imageView, z6cVar, new int[]{6}, (byte) 2);
        final t04 t04Var = new t04(context, uo6.M0(2131753961, null), true, false, -1, z6cVar);
        s04 s04Var = t04Var.d;
        s04Var.setImeOptions(6);
        s04Var.setMaxLines(5);
        int M2 = cn.M(24.0f);
        int i2 = d7c.X5;
        ShapeDrawable Z2 = d7c.Z(M2, d7c.u0(i2, z6cVar));
        b8c M3 = f8c.M(i2);
        t04Var.setBackground(Z2);
        f8c.j(t04Var, Z2, M3, null, z6cVar);
        t04Var.setText(strArr[0]);
        s04Var.addTextChangedListener(new h10(strArr, lq0Var, false, (byte) 3));
        j.addView(t04Var, eff.t(-1, -2, 55, 12, 8, 12, 0));
        g.setText(uo6.M0(2131751277, null));
        j.addView(g, eff.t(-1, 48, 55, 12, 12, 12, 12));
        lq0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                s04 s04Var2 = t04.this.d;
                s04Var2.clearFocus();
                cn.x1(s04Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        cxcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i3 = d7c.U6;
        h.p0(i3);
        h.H(i3);
        g.setOnClickListener(new ij(g, zArr, cxcVar, strArr, h, (byte) 6));
        cn.h3(new cb2(t04Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        az9 az9Var = this.N;
        if (az9Var.getTranslationY() != f2) {
            az9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override
    public final boolean A() {
        if (!f0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void C() {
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
    public final void D() {
        this.b0 = -1;
        ehc ehcVar = this.P;
        if (ehcVar != null) {
            ehcVar.b();
        }
        if (this.R) {
            h0(false);
        }
    }

    @Override
    public final void F() {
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
    public final void G(float f, float f2) {
        this.n0 = f2;
        this.g0++;
        e0(f);
        j0();
    }

    @Override
    public final void H() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                p0();
            } else {
                this.d0 = false;
                e0(1.0f);
            }
        }
        this.k0 = this.d.x0();
        j0();
        y0();
    }

    @Override
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.k0 = z;
        y42 y42Var = this.d;
        int i = y42Var.e0;
        if (i < 0) {
            i = y42Var.W.g;
        }
        this.n0 = Math.max(0, i - y42Var.W.e) - y42Var.r3.a;
        int g0 = g0();
        int i2 = this.b0;
        az9 az9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = g0 + az9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (az9Var.getChildCount() > 0) {
            f = translationY - g0;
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
        e0(f2);
        this.g0 = 0;
        if (this.d0) {
            eb2 eb2Var = this.h0;
            az9Var.removeCallbacks(eb2Var);
            az9Var.postOnAnimation(eb2Var);
        }
        j0();
        if (z && this.R && !this.S) {
            h0(false);
        }
        y0();
    }

    @Override
    public final void M(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        d76 d76Var;
        boolean z = this.k0;
        y42 y42Var = this.d;
        boolean x0 = y42Var.x0();
        this.k0 = x0;
        if (!x0 && z && (d76Var = this.W) != null) {
            d76Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= cn.M(20.0f)) {
            if (y42Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - cn.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            y42Var.M = true;
        } else {
            M = cn.M(52.0f);
            y42Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + y42Var.W.c + M;
        az9 az9Var = this.N;
        if (!az9Var.p3() && !this.R && y42Var.e2) {
            i3 = cn.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = y42Var.W.e;
        } else {
            i4 = 0;
        }
        int v = hd9.v(110.0f, i4, i3) + this.T;
        if (az9Var.getPaddingTop() != currentActionBarHeight || az9Var.getPaddingBottom() != v) {
            this.m0 = true;
            az9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        y0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(m42 m42Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        r0(false);
        post(new eb2(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        qh7 qh7Var;
        lx1 lx1Var;
        pma pmaVar;
        long j2;
        qh7 qh7Var2;
        ju1 ju1Var;
        y12 y12Var;
        ju1 ju1Var2;
        int i3 = this.M;
        boolean J4 = cq7.w1(i3).J4();
        az9 az9Var = this.N;
        if (!J4 && !yuc.h(i3).p() && f0a.d(az9Var.w3, az9Var.x3)) {
            kx9.z0(this.c, getContext(), new gb2(az9Var, (byte) 0), new eb2(this, (byte) 2));
            return false;
        }
        if (az9Var.p3() && !az9Var.r3()) {
            if (!az9Var.R3()) {
                fz9 fz9Var = this.O;
                if (fz9Var != null) {
                    fz9Var.setSendEnabled(az9Var.R3());
                    return false;
                }
            } else {
                boolean J42 = cq7.w1(i3).J4();
                y42 y42Var = this.d;
                if (!J42) {
                    e eVar = y42Var.n1;
                    if ((eVar instanceof wx1) && (ju1Var2 = ((wx1) eVar).e0) != null) {
                        ju1Var2.J1(f0a.g(az9Var.w3), z, i, i2);
                        y42Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList e3 = az9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = az9Var.G2();
                        ArrayList D2 = az9Var.D2();
                        ArrayList a = e0a.a(i3, e3);
                        e eVar2 = y42Var.n1;
                        if (eVar2 instanceof wx1) {
                            wx1 wx1Var = (wx1) eVar2;
                            qh7 qh7Var3 = wx1Var.J5;
                            qh7 qh7Var4 = wx1Var.q4;
                            lx1 lx1Var2 = wx1Var.H5;
                            long q7 = wx1Var.q7();
                            pmaVar = wx1Var.e7();
                            qh7Var = qh7Var4;
                            lx1Var = lx1Var2;
                            j2 = q7;
                            qh7Var2 = qh7Var3;
                        } else {
                            qh7Var = null;
                            lx1Var = null;
                            pmaVar = null;
                            j2 = 0;
                            qh7Var2 = null;
                        }
                        epa.Q(k5.a(y42Var.Q2), e3, G2, D2, a, y42Var.j0(), qh7Var2, qh7Var, lx1Var, z, i, i2, pmaVar, j, j2, 0L);
                        e eVar3 = y42Var.n1;
                        if ((eVar3 instanceof wx1) && (ju1Var = ((wx1) eVar3).e0) != null && (y12Var = ju1Var.R3) != null) {
                            y12Var.p(null, z, i, i2, 0L);
                        }
                        y42Var.V(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X() {
        return !this.N.p3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(d76 d76Var, mn0 mn0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, d76 d76Var2) {
        boolean z;
        if (mn0Var != null && mn0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        d76Var.i(z, i, null, str, new br1(this, mn0Var, pageBlock, d76Var2, (byte) 7));
        d76Var.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        d76Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        az9 az9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof wx1) && az9Var.v2() && l0()) {
                yw2.v(null, 2131745564, new b61(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!az9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        n94 n94Var;
        az9 az9Var = this.N;
        ny9 ny9Var = az9Var.y3;
        q5c q5cVar = az9Var.z3;
        if (!ny9Var.w() || !q5cVar.onTouchEvent(motionEvent)) {
            if (this.S && (n94Var = this.Q) != null) {
                height = (int) n94Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - cn.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > cn.M(60.0f) && motionEvent.getY() < M)) && q5cVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && az9Var.n3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.f0 != null) {
            return;
        }
        if (!this.e0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        az9 az9Var = this.N;
        if (az9Var == null || !az9Var.p3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = uo6.M0(2131753946, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131753947, null);
        alertDialog$Builder.g(uo6.M0(2131751521, null), new we(this) {
            public final ob2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i) {
                byte b = r2;
                ob2 ob2Var = this.b;
                switch (b) {
                    case 0:
                        ob2Var.l0();
                        ob2Var.d.dismiss();
                        return;
                    default:
                        ob2Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(uo6.M0(2131745508, null), new we(this) {
            public final ob2 b;

            {
                this.b = this;
            }

            @Override
            public final void y(ef efVar2, int i) {
                byte b = r2;
                ob2 ob2Var = this.b;
                switch (b) {
                    case 0:
                        ob2Var.l0();
                        ob2Var.d.dismiss();
                        return;
                    default:
                        ob2Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        az9 az9Var = this.N;
        if (az9Var.getChildCount() <= 0) {
            return az9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < az9Var.getChildCount(); i2++) {
            View childAt = az9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return az9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        az9 az9Var = this.N;
        if (az9Var.getChildCount() <= 0) {
            int paddingTop = az9Var.getPaddingTop();
            this.a0 = paddingTop;
            az9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < az9Var.getChildCount(); i2++) {
            View childAt = az9Var.getChildAt(i2);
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
        y42 y42Var = this.d;
        if (!z2 && az9Var.getTranslationY() == 0.0f && !y42Var.k() && !y42Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) az9Var.getTranslationY());
        az9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - y42Var.W.c;
        int M = cn.M(7.0f);
        if (i3 < cn.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        y42 y42Var = this.d;
        y42Var.getClass();
        return (paddingTop - y42Var.W.c) - a.getCurrentActionBarHeight();
    }

    public f5c getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.S) {
            this.S = false;
            n94 n94Var = this.Q;
            if (n94Var != null) {
                n94Var.r(false);
                if (!z) {
                    this.Q.z();
                }
            }
        }
        this.U = null;
        n94 n94Var2 = this.Q;
        if (n94Var2 != null) {
            n94Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        fz9 fz9Var = this.O;
        if (fz9Var != null) {
            fz9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final void i0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        az9 az9Var = this.N;
        arrayList.add(az9Var);
        arrayList.add(az9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.S) {
            i = cn.M(245.0f);
        } else {
            i = this.T;
        }
        n94 n94Var = this.Q;
        float f4 = 0.0f;
        if (n94Var != null) {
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
            n94Var.setTranslationY(f2);
        }
        fz9 fz9Var = this.O;
        if (fz9Var != null) {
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
            fz9Var.getBottomContainer().animate().cancel();
            fz9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            fz9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = fz9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(k93.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        y42 y42Var = this.d;
        if (y42Var.n1 == null) {
            return;
        }
        y42 y42Var2 = new y42(getContext(), y42Var.n1, false, false, true, this.c);
        y42Var2.g3 = new lb2(this, y42Var2);
        y42Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        y42Var2.X0(1, true);
        y42Var2.Z(i);
        y42Var2.y4 = new fb2(this, y42Var2);
        y42Var2.c1 = new fb2(this, y42Var2);
        y42Var2.b1 = new mb2(this, y42Var2);
        y42Var2.v0();
        if (i2 != 0) {
            y42Var2.I0(i2);
        }
        y42Var2.u(true, false);
        y42Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.n1;
        if (eVar instanceof wx1) {
            wx1 wx1Var = (wx1) eVar;
            az9 az9Var = this.N;
            if (!az9Var.v2()) {
                return false;
            }
            TL_iv.RichMessage n2 = az9Var.n2();
            i57.e0(k5.a(this.M).a).V1(wx1Var.a(), wx1Var.T5(wx1Var.J5), "", null, null, null, null, 0L, false, false, n2);
            ju1 ju1Var = wx1Var.e0;
            if (ju1Var != null) {
                ju1Var.setRichDraftPreview(n2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final pw9 m0() {
        az9 az9Var = this.N;
        pw9 focusedEditTextOrNull = az9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        pw9 pw9Var = this.U;
        if (pw9Var != null) {
            return pw9Var;
        }
        return az9Var.U2();
    }

    public final int n0(pw9 pw9Var) {
        if (pw9Var == this.U && this.N.getFocusedEditTextOrNull() != pw9Var) {
            return Math.min(this.V, pw9Var.length());
        }
        return Math.max(0, pw9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.M).b(this, v28.o5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.M).n(this, v28.o5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new av1(this, (byte) 8));
        ofFloat.addListener(new p01(this, (byte) 24));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k93.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.R;
        y42 y42Var = this.d;
        az9 az9Var = this.N;
        if (z) {
            pw9 U2 = az9Var.U2();
            if (U2 != null) {
                U2.P();
                y42Var.v(U2);
            }
            h0(true);
            return;
        }
        if (this.Q == null) {
            n94 n94Var = new n94(y42Var.n1, true, false, false, getContext(), true, null, y42Var.B2, true, this.c, false, false);
            this.Q = n94Var;
            n94Var.setVisibility(8);
            n94 n94Var2 = this.Q;
            n94Var2.z2 = false;
            n94Var2.setBottomInset(y42Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new nb2(this));
            addView(this.Q, eff.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        pw9 U22 = az9Var.U2();
        if (U22 != null) {
            y42Var.j(U22);
        }
        fz9 fz9Var = this.O;
        if (fz9Var != null) {
            fz9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.N.p3() && !this.R) {
            z2 = false;
        } else {
            z2 = true;
        }
        y42 y42Var = this.d;
        s32 s32Var = y42Var.E2;
        if (y42Var.z4 != z2) {
            y42Var.z4 = z2;
            if (y42Var.e2) {
                s32Var.animate().cancel();
                if (!z2) {
                    s32Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = s32Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = cn.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new i32(y42Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    s32Var.setAlpha(f);
                    if (z2) {
                        f2 = cn.M(48.0f);
                    }
                    s32Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    s32Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !y42Var.V0 && y42Var.e2) {
            i2 = cn.M(62.0f);
        }
        this.j0 = i2;
        j0();
        if (this.i0 == z2) {
            this.i0 = !z2;
            requestLayout();
        }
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
                n94 n94Var = this.Q;
                if (n94Var != null) {
                    n94Var.r(false);
                    this.Q.z();
                }
                j0();
                return false;
            }
        } else if (this.R) {
            h0(false);
            return false;
        } else if (!this.N.K2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.N.p3() && !this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            y42 y42Var = this.d;
            if (!y42Var.V0 && y42Var.e2) {
                i = cn.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            j0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob2.t0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        fz9 fz9Var = this.O;
        if (fz9Var != null) {
            az9 az9Var = this.N;
            boolean v2 = az9Var.v2();
            ox9 ox9Var = az9Var.U3;
            if (ox9Var != null && !ox9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = fz9Var.r;
            ImageView imageView2 = fz9Var.n;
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

    public final void w0() {
        boolean z;
        fz9 fz9Var = this.O;
        if (fz9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!cq7.w1(i).J4() && !yuc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            e22 sendButton = fz9Var.getSendButton();
            if (z) {
                az9 az9Var = this.N;
                if (f0a.d(az9Var.w3, az9Var.x3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            fz9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void x() {
        qj7 qj7Var = this.o0;
        if (qj7Var != null) {
            qj7Var.g();
            this.o0 = null;
        }
        ehc ehcVar = this.P;
        if (ehcVar != null) {
            ehcVar.b();
        }
        az9 az9Var = this.N;
        if (az9Var != null) {
            az9Var.A2();
        }
        n94 n94Var = this.Q;
        if (n94Var != null) {
            n94Var.A();
        }
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob2.x0():void");
    }

    @Override
    public final boolean y() {
        az9 az9Var = this.N;
        if (az9Var != null) {
            az9Var.A2();
            return false;
        }
        return false;
    }

    public final void y0() {
        fz9 fz9Var = this.O;
        if (fz9Var == null) {
            return;
        }
        y42 y42Var = this.d;
        int i = y42Var.W.c;
        y42Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - cn.M(44.0f)) / 2) + i) - cn.M(8.0f);
        fz9Var.setTopButtonsOffset(currentActionBarHeight);
        fz9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }
}
