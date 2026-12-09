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
public final class s92 extends t22 implements zu7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final jq9 K;
    public final oq9 L;
    public d6c M;
    public a54 N;
    public boolean O;
    public boolean P;
    public int Q;
    public yn9 R;
    public int S;
    public wz5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final i92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public pc7 l0;
    public final i92 m0;

    public s92(int i, f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        o92 o92Var = new o92(this);
        this.V = -1;
        this.e0 = new i92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new i92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        jq9 jq9Var = new jq9(context, i, iwbVar, new i37(this, iwbVar, (byte) 13));
        this.K = jq9Var;
        jq9Var.setAdaptiveLinkDialogs(false);
        jq9Var.setAllowTapAboveContent(false);
        addView(jq9Var, k1f.e(-1, -1, 119));
        addView(jq9Var.getOverlayView(), k1f.e(-1, -1, 119));
        a(jq9Var);
        jq9Var.I4();
        wo9 wo9Var = jq9Var.S3;
        if (wo9Var != null) {
            wo9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        oq9 oq9Var = new oq9(context, o92Var);
        this.L = oq9Var;
        oq9Var.setBackVisible(false);
        oq9Var.setTopGradientVisible(false);
        v0();
        addView(oq9Var, k1f.e(-1, -1, 119));
        oq9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new m92(this, (byte) 0));
    }

    public static void c0(s92 s92Var) {
        s92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        f32 f32Var = this.d;
        int J = f32Var.y2.J();
        if (J <= 0) {
            SharedPreferences d1 = xi7.d1();
            if (f32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = d1.getInt(str, bm.M(200.0f));
        }
        if (J <= 0) {
            J = bm.M(200.0f);
        }
        return J + f32Var.T.e;
    }

    public static void o0(Context context, final String str, final glc glcVar, iwb iwbVar) {
        String str2;
        vy0 h = op9.h(1, iwbVar, context, true);
        LinearLayout j = op9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(8.0f);
        int i = nwb.G6;
        ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.05f, nwb.w0(i, iwbVar)));
        hxb K = lxb.K(0.05f, i);
        imageView.setBackground(b0);
        lxb.j(imageView, b0, K, null, iwbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, k1f.t(-1, -2, 49, 12, 2, 12, 0));
        l61 i2 = kwb.i(24, iwbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        vo0 vo0Var = new vo0(strArr, horizontalScrollView, i2, zArr2, new c(strArr, (byte) 29), imageView, iwbVar, new int[]{6}, (byte) 2);
        final lw3 lw3Var = new lw3(context, kh6.M0(2131753993, null), true, false, -1, iwbVar);
        kw3 kw3Var = lw3Var.d;
        kw3Var.setImeOptions(6);
        kw3Var.setMaxLines(5);
        int M2 = bm.M(24.0f);
        int i3 = nwb.d6;
        ShapeDrawable b02 = nwb.b0(M2, nwb.w0(i3, iwbVar));
        hxb M3 = lxb.M(i3);
        lw3Var.setBackground(b02);
        lxb.j(lw3Var, b02, M3, null, iwbVar);
        lw3Var.setText(strArr[0]);
        kw3Var.addTextChangedListener(new b00(strArr, vo0Var, false, (byte) 3));
        j.addView(lw3Var, k1f.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(kh6.M0(2131751312, null));
        j.addView(i2, k1f.t(-1, 48, 55, 12, 12, 12, 12));
        vo0Var.run();
        h.N = j;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                kw3 kw3Var2 = lw3.this.d;
                kw3Var2.clearFocus();
                bm.w1(kw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        glcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i4 = nwb.a7;
        h.p0(i4);
        h.I(i4);
        i2.setOnClickListener(new hi(i2, zArr, glcVar, strArr, h, (byte) 6));
        bm.g3(new g92(lw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        jq9 jq9Var = this.K;
        if (jq9Var.getTranslationY() != f2) {
            jq9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override
    public final void B() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override
    public final void C() {
        this.V = -1;
        d6c d6cVar = this.M;
        if (d6cVar != null) {
            d6cVar.a();
        }
        if (this.O) {
            h0(false);
        }
    }

    @Override
    public final void F() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override
    public final void G(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override
    public final void H() {
        this.k0 = 0.0f;
        this.K.removeCallbacks(this.e0);
        if (this.c0 == null) {
            if (this.a0 && this.d0 == 0) {
                p0();
            } else {
                this.a0 = false;
                e0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        j0();
        x0();
    }

    @Override
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.h0 = z;
        f32 f32Var = this.d;
        int i = f32Var.b0;
        if (i < 0) {
            i = f32Var.T.g;
        }
        this.k0 = Math.max(0, i - f32Var.T.e) - f32Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        jq9 jq9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + jq9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (jq9Var.getChildCount() > 0) {
            f = translationY - g0;
        } else {
            f = 0.0f;
        }
        this.W = f;
        this.b0 = z;
        if (f != 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0 = z2;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        if (!z) {
            f2 = 1.0f;
        }
        e0(f2);
        this.d0 = 0;
        if (this.a0) {
            i92 i92Var = this.e0;
            jq9Var.removeCallbacks(i92Var);
            jq9Var.postOnAnimation(i92Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        x0();
    }

    @Override
    public final void N(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        wz5 wz5Var;
        boolean z = this.h0;
        f32 f32Var = this.d;
        boolean x0 = f32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (wz5Var = this.T) != null) {
            wz5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= bm.M(20.0f)) {
            if (f32Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - bm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            f32Var.J = true;
        } else {
            M = bm.M(52.0f);
            f32Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + f32Var.T.c + M;
        jq9 jq9Var = this.K;
        if (!jq9Var.n3() && !this.O && f32Var.b2) {
            i3 = bm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = f32Var.T.e;
        } else {
            i4 = 0;
        }
        int w = op9.w(110.0f, i4, i3) + this.Q;
        if (jq9Var.getPaddingTop() != currentActionBarHeight || jq9Var.getPaddingBottom() != w) {
            this.j0 = true;
            jq9Var.x1(0, currentActionBarHeight, 0, w);
            this.j0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(t22 t22Var) {
        this.d.g2.setTitle("");
        this.K.h3.O(false);
        r0(false);
        post(new i92(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        pa7 pa7Var;
        zv1 zv1Var;
        ada adaVar;
        long j2;
        pa7 pa7Var2;
        ys1 ys1Var;
        i02 i02Var;
        ys1 ys1Var2;
        int i3 = this.J;
        boolean E4 = xi7.s1(i3).E4();
        jq9 jq9Var = this.K;
        if (!E4 && !njc.h(i3).p() && or9.d(jq9Var.u3, jq9Var.v3)) {
            so9.r0(this.c, getContext(), new k92(jq9Var, (byte) 0), new i92(this, (byte) 2));
            return false;
        }
        if (jq9Var.n3() && !jq9Var.p3()) {
            if (!jq9Var.P3()) {
                oq9 oq9Var = this.L;
                if (oq9Var != null) {
                    oq9Var.setSendEnabled(jq9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = xi7.s1(i3).E4();
                f32 f32Var = this.d;
                if (!E42) {
                    e eVar = f32Var.k1;
                    if ((eVar instanceof kw1) && (ys1Var2 = ((kw1) eVar).a0) != null) {
                        ys1Var2.C1(or9.g(jq9Var.u3), z, i, i2);
                        f32Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = jq9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = jq9Var.E2();
                        ArrayList B2 = jq9Var.B2();
                        ArrayList a = nr9.a(i3, c3);
                        e eVar2 = f32Var.k1;
                        if (eVar2 instanceof kw1) {
                            kw1 kw1Var = (kw1) eVar2;
                            pa7 pa7Var3 = kw1Var.F5;
                            pa7 pa7Var4 = kw1Var.m4;
                            zv1 zv1Var2 = kw1Var.D5;
                            long j7 = kw1Var.j7();
                            adaVar = kw1Var.X6();
                            pa7Var = pa7Var4;
                            zv1Var = zv1Var2;
                            j2 = j7;
                            pa7Var2 = pa7Var3;
                        } else {
                            pa7Var = null;
                            zv1Var = null;
                            adaVar = null;
                            j2 = 0;
                            pa7Var2 = null;
                        }
                        qfa.Q(k5.a(f32Var.N2), c3, E2, B2, a, f32Var.k0(), pa7Var2, pa7Var, zv1Var, z, i, i2, adaVar, j, j2, 0L);
                        e eVar3 = f32Var.k1;
                        if ((eVar3 instanceof kw1) && (ys1Var = ((kw1) eVar3).a0) != null && (i02Var = ys1Var.O3) != null) {
                            i02Var.v(null, z, i, i2, 0L);
                        }
                        f32Var.W(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X() {
        return !this.K.n3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(wz5 wz5Var, vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, wz5 wz5Var2) {
        boolean z;
        if (vl0Var != null && vl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        wz5Var.i(z, i, null, str, new np1(this, vl0Var, pageBlock, wz5Var2, (byte) 7));
        wz5Var.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        wz5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.k5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        jq9 jq9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof kw1) && jq9Var.t2() && l0()) {
                lu2.u(null, 2131745666, new m41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!jq9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        a54 a54Var;
        jq9 jq9Var = this.K;
        xp9 xp9Var = jq9Var.w3;
        avb avbVar = jq9Var.x3;
        if (!xp9Var.w() || !avbVar.onTouchEvent(motionEvent)) {
            if (this.P && (a54Var = this.N) != null) {
                height = (int) a54Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - bm.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > bm.M(60.0f) && motionEvent.getY() < M)) && avbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && jq9Var.l3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.c0 != null) {
            return;
        }
        if (!this.b0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        jq9 jq9Var = this.K;
        if (jq9Var == null || !jq9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = kh6.M0(2131753978, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131753979, null);
        alertDialog$Builder.g(kh6.M0(2131751556, null), new vd(this) {
            public final s92 b;

            {
                this.b = this;
            }

            @Override
            public final void m(de deVar2, int i) {
                byte b = r2;
                s92 s92Var = this.b;
                switch (b) {
                    case 0:
                        s92Var.l0();
                        s92Var.d.dismiss();
                        return;
                    default:
                        s92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(kh6.M0(2131745610, null), new vd(this) {
            public final s92 b;

            {
                this.b = this;
            }

            @Override
            public final void m(de deVar2, int i) {
                byte b = r2;
                s92 s92Var = this.b;
                switch (b) {
                    case 0:
                        s92Var.l0();
                        s92Var.d.dismiss();
                        return;
                    default:
                        s92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        jq9 jq9Var = this.K;
        if (jq9Var.getChildCount() <= 0) {
            return jq9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < jq9Var.getChildCount(); i2++) {
            View childAt = jq9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return jq9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        jq9 jq9Var = this.K;
        if (jq9Var.getChildCount() <= 0) {
            int paddingTop = jq9Var.getPaddingTop();
            this.U = paddingTop;
            jq9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < jq9Var.getChildCount(); i2++) {
            View childAt = jq9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S == 0) {
                z = true;
            }
            if (S >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        boolean z2 = this.a0;
        f32 f32Var = this.d;
        if (!z2 && jq9Var.getTranslationY() == 0.0f && !f32Var.k() && !f32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) jq9Var.getTranslationY());
        jq9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - f32Var.T.c;
        int M = bm.M(7.0f);
        if (i3 < bm.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        f32 f32Var = this.d;
        f32Var.getClass();
        return (paddingTop - f32Var.T.c) - a.getCurrentActionBarHeight();
    }

    public pub getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            a54 a54Var = this.N;
            if (a54Var != null) {
                a54Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        a54 a54Var2 = this.N;
        if (a54Var2 != null) {
            a54Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        oq9 oq9Var = this.L;
        if (oq9Var != null) {
            oq9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        jq9 jq9Var = this.K;
        arrayList.add(jq9Var);
        arrayList.add(jq9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.P) {
            i = bm.M(245.0f);
        } else {
            i = this.Q;
        }
        a54 a54Var = this.N;
        float f4 = 0.0f;
        if (a54Var != null) {
            if (this.O) {
                float f5 = this.Q - i;
                if (this.P) {
                    f3 = this.k0;
                } else {
                    f3 = 0.0f;
                }
                f2 = f5 + f3;
            } else {
                f2 = 0.0f;
            }
            a54Var.setTranslationY(f2);
        }
        oq9 oq9Var = this.L;
        if (oq9Var != null) {
            boolean z = this.O;
            if (z) {
                f = i;
            } else {
                if (!this.h0 && this.Q <= 0) {
                    i2 = this.d.T.e;
                } else {
                    i2 = 0;
                }
                f = i2;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            oq9Var.getBottomContainer().animate().cancel();
            oq9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            oq9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = oq9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(t63.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        f32 f32Var = this.d;
        if (f32Var.k1 == null) {
            return;
        }
        f32 f32Var2 = new f32(getContext(), f32Var.k1, false, false, true, this.c);
        f32Var2.d3 = new p92(this, f32Var2);
        f32Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        f32Var2.X0(1, true);
        f32Var2.a0(i);
        f32Var2.v4 = new j92(this, f32Var2);
        f32Var2.Z0 = new j92(this, f32Var2);
        f32Var2.Y0 = new q92(this, f32Var2);
        f32Var2.v0();
        if (i2 != 0) {
            f32Var2.I0(i2);
        }
        f32Var2.v(true, false);
        f32Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof kw1) {
            kw1 kw1Var = (kw1) eVar;
            jq9 jq9Var = this.K;
            if (!jq9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = jq9Var.l2();
            dy6.d0(k5.a(this.J).a).U1(kw1Var.a(), kw1Var.N5(kw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            ys1 ys1Var = kw1Var.a0;
            if (ys1Var != null) {
                ys1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final yn9 m0() {
        jq9 jq9Var = this.K;
        yn9 focusedEditTextOrNull = jq9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        yn9 yn9Var = this.R;
        if (yn9Var != null) {
            return yn9Var;
        }
        return jq9Var.S2();
    }

    public final int n0(yn9 yn9Var) {
        if (yn9Var == this.R && this.K.getFocusedEditTextOrNull() != yn9Var) {
            return Math.min(this.S, yn9Var.length());
        }
        return Math.max(0, yn9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.J).b(this, dv7.k5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.J).n(this, dv7.k5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new eq1(this, (byte) 8));
        ofFloat.addListener(new l91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(t63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        f32 f32Var = this.d;
        jq9 jq9Var = this.K;
        if (z) {
            yn9 S2 = jq9Var.S2();
            if (S2 != null) {
                S2.P();
                f32Var.w(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            a54 a54Var = new a54(f32Var.k1, true, false, false, getContext(), true, null, f32Var.y2, true, this.c, false, false);
            this.N = a54Var;
            a54Var.setVisibility(8);
            a54 a54Var2 = this.N;
            a54Var2.x2 = false;
            a54Var2.setBottomInset(f32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new r92(this));
            addView(this.N, k1f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        yn9 S22 = jq9Var.S2();
        if (S22 != null) {
            f32Var.j(S22);
        }
        oq9 oq9Var = this.L;
        if (oq9Var != null) {
            oq9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override
    public final boolean r() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                a54 a54Var = this.N;
                if (a54Var != null) {
                    a54Var.r(false);
                    this.N.z();
                }
                j0();
                return false;
            }
        } else if (this.O) {
            h0(false);
            return false;
        } else if (!this.K.I2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void r0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.K.n3() && !this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        f32 f32Var = this.d;
        z12 z12Var = f32Var.B2;
        if (f32Var.w4 != z2) {
            f32Var.w4 = z2;
            if (f32Var.b2) {
                z12Var.animate().cancel();
                if (!z2) {
                    z12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = z12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = bm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new p12(f32Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    z12Var.setAlpha(f);
                    if (z2) {
                        f2 = bm.M(48.0f);
                    }
                    z12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    z12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !f32Var.S0 && f32Var.b2) {
            i2 = bm.M(62.0f);
        }
        this.g0 = i2;
        j0();
        if (this.f0 == z2) {
            this.f0 = !z2;
            requestLayout();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.K.n3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            f32 f32Var = this.d;
            if (!f32Var.S0 && f32Var.b2) {
                i = bm.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s92.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        oq9 oq9Var = this.L;
        if (oq9Var != null) {
            jq9 jq9Var = this.K;
            boolean t2 = jq9Var.t2();
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null && !wo9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = oq9Var.r;
            ImageView imageView2 = oq9Var.n;
            imageView2.setEnabled(t2);
            float f2 = 0.35f;
            if (t2) {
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

    public final void v0() {
        boolean z;
        oq9 oq9Var = this.L;
        if (oq9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!xi7.s1(i).E4() && !njc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            l02 sendButton = oq9Var.getSendButton();
            if (z) {
                jq9 jq9Var = this.K;
                if (or9.d(jq9Var.u3, jq9Var.v3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            oq9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        pc7 pc7Var = this.l0;
        if (pc7Var != null) {
            pc7Var.g();
            this.l0 = null;
        }
        d6c d6cVar = this.M;
        if (d6cVar != null) {
            d6cVar.a();
        }
        jq9 jq9Var = this.K;
        if (jq9Var != null) {
            jq9Var.y2();
        }
        a54 a54Var = this.N;
        if (a54Var != null) {
            a54Var.A();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s92.w0():void");
    }

    @Override
    public final boolean x() {
        jq9 jq9Var = this.K;
        if (jq9Var != null) {
            jq9Var.y2();
            return false;
        }
        return false;
    }

    public final void x0() {
        oq9 oq9Var = this.L;
        if (oq9Var == null) {
            return;
        }
        f32 f32Var = this.d;
        int i = f32Var.T.c;
        f32Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - bm.M(44.0f)) / 2) + i) - bm.M(8.0f);
        oq9Var.setTopButtonsOffset(currentActionBarHeight);
        oq9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
