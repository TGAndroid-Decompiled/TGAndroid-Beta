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
public final class ib2 extends h42 implements a38 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final uz9 N;
    public final zz9 O;
    public r1e P;
    public j94 Q;
    public boolean R;
    public boolean S;
    public int T;
    public ix9 U;
    public int V;
    public y66 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final za2 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public vj7 o0;
    public final za2 p0;

    public ib2(int i, t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        xv6 xv6Var = new xv6(this);
        this.b0 = -1;
        this.h0 = new za2(this, (byte) 3);
        this.i0 = true;
        this.p0 = new za2(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        uz9 uz9Var = new uz9(context, i, krdVar, new sa7(this, krdVar, false, (byte) 14));
        this.N = uz9Var;
        uz9Var.setAdaptiveLinkDialogs(false);
        uz9Var.setAllowTapAboveContent(false);
        addView(uz9Var, tzg.e(-1, -1, 119));
        addView(uz9Var.getOverlayView(), tzg.e(-1, -1, 119));
        a(uz9Var);
        uz9Var.K4();
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        zz9 zz9Var = new zz9(context, xv6Var);
        this.O = zz9Var;
        zz9Var.setBackVisible(false);
        zz9Var.setTopGradientVisible(false);
        w0();
        addView(zz9Var, tzg.e(-1, -1, 119));
        zz9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new db2(this, (byte) 0));
    }

    private int getEmojiPanelHeight() {
        String str;
        t42 t42Var = this.d;
        int J = t42Var.B2.J();
        if (J <= 0) {
            SharedPreferences f1 = kq7.f1();
            if (t42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = f1.getInt(str, an.M(200.0f));
        }
        if (J <= 0) {
            J = an.M(200.0f);
        }
        return J + t42Var.W.e;
    }

    public static void p0(Context context, final String str, final qhe qheVar, krd krdVar) {
        String str2;
        d01 h = de9.h(1, krdVar, context, true);
        LinearLayout j = de9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        int M = an.M(8.0f);
        int i = ord.A6;
        ShapeDrawable Z = ord.Z(M, ord.q1(0.05f, ord.u0(i, krdVar)));
        msd K = qsd.K(0.05f, i);
        imageView.setBackground(Z);
        qsd.j(imageView, Z, K, null, krdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, tzg.t(-1, -2, 49, 12, 2, 12, 0));
        z71 g = ayb.g(24, krdVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        iq0 iq0Var = new iq0(strArr, horizontalScrollView, g, zArr2, new d(strArr, (byte) 29), imageView, krdVar, new int[]{6}, (byte) 2);
        final q04 q04Var = new q04(context, qo6.M0(2131753961, null), true, false, -1, krdVar);
        p04 p04Var = q04Var.d;
        p04Var.setImeOptions(6);
        p04Var.setMaxLines(5);
        int M2 = an.M(24.0f);
        int i2 = ord.X5;
        ShapeDrawable Z2 = ord.Z(M2, ord.u0(i2, krdVar));
        msd M3 = qsd.M(i2);
        q04Var.setBackground(Z2);
        qsd.j(q04Var, Z2, M3, null, krdVar);
        q04Var.setText(strArr[0]);
        p04Var.addTextChangedListener(new f10(strArr, iq0Var, false, (byte) 3));
        j.addView(q04Var, tzg.t(-1, -2, 55, 12, 8, 12, 0));
        g.setText(qo6.M0(2131751277, null));
        j.addView(g, tzg.t(-1, 48, 55, 12, 12, 12, 12));
        iq0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                p04 p04Var2 = q04.this.d;
                p04Var2.clearFocus();
                an.x1(p04Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        qheVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i3 = ord.U6;
        h.q0(i3);
        h.G(i3);
        g.setOnClickListener(new hj(g, zArr, qheVar, strArr, h, (byte) 6));
        an.i3(new xa2(q04Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        uz9 uz9Var = this.N;
        if (uz9Var.getTranslationY() != f2) {
            uz9Var.setTranslationY(f2);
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
        r1e r1eVar = this.P;
        if (r1eVar != null) {
            r1eVar.b();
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
    public final void G() {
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
    public final void H(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.k0 = z;
        t42 t42Var = this.d;
        int i = t42Var.e0;
        if (i < 0) {
            i = t42Var.W.g;
        }
        this.n0 = Math.max(0, i - t42Var.W.e) - t42Var.r3.a;
        int h0 = h0();
        int i2 = this.b0;
        uz9 uz9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = h0 + uz9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (uz9Var.getChildCount() > 0) {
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
            za2 za2Var = this.h0;
            uz9Var.removeCallbacks(za2Var);
            uz9Var.postOnAnimation(za2Var);
        }
        k0();
        if (z && this.R && !this.S) {
            i0(false);
        }
        y0();
    }

    @Override
    public final void L(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        y66 y66Var;
        boolean z = this.k0;
        t42 t42Var = this.d;
        boolean x0 = t42Var.x0();
        this.k0 = x0;
        if (!x0 && z && (y66Var = this.W) != null) {
            y66Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= an.M(20.0f)) {
            if (t42Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - an.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            t42Var.M = true;
        } else {
            M = an.M(52.0f);
            t42Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + t42Var.W.c + M;
        uz9 uz9Var = this.N;
        if (!uz9Var.p3() && !this.R && t42Var.e2) {
            i3 = an.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = t42Var.W.e;
        } else {
            i4 = 0;
        }
        int v = de9.v(110.0f, i4, i3) + this.T;
        if (uz9Var.getPaddingTop() != currentActionBarHeight || uz9Var.getPaddingBottom() != v) {
            this.m0 = true;
            uz9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        y0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(h42 h42Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        s0(false);
        post(new za2(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        vh7 vh7Var;
        gx1 gx1Var;
        hna hnaVar;
        long j2;
        vh7 vh7Var2;
        eu1 eu1Var;
        t12 t12Var;
        eu1 eu1Var2;
        int i3 = this.M;
        boolean K4 = kq7.w1(i3).K4();
        uz9 uz9Var = this.N;
        if (!K4 && !mfe.h(i3).p() && z0a.d(uz9Var.w3, uz9Var.x3)) {
            ey9.z0(this.c, getContext(), new bb2(uz9Var, (byte) 0), new za2(this, (byte) 2));
            return false;
        }
        if (uz9Var.p3() && !uz9Var.r3()) {
            if (!uz9Var.R3()) {
                zz9 zz9Var = this.O;
                if (zz9Var != null) {
                    zz9Var.setSendEnabled(uz9Var.R3());
                    return false;
                }
            } else {
                boolean K42 = kq7.w1(i3).K4();
                t42 t42Var = this.d;
                if (!K42) {
                    e eVar = t42Var.n1;
                    if ((eVar instanceof rx1) && (eu1Var2 = ((rx1) eVar).e0) != null) {
                        eu1Var2.J1(z0a.g(uz9Var.w3), z, i, i2);
                        t42Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList e3 = uz9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = uz9Var.G2();
                        ArrayList D2 = uz9Var.D2();
                        ArrayList a = y0a.a(i3, e3);
                        e eVar2 = t42Var.n1;
                        if (eVar2 instanceof rx1) {
                            rx1 rx1Var = (rx1) eVar2;
                            vh7 vh7Var3 = rx1Var.K5;
                            vh7 vh7Var4 = rx1Var.q4;
                            gx1 gx1Var2 = rx1Var.I5;
                            long t7 = rx1Var.t7();
                            hnaVar = rx1Var.h7();
                            vh7Var = vh7Var4;
                            gx1Var = gx1Var2;
                            j2 = t7;
                            vh7Var2 = vh7Var3;
                        } else {
                            vh7Var = null;
                            gx1Var = null;
                            hnaVar = null;
                            j2 = 0;
                            vh7Var2 = null;
                        }
                        wpa.Q(k5.a(t42Var.Q2), e3, G2, D2, a, t42Var.k0(), vh7Var2, vh7Var, gx1Var, z, i, i2, hnaVar, j, j2, 0L);
                        e eVar3 = t42Var.n1;
                        if ((eVar3 instanceof rx1) && (eu1Var = ((rx1) eVar3).e0) != null && (t12Var = eu1Var.R3) != null) {
                            t12Var.o(null, z, i, i2, 0L);
                        }
                        t42Var.V(true);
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

    public final void d0(y66 y66Var, jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, y66 y66Var2) {
        boolean z;
        if (jn0Var != null && jn0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        y66Var.i(z, i, null, str, new xq1(this, jn0Var, pageBlock, y66Var2, (byte) 7));
        y66Var.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        y66Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        uz9 uz9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof rx1) && uz9Var.v2() && m0()) {
                sw2.v(null, 2131745564, new x51(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!uz9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        j94 j94Var;
        uz9 uz9Var = this.N;
        iz9 iz9Var = uz9Var.y3;
        bqd bqdVar = uz9Var.z3;
        if (!iz9Var.w() || !bqdVar.onTouchEvent(motionEvent)) {
            if (this.S && (j94Var = this.Q) != null) {
                height = (int) j94Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - an.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                i0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > an.M(60.0f) && motionEvent.getY() < M)) && bqdVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && uz9Var.n3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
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
        uz9 uz9Var = this.N;
        if (uz9Var == null || !uz9Var.p3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qo6.M0(2131753946, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131753947, null);
        alertDialog$Builder.g(qo6.M0(2131751521, null), new ve(this) {
            public final ib2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i) {
                byte b = r2;
                ib2 ib2Var = this.b;
                switch (b) {
                    case 0:
                        ib2Var.m0();
                        ib2Var.d.dismiss();
                        return;
                    default:
                        ib2Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(qo6.M0(2131745508, null), new ve(this) {
            public final ib2 b;

            {
                this.b = this;
            }

            @Override
            public final void o(df dfVar2, int i) {
                byte b = r2;
                ib2 ib2Var = this.b;
                switch (b) {
                    case 0:
                        ib2Var.m0();
                        ib2Var.d.dismiss();
                        return;
                    default:
                        ib2Var.d.dismiss();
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
        uz9 uz9Var = this.N;
        if (uz9Var.getChildCount() <= 0) {
            int paddingTop = uz9Var.getPaddingTop();
            this.a0 = paddingTop;
            uz9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < uz9Var.getChildCount(); i2++) {
            View childAt = uz9Var.getChildAt(i2);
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
        t42 t42Var = this.d;
        if (!z2 && uz9Var.getTranslationY() == 0.0f && !t42Var.k() && !t42Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) uz9Var.getTranslationY());
        uz9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - t42Var.W.c;
        int M = an.M(7.0f);
        if (i3 < an.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        t42 t42Var = this.d;
        t42Var.getClass();
        return (paddingTop - t42Var.W.c) - a.getCurrentActionBarHeight();
    }

    public qpd getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final int h0() {
        uz9 uz9Var = this.N;
        if (uz9Var.getChildCount() <= 0) {
            return uz9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < uz9Var.getChildCount(); i2++) {
            View childAt = uz9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return uz9Var.getPaddingTop();
        }
        return i;
    }

    public final void i0(boolean z) {
        if (this.S) {
            this.S = false;
            j94 j94Var = this.Q;
            if (j94Var != null) {
                j94Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        j94 j94Var2 = this.Q;
        if (j94Var2 != null) {
            j94Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        zz9 zz9Var = this.O;
        if (zz9Var != null) {
            zz9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void j(ArrayList arrayList) {
        uz9 uz9Var = this.N;
        arrayList.add(uz9Var);
        arrayList.add(uz9Var.getOverlayView());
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
            i = an.M(245.0f);
        } else {
            i = this.T;
        }
        j94 j94Var = this.Q;
        float f4 = 0.0f;
        if (j94Var != null) {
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
            j94Var.setTranslationY(f2);
        }
        zz9 zz9Var = this.O;
        if (zz9Var != null) {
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
            zz9Var.getBottomContainer().animate().cancel();
            zz9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            zz9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = zz9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(d93.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        t42 t42Var = this.d;
        if (t42Var.n1 == null) {
            return;
        }
        t42 t42Var2 = new t42(getContext(), t42Var.n1, false, false, true, this.c);
        t42Var2.g3 = new fb2(this, t42Var2);
        t42Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        t42Var2.X0(1, true);
        t42Var2.Z(i);
        t42Var2.y4 = new ab2(this, t42Var2);
        t42Var2.c1 = new ab2(this, t42Var2);
        t42Var2.b1 = new gb2(this, t42Var2);
        t42Var2.v0();
        if (i2 != 0) {
            t42Var2.I0(i2);
        }
        t42Var2.u(true, false);
        t42Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.n1;
        if (eVar instanceof rx1) {
            rx1 rx1Var = (rx1) eVar;
            uz9 uz9Var = this.N;
            if (!uz9Var.v2()) {
                return false;
            }
            r7c n2 = uz9Var.n2();
            q57.e0(k5.a(this.M).a).V1(rx1Var.a(), rx1Var.U5(rx1Var.K5), "", null, null, null, null, 0L, false, false, n2);
            eu1 eu1Var = rx1Var.e0;
            if (eu1Var != null) {
                eu1Var.setRichDraftPreview(n2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final ix9 n0() {
        uz9 uz9Var = this.N;
        ix9 focusedEditTextOrNull = uz9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        ix9 ix9Var = this.U;
        if (ix9Var != null) {
            return ix9Var;
        }
        return uz9Var.U2();
    }

    public final int o0(ix9 ix9Var) {
        if (ix9Var == this.U && this.N.getFocusedEditTextOrNull() != ix9Var) {
            return Math.min(this.V, ix9Var.length());
        }
        return Math.max(0, ix9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.M).b(this, e38.o5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.M).n(this, e38.o5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new vu1(this, (byte) 8));
        ofFloat.addListener(new k01(this, (byte) 24));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(d93.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.R;
        t42 t42Var = this.d;
        uz9 uz9Var = this.N;
        if (z) {
            ix9 U2 = uz9Var.U2();
            if (U2 != null) {
                U2.P();
                t42Var.v(U2);
            }
            i0(true);
            return;
        }
        if (this.Q == null) {
            j94 j94Var = new j94(t42Var.n1, true, false, false, getContext(), true, null, t42Var.B2, true, this.c, false, false);
            this.Q = j94Var;
            j94Var.setVisibility(8);
            j94 j94Var2 = this.Q;
            j94Var2.z2 = false;
            j94Var2.setBottomInset(t42Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new hb2(this));
            addView(this.Q, tzg.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        ix9 U22 = uz9Var.U2();
        if (U22 != null) {
            t42Var.j(U22);
        }
        zz9 zz9Var = this.O;
        if (zz9Var != null) {
            zz9Var.setEmojiOpened(true);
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
                j94 j94Var = this.Q;
                if (j94Var != null) {
                    j94Var.r(false);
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
        t42 t42Var = this.d;
        n32 n32Var = t42Var.E2;
        if (t42Var.z4 != z2) {
            t42Var.z4 = z2;
            if (t42Var.e2) {
                n32Var.animate().cancel();
                if (!z2) {
                    n32Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = n32Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = an.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new d32(t42Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    n32Var.setAlpha(f);
                    if (z2) {
                        f2 = an.M(48.0f);
                    }
                    n32Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    n32Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !t42Var.V0 && t42Var.e2) {
            i2 = an.M(62.0f);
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
            t42 t42Var = this.d;
            if (!t42Var.V0 && t42Var.e2) {
                i = an.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            k0();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib2.u0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        zz9 zz9Var = this.O;
        if (zz9Var != null) {
            uz9 uz9Var = this.N;
            boolean v2 = uz9Var.v2();
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null && !iy9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = zz9Var.r;
            ImageView imageView2 = zz9Var.n;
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
        vj7 vj7Var = this.o0;
        if (vj7Var != null) {
            vj7Var.g();
            this.o0 = null;
        }
        r1e r1eVar = this.P;
        if (r1eVar != null) {
            r1eVar.b();
        }
        uz9 uz9Var = this.N;
        if (uz9Var != null) {
            uz9Var.A2();
        }
        j94 j94Var = this.Q;
        if (j94Var != null) {
            j94Var.z();
        }
    }

    public final void w0() {
        boolean z;
        zz9 zz9Var = this.O;
        if (zz9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!kq7.w1(i).K4() && !mfe.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            z12 sendButton = zz9Var.getSendButton();
            if (z) {
                uz9 uz9Var = this.N;
                if (z0a.d(uz9Var.w3, uz9Var.x3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            zz9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean x() {
        uz9 uz9Var = this.N;
        if (uz9Var != null) {
            uz9Var.A2();
            return false;
        }
        return false;
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib2.x0():void");
    }

    public final void y0() {
        zz9 zz9Var = this.O;
        if (zz9Var == null) {
            return;
        }
        t42 t42Var = this.d;
        int i = t42Var.W.c;
        t42Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - an.M(44.0f)) / 2) + i) - an.M(8.0f);
        zz9Var.setTopButtonsOffset(currentActionBarHeight);
        zz9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }
}
