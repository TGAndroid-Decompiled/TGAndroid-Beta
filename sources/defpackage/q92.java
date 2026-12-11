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
public final class q92 extends p22 implements nu7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final cq9 K;
    public final hq9 L;
    public x5c M;
    public y44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public pn9 R;
    public int S;
    public uz5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final g92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public dc7 l0;
    public final g92 m0;

    public q92(int i, b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        m92 m92Var = new m92(this);
        this.V = -1;
        this.e0 = new g92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new g92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        cq9 cq9Var = new cq9(context, i, ewbVar, new w27(this, ewbVar, (byte) 13));
        this.K = cq9Var;
        cq9Var.setAdaptiveLinkDialogs(false);
        cq9Var.setAllowTapAboveContent(false);
        addView(cq9Var, b1f.e(-1, -1, 119));
        addView(cq9Var.getOverlayView(), b1f.e(-1, -1, 119));
        a(cq9Var);
        cq9Var.I4();
        oo9 oo9Var = cq9Var.S3;
        if (oo9Var != null) {
            oo9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        hq9 hq9Var = new hq9(context, m92Var);
        this.L = hq9Var;
        hq9Var.setBackVisible(false);
        hq9Var.setTopGradientVisible(false);
        v0();
        addView(hq9Var, b1f.e(-1, -1, 119));
        hq9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 0));
    }

    public static void c0(q92 q92Var) {
        q92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        b32 b32Var = this.d;
        int J = b32Var.y2.J();
        if (J <= 0) {
            SharedPreferences d1 = li7.d1();
            if (b32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = d1.getInt(str, am.M(200.0f));
        }
        if (J <= 0) {
            J = am.M(200.0f);
        }
        return J + b32Var.T.e;
    }

    public static void o0(Context context, final String str, final xkc xkcVar, ewb ewbVar) {
        String str2;
        vy0 h = gp9.h(1, ewbVar, context, true);
        LinearLayout j = gp9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        int M = am.M(8.0f);
        int i = jwb.G6;
        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.05f, jwb.w0(i, ewbVar)));
        dxb K = hxb.K(0.05f, i);
        imageView.setBackground(b0);
        hxb.j(imageView, b0, K, null, ewbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, b1f.t(-1, -2, 49, 12, 2, 12, 0));
        l61 i2 = gwb.i(24, ewbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        wo0 wo0Var = new wo0(strArr, horizontalScrollView, i2, zArr2, new c(strArr, (byte) 29), imageView, ewbVar, new int[]{6}, (byte) 2);
        final jw3 jw3Var = new jw3(context, jh6.M0(2131753993, null), true, false, -1, ewbVar);
        iw3 iw3Var = jw3Var.d;
        iw3Var.setImeOptions(6);
        iw3Var.setMaxLines(5);
        int M2 = am.M(24.0f);
        int i3 = jwb.d6;
        ShapeDrawable b02 = jwb.b0(M2, jwb.w0(i3, ewbVar));
        dxb M3 = hxb.M(i3);
        jw3Var.setBackground(b02);
        hxb.j(jw3Var, b02, M3, null, ewbVar);
        jw3Var.setText(strArr[0]);
        iw3Var.addTextChangedListener(new a00(strArr, wo0Var, false, (byte) 3));
        j.addView(jw3Var, b1f.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(jh6.M0(2131751313, null));
        j.addView(i2, b1f.t(-1, 48, 55, 12, 12, 12, 12));
        wo0Var.run();
        h.N = j;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                iw3 iw3Var2 = jw3.this.d;
                iw3Var2.clearFocus();
                am.w1(iw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        xkcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i4 = jwb.a7;
        h.p0(i4);
        h.H(i4);
        i2.setOnClickListener(new gi(i2, zArr, xkcVar, strArr, h, (byte) 6));
        am.g3(new e92(jw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        cq9 cq9Var = this.K;
        if (cq9Var.getTranslationY() != f2) {
            cq9Var.setTranslationY(f2);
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
        x5c x5cVar = this.M;
        if (x5cVar != null) {
            x5cVar.a();
        }
        if (this.O) {
            h0(false);
        }
    }

    @Override
    public final void E() {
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
    public final void F(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override
    public final void G() {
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
    public final void H(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.h0 = z;
        b32 b32Var = this.d;
        int i = b32Var.b0;
        if (i < 0) {
            i = b32Var.T.g;
        }
        this.k0 = Math.max(0, i - b32Var.T.e) - b32Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        cq9 cq9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + cq9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (cq9Var.getChildCount() > 0) {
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
            g92 g92Var = this.e0;
            cq9Var.removeCallbacks(g92Var);
            cq9Var.postOnAnimation(g92Var);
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
        uz5 uz5Var;
        boolean z = this.h0;
        b32 b32Var = this.d;
        boolean x0 = b32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (uz5Var = this.T) != null) {
            uz5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= am.M(20.0f)) {
            if (b32Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - am.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            b32Var.J = true;
        } else {
            M = am.M(52.0f);
            b32Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + b32Var.T.c + M;
        cq9 cq9Var = this.K;
        if (!cq9Var.n3() && !this.O && b32Var.b2) {
            i3 = am.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = b32Var.T.e;
        } else {
            i4 = 0;
        }
        int w = gp9.w(110.0f, i4, i3) + this.Q;
        if (cq9Var.getPaddingTop() != currentActionBarHeight || cq9Var.getPaddingBottom() != w) {
            this.j0 = true;
            cq9Var.x1(0, currentActionBarHeight, 0, w);
            this.j0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(p22 p22Var) {
        this.d.g2.setTitle("");
        this.K.h3.O(false);
        r0(false);
        post(new g92(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        ca7 ca7Var;
        wv1 wv1Var;
        tca tcaVar;
        long j2;
        ca7 ca7Var2;
        ws1 ws1Var;
        e02 e02Var;
        ws1 ws1Var2;
        int i3 = this.J;
        boolean E4 = li7.s1(i3).E4();
        cq9 cq9Var = this.K;
        if (!E4 && !djc.h(i3).p() && hr9.d(cq9Var.u3, cq9Var.v3)) {
            ko9.s0(this.c, getContext(), new i92(cq9Var, (byte) 0), new g92(this, (byte) 2));
            return false;
        }
        if (cq9Var.n3() && !cq9Var.p3()) {
            if (!cq9Var.P3()) {
                hq9 hq9Var = this.L;
                if (hq9Var != null) {
                    hq9Var.setSendEnabled(cq9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = li7.s1(i3).E4();
                b32 b32Var = this.d;
                if (!E42) {
                    e eVar = b32Var.k1;
                    if ((eVar instanceof hw1) && (ws1Var2 = ((hw1) eVar).a0) != null) {
                        ws1Var2.C1(hr9.g(cq9Var.u3), z, i, i2);
                        b32Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = cq9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = cq9Var.E2();
                        ArrayList B2 = cq9Var.B2();
                        ArrayList a = gr9.a(i3, c3);
                        e eVar2 = b32Var.k1;
                        if (eVar2 instanceof hw1) {
                            hw1 hw1Var = (hw1) eVar2;
                            ca7 ca7Var3 = hw1Var.F5;
                            ca7 ca7Var4 = hw1Var.m4;
                            wv1 wv1Var2 = hw1Var.D5;
                            long k7 = hw1Var.k7();
                            tcaVar = hw1Var.Y6();
                            ca7Var = ca7Var4;
                            wv1Var = wv1Var2;
                            j2 = k7;
                            ca7Var2 = ca7Var3;
                        } else {
                            ca7Var = null;
                            wv1Var = null;
                            tcaVar = null;
                            j2 = 0;
                            ca7Var2 = null;
                        }
                        ifa.Q(k5.a(b32Var.N2), c3, E2, B2, a, b32Var.k0(), ca7Var2, ca7Var, wv1Var, z, i, i2, tcaVar, j, j2, 0L);
                        e eVar3 = b32Var.k1;
                        if ((eVar3 instanceof hw1) && (ws1Var = ((hw1) eVar3).a0) != null && (e02Var = ws1Var.O3) != null) {
                            e02Var.v(null, z, i, i2, 0L);
                        }
                        b32Var.W(true);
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

    public final void d0(uz5 uz5Var, wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, uz5 uz5Var2) {
        boolean z;
        if (wl0Var != null && wl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        uz5Var.i(z, i, null, str, new lp1(this, wl0Var, pageBlock, uz5Var2, (byte) 7));
        uz5Var.B().a.setTypeface(am.q1("fonts/mw_bold.ttf"));
        uz5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.k5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        cq9 cq9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof hw1) && cq9Var.t2() && l0()) {
                ku2.u(null, 2131745658, new m41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!cq9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        y44 y44Var;
        cq9 cq9Var = this.K;
        qp9 qp9Var = cq9Var.w3;
        wub wubVar = cq9Var.x3;
        if (!qp9Var.w() || !wubVar.onTouchEvent(motionEvent)) {
            if (this.P && (y44Var = this.N) != null) {
                height = (int) y44Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - am.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > am.M(60.0f) && motionEvent.getY() < M)) && wubVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && cq9Var.l3(motionEvent)) {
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
        cq9 cq9Var = this.K;
        if (cq9Var == null || !cq9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = jh6.M0(2131753978, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131753979, null);
        alertDialog$Builder.g(jh6.M0(2131751557, null), new ud(this) {
            public final q92 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i) {
                byte b = r2;
                q92 q92Var = this.b;
                switch (b) {
                    case 0:
                        q92Var.l0();
                        q92Var.d.dismiss();
                        return;
                    default:
                        q92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(jh6.M0(2131745602, null), new ud(this) {
            public final q92 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ce ceVar2, int i) {
                byte b = r2;
                q92 q92Var = this.b;
                switch (b) {
                    case 0:
                        q92Var.l0();
                        q92Var.d.dismiss();
                        return;
                    default:
                        q92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        cq9 cq9Var = this.K;
        if (cq9Var.getChildCount() <= 0) {
            return cq9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < cq9Var.getChildCount(); i2++) {
            View childAt = cq9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return cq9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        cq9 cq9Var = this.K;
        if (cq9Var.getChildCount() <= 0) {
            int paddingTop = cq9Var.getPaddingTop();
            this.U = paddingTop;
            cq9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < cq9Var.getChildCount(); i2++) {
            View childAt = cq9Var.getChildAt(i2);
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
        b32 b32Var = this.d;
        if (!z2 && cq9Var.getTranslationY() == 0.0f && !b32Var.k() && !b32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) cq9Var.getTranslationY());
        cq9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - b32Var.T.c;
        int M = am.M(7.0f);
        if (i3 < am.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        b32 b32Var = this.d;
        b32Var.getClass();
        return (paddingTop - b32Var.T.c) - a.getCurrentActionBarHeight();
    }

    public lub getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            y44 y44Var = this.N;
            if (y44Var != null) {
                y44Var.s(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        y44 y44Var2 = this.N;
        if (y44Var2 != null) {
            y44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        hq9 hq9Var = this.L;
        if (hq9Var != null) {
            hq9Var.setEmojiOpened(false);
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
        cq9 cq9Var = this.K;
        arrayList.add(cq9Var);
        arrayList.add(cq9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.P) {
            i = am.M(245.0f);
        } else {
            i = this.Q;
        }
        y44 y44Var = this.N;
        float f4 = 0.0f;
        if (y44Var != null) {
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
            y44Var.setTranslationY(f2);
        }
        hq9 hq9Var = this.L;
        if (hq9Var != null) {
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
            hq9Var.getBottomContainer().animate().cancel();
            hq9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            hq9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = hq9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(r63.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        b32 b32Var = this.d;
        if (b32Var.k1 == null) {
            return;
        }
        b32 b32Var2 = new b32(getContext(), b32Var.k1, false, false, true, this.c);
        b32Var2.d3 = new n92(this, b32Var2);
        b32Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var2.X0(1, true);
        b32Var2.a0(i);
        b32Var2.v4 = new h92(this, b32Var2);
        b32Var2.Z0 = new h92(this, b32Var2);
        b32Var2.Y0 = new o92(this, b32Var2);
        b32Var2.v0();
        if (i2 != 0) {
            b32Var2.I0(i2);
        }
        b32Var2.v(true, false);
        b32Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof hw1) {
            hw1 hw1Var = (hw1) eVar;
            cq9 cq9Var = this.K;
            if (!cq9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = cq9Var.l2();
            rx6.d0(k5.a(this.J).a).U1(hw1Var.a(), hw1Var.O5(hw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            ws1 ws1Var = hw1Var.a0;
            if (ws1Var != null) {
                ws1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final pn9 m0() {
        cq9 cq9Var = this.K;
        pn9 focusedEditTextOrNull = cq9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        pn9 pn9Var = this.R;
        if (pn9Var != null) {
            return pn9Var;
        }
        return cq9Var.S2();
    }

    public final int n0(pn9 pn9Var) {
        if (pn9Var == this.R && this.K.getFocusedEditTextOrNull() != pn9Var) {
            return Math.min(this.S, pn9Var.length());
        }
        return Math.max(0, pn9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.J).b(this, ru7.k5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.J).n(this, ru7.k5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new h02(this, (byte) 6));
        ofFloat.addListener(new l91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(r63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.O;
        b32 b32Var = this.d;
        cq9 cq9Var = this.K;
        if (z) {
            pn9 S2 = cq9Var.S2();
            if (S2 != null) {
                S2.P();
                b32Var.w(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            y44 y44Var = new y44(b32Var.k1, true, false, false, getContext(), true, null, b32Var.y2, true, this.c, false, false);
            this.N = y44Var;
            y44Var.setVisibility(8);
            y44 y44Var2 = this.N;
            y44Var2.x2 = false;
            y44Var2.setBottomInset(b32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new p92(this));
            addView(this.N, b1f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        pn9 S22 = cq9Var.S2();
        if (S22 != null) {
            b32Var.j(S22);
        }
        hq9 hq9Var = this.L;
        if (hq9Var != null) {
            hq9Var.setEmojiOpened(true);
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
        if (!this.K.n3() && !this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        b32 b32Var = this.d;
        v12 v12Var = b32Var.B2;
        if (b32Var.w4 != z2) {
            b32Var.w4 = z2;
            if (b32Var.b2) {
                v12Var.animate().cancel();
                if (!z2) {
                    v12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = v12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = am.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new l12(b32Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    v12Var.setAlpha(f);
                    if (z2) {
                        f2 = am.M(48.0f);
                    }
                    v12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    v12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !b32Var.S0 && b32Var.b2) {
            i2 = am.M(62.0f);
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

    @Override
    public final boolean s() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                y44 y44Var = this.N;
                if (y44Var != null) {
                    y44Var.s(false);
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

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.K.n3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            b32 b32Var = this.d;
            if (!b32Var.S0 && b32Var.b2) {
                i = am.M(62.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        hq9 hq9Var = this.L;
        if (hq9Var != null) {
            cq9 cq9Var = this.K;
            boolean t2 = cq9Var.t2();
            oo9 oo9Var = cq9Var.S3;
            if (oo9Var != null && !oo9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = hq9Var.r;
            ImageView imageView2 = hq9Var.n;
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
        hq9 hq9Var = this.L;
        if (hq9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!li7.s1(i).E4() && !djc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            i02 sendButton = hq9Var.getSendButton();
            if (z) {
                cq9 cq9Var = this.K;
                if (hr9.d(cq9Var.u3, cq9Var.v3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            hq9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        dc7 dc7Var = this.l0;
        if (dc7Var != null) {
            dc7Var.g();
            this.l0 = null;
        }
        x5c x5cVar = this.M;
        if (x5cVar != null) {
            x5cVar.a();
        }
        cq9 cq9Var = this.K;
        if (cq9Var != null) {
            cq9Var.y2();
        }
        y44 y44Var = this.N;
        if (y44Var != null) {
            y44Var.A();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.w0():void");
    }

    @Override
    public final boolean x() {
        cq9 cq9Var = this.K;
        if (cq9Var != null) {
            cq9Var.y2();
            return false;
        }
        return false;
    }

    public final void x0() {
        hq9 hq9Var = this.L;
        if (hq9Var == null) {
            return;
        }
        b32 b32Var = this.d;
        int i = b32Var.T.c;
        b32Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - am.M(44.0f)) / 2) + i) - am.M(8.0f);
        hq9Var.setTopButtonsOffset(currentActionBarHeight);
        hq9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
