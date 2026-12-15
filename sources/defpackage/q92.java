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
public final class q92 extends p22 implements nv7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final jr9 K;
    public final or9 L;
    public x7c M;
    public o54 N;
    public boolean O;
    public boolean P;
    public int Q;
    public yo9 R;
    public int S;
    public s06 T;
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
    public bd7 l0;
    public final g92 m0;

    public q92(int i, b32 b32Var, yxb yxbVar, Context context) {
        super(b32Var, yxbVar, context);
        m92 m92Var = new m92(this);
        this.V = -1;
        this.e0 = new g92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new g92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        jr9 jr9Var = new jr9(context, i, yxbVar, new u37(this, yxbVar, (byte) 13));
        this.K = jr9Var;
        jr9Var.setAdaptiveLinkDialogs(false);
        jr9Var.setAllowTapAboveContent(false);
        addView(jr9Var, h3f.e(-1, -1, 119));
        addView(jr9Var.getOverlayView(), h3f.e(-1, -1, 119));
        a(jr9Var);
        jr9Var.I4();
        xp9 xp9Var = jr9Var.S3;
        if (xp9Var != null) {
            xp9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        or9 or9Var = new or9(context, m92Var);
        this.L = or9Var;
        or9Var.setBackVisible(false);
        or9Var.setTopGradientVisible(false);
        w0();
        addView(or9Var, h3f.e(-1, -1, 119));
        or9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 0));
    }

    public static void d0(q92 q92Var) {
        q92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        b32 b32Var = this.d;
        int J = b32Var.y2.J();
        if (J <= 0) {
            SharedPreferences d1 = lj7.d1();
            if (b32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = d1.getInt(str, bm.M(200.0f));
        }
        if (J <= 0) {
            J = bm.M(200.0f);
        }
        return J + b32Var.T.e;
    }

    public static void p0(Context context, final String str, final xmc xmcVar, yxb yxbVar) {
        String str2;
        vy0 g = ps9.g(1, yxbVar, context, true);
        LinearLayout i = ps9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(8.0f);
        int i2 = cyb.A6;
        ShapeDrawable Y = cyb.Y(M, cyb.p1(0.05f, cyb.u0(i2, yxbVar)));
        azb K = ezb.K(0.05f, i2);
        imageView.setBackground(Y);
        ezb.j(imageView, Y, K, null, yxbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, h3f.t(-1, -2, 49, 12, 2, 12, 0));
        o61 i3 = j4c.i(24, yxbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        wo0 wo0Var = new wo0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, yxbVar, new int[]{6}, (byte) 2);
        final zw3 zw3Var = new zw3(context, hi6.M0(2131753993, null), true, false, -1, yxbVar);
        yw3 yw3Var = zw3Var.d;
        yw3Var.setImeOptions(6);
        yw3Var.setMaxLines(5);
        int M2 = bm.M(24.0f);
        int i4 = cyb.X5;
        ShapeDrawable Y2 = cyb.Y(M2, cyb.u0(i4, yxbVar));
        azb M3 = ezb.M(i4);
        zw3Var.setBackground(Y2);
        ezb.j(zw3Var, Y2, M3, null, yxbVar);
        zw3Var.setText(strArr[0]);
        yw3Var.addTextChangedListener(new b00(strArr, wo0Var, false, (byte) 3));
        i.addView(zw3Var, h3f.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(hi6.M0(2131751313, null));
        i.addView(i3, h3f.t(-1, 48, 55, 12, 12, 12, 12));
        wo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                yw3 yw3Var2 = zw3.this.d;
                yw3Var2.clearFocus();
                bm.w1(yw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        xmcVar.a(strArr2[0]);
                    }
                }
            }
        };
        g.show();
        int i5 = cyb.U6;
        g.p0(i5);
        g.I(i5);
        i3.setOnClickListener(new hi(i3, zArr, xmcVar, strArr, g, (byte) 6));
        bm.g3(new e92(zw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        jr9 jr9Var = this.K;
        if (jr9Var.getTranslationY() != f2) {
            jr9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override
    public final boolean A() {
        if (!g0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void C() {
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
    public final void D() {
        this.V = -1;
        x7c x7cVar = this.M;
        if (x7cVar != null) {
            x7cVar.a();
        }
        if (this.O) {
            i0(false);
        }
    }

    @Override
    public final void G() {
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
    public final void H(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        f0(f);
        k0();
    }

    @Override
    public final void I() {
        this.k0 = 0.0f;
        this.K.removeCallbacks(this.e0);
        if (this.c0 == null) {
            if (this.a0 && this.d0 == 0) {
                q0();
            } else {
                this.a0 = false;
                f0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        k0();
        y0();
    }

    @Override
    public final void J(boolean z) {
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
        int h0 = h0();
        int i2 = this.V;
        jr9 jr9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = h0 + jr9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (jr9Var.getChildCount() > 0) {
            f = translationY - h0;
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
        f0(f2);
        this.d0 = 0;
        if (this.a0) {
            g92 g92Var = this.e0;
            jr9Var.removeCallbacks(g92Var);
            jr9Var.postOnAnimation(g92Var);
        }
        k0();
        if (z && this.O && !this.P) {
            i0(false);
        }
        y0();
    }

    @Override
    public final void O(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        s06 s06Var;
        boolean z = this.h0;
        b32 b32Var = this.d;
        boolean x0 = b32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (s06Var = this.T) != null) {
            s06Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= bm.M(20.0f)) {
            if (b32Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - bm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            b32Var.J = true;
        } else {
            M = bm.M(52.0f);
            b32Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + b32Var.T.c + M;
        jr9 jr9Var = this.K;
        if (!jr9Var.n3() && !this.O && b32Var.b2) {
            i3 = bm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = b32Var.T.e;
        } else {
            i4 = 0;
        }
        int v = ps9.v(110.0f, i4, i3) + this.Q;
        if (jr9Var.getPaddingTop() != currentActionBarHeight || jr9Var.getPaddingBottom() != v) {
            this.j0 = true;
            jr9Var.x1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        y0();
    }

    @Override
    public final void T() {
        this.V = -1;
    }

    @Override
    public final void U(p22 p22Var) {
        this.d.g2.setTitle("");
        this.K.h3.O(false);
        s0(false);
        post(new g92(this, (byte) 5));
    }

    @Override
    public final void W() {
        this.K.D0(0);
    }

    @Override
    public final boolean X(boolean z, int i, int i2, long j, boolean z2) {
        ab7 ab7Var;
        vv1 vv1Var;
        aea aeaVar;
        long j2;
        ab7 ab7Var2;
        ws1 ws1Var;
        e02 e02Var;
        ws1 ws1Var2;
        int i3 = this.J;
        boolean E4 = lj7.s1(i3).E4();
        jr9 jr9Var = this.K;
        if (!E4 && !dlc.h(i3).p() && os9.d(jr9Var.u3, jr9Var.v3)) {
            tp9.s0(this.c, getContext(), new i92(jr9Var, (byte) 0), new g92(this, (byte) 2));
            return false;
        }
        if (jr9Var.n3() && !jr9Var.p3()) {
            if (!jr9Var.P3()) {
                or9 or9Var = this.L;
                if (or9Var != null) {
                    or9Var.setSendEnabled(jr9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = lj7.s1(i3).E4();
                b32 b32Var = this.d;
                if (!E42) {
                    e eVar = b32Var.k1;
                    if ((eVar instanceof gw1) && (ws1Var2 = ((gw1) eVar).a0) != null) {
                        ws1Var2.C1(os9.g(jr9Var.u3), z, i, i2);
                        b32Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = jr9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = jr9Var.E2();
                        ArrayList B2 = jr9Var.B2();
                        ArrayList a = ns9.a(i3, c3);
                        e eVar2 = b32Var.k1;
                        if (eVar2 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar2;
                            ab7 ab7Var3 = gw1Var.F5;
                            ab7 ab7Var4 = gw1Var.m4;
                            vv1 vv1Var2 = gw1Var.D5;
                            long i7 = gw1Var.i7();
                            aeaVar = gw1Var.W6();
                            ab7Var = ab7Var4;
                            vv1Var = vv1Var2;
                            j2 = i7;
                            ab7Var2 = ab7Var3;
                        } else {
                            ab7Var = null;
                            vv1Var = null;
                            aeaVar = null;
                            j2 = 0;
                            ab7Var2 = null;
                        }
                        qga.Q(k5.a(b32Var.N2), c3, E2, B2, a, b32Var.k0(), ab7Var2, ab7Var, vv1Var, z, i, i2, aeaVar, j, j2, 0L);
                        e eVar3 = b32Var.k1;
                        if ((eVar3 instanceof gw1) && (ws1Var = ((gw1) eVar3).a0) != null && (e02Var = ws1Var.O3) != null) {
                            e02Var.p(null, z, i, i2, 0L);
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
    public final boolean Y() {
        return !this.K.n3();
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
        if (i == rv7.k5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        jr9 jr9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof gw1) && jr9Var.t2() && m0()) {
                zu2.u(null, 2131745642, new m41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!jr9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        o54 o54Var;
        jr9 jr9Var = this.K;
        xq9 xq9Var = jr9Var.w3;
        qwb qwbVar = jr9Var.x3;
        if (!xq9Var.w() || !qwbVar.onTouchEvent(motionEvent)) {
            if (this.P && (o54Var = this.N) != null) {
                height = (int) o54Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - bm.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                i0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > bm.M(60.0f) && motionEvent.getY() < M)) && qwbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && jr9Var.l3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(s06 s06Var, wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, s06 s06Var2) {
        boolean z;
        if (wl0Var != null && wl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        s06Var.i(z, i, null, str, new kp1(this, wl0Var, pageBlock, s06Var2, (byte) 7));
        s06Var.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        s06Var.B().a.setTextSize(1, i2);
    }

    public final void f0(float f) {
        if (this.c0 != null) {
            return;
        }
        if (!this.b0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean g0() {
        jr9 jr9Var = this.K;
        if (jr9Var == null || !jr9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = hi6.M0(2131753978, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131753979, null);
        alertDialog$Builder.g(hi6.M0(2131751557, null), new vd(this) {
            public final q92 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i) {
                byte b = r2;
                q92 q92Var = this.b;
                switch (b) {
                    case 0:
                        q92Var.m0();
                        q92Var.d.dismiss();
                        return;
                    default:
                        q92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(hi6.M0(2131745586, null), new vd(this) {
            public final q92 b;

            {
                this.b = this;
            }

            @Override
            public final void o(de deVar2, int i) {
                byte b = r2;
                q92 q92Var = this.b;
                switch (b) {
                    case 0:
                        q92Var.m0();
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

    @Override
    public int getCurrentItemTop() {
        jr9 jr9Var = this.K;
        if (jr9Var.getChildCount() <= 0) {
            int paddingTop = jr9Var.getPaddingTop();
            this.U = paddingTop;
            jr9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < jr9Var.getChildCount(); i2++) {
            View childAt = jr9Var.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T == 0) {
                z = true;
            }
            if (T >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        boolean z2 = this.a0;
        b32 b32Var = this.d;
        if (!z2 && jr9Var.getTranslationY() == 0.0f && !b32Var.k() && !b32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) jr9Var.getTranslationY());
        jr9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - b32Var.T.c;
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
        b32 b32Var = this.d;
        b32Var.getClass();
        return (paddingTop - b32Var.T.c) - a.getCurrentActionBarHeight();
    }

    public fwb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final int h0() {
        jr9 jr9Var = this.K;
        if (jr9Var.getChildCount() <= 0) {
            return jr9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < jr9Var.getChildCount(); i2++) {
            View childAt = jr9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return jr9Var.getPaddingTop();
        }
        return i;
    }

    public final void i0(boolean z) {
        if (this.P) {
            this.P = false;
            o54 o54Var = this.N;
            if (o54Var != null) {
                o54Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        o54 o54Var2 = this.N;
        if (o54Var2 != null) {
            o54Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        or9 or9Var = this.L;
        if (or9Var != null) {
            or9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void j(ArrayList arrayList) {
        jr9 jr9Var = this.K;
        arrayList.add(jr9Var);
        arrayList.add(jr9Var.getOverlayView());
    }

    public final void j0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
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
        if (this.P) {
            i = bm.M(245.0f);
        } else {
            i = this.Q;
        }
        o54 o54Var = this.N;
        float f4 = 0.0f;
        if (o54Var != null) {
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
            o54Var.setTranslationY(f2);
        }
        or9 or9Var = this.L;
        if (or9Var != null) {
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
            or9Var.getBottomContainer().animate().cancel();
            or9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            or9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = or9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(f73.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        b32 b32Var = this.d;
        if (b32Var.k1 == null) {
            return;
        }
        b32 b32Var2 = new b32(getContext(), b32Var.k1, false, false, true, this.c);
        b32Var2.d3 = new n92(this, b32Var2);
        b32Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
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

    public final boolean m0() {
        e eVar = this.d.k1;
        if (eVar instanceof gw1) {
            gw1 gw1Var = (gw1) eVar;
            jr9 jr9Var = this.K;
            if (!jr9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = jr9Var.l2();
            py6.d0(k5.a(this.J).a).U1(gw1Var.a(), gw1Var.M5(gw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            ws1 ws1Var = gw1Var.a0;
            if (ws1Var != null) {
                ws1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final yo9 n0() {
        jr9 jr9Var = this.K;
        yo9 focusedEditTextOrNull = jr9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        yo9 yo9Var = this.R;
        if (yo9Var != null) {
            return yo9Var;
        }
        return jr9Var.S2();
    }

    public final int o0(yo9 yo9Var) {
        if (yo9Var == this.R && this.K.getFocusedEditTextOrNull() != yo9Var) {
            return Math.min(this.S, yo9Var.length());
        }
        return Math.max(0, yo9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.J).b(this, rv7.k5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.J).n(this, rv7.k5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new h02(this, (byte) 6));
        ofFloat.addListener(new o91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(f73.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.O;
        b32 b32Var = this.d;
        jr9 jr9Var = this.K;
        if (z) {
            yo9 S2 = jr9Var.S2();
            if (S2 != null) {
                S2.P();
                b32Var.w(S2);
            }
            i0(true);
            return;
        }
        if (this.N == null) {
            o54 o54Var = new o54(b32Var.k1, true, false, false, getContext(), true, null, b32Var.y2, true, this.c, false, false);
            this.N = o54Var;
            o54Var.setVisibility(8);
            o54 o54Var2 = this.N;
            o54Var2.x2 = false;
            o54Var2.setBottomInset(b32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new p92(this));
            addView(this.N, h3f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        yo9 S22 = jr9Var.S2();
        if (S22 != null) {
            b32Var.j(S22);
        }
        or9 or9Var = this.L;
        if (or9Var != null) {
            or9Var.setEmojiOpened(true);
        }
        s0(false);
        requestLayout();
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
                o54 o54Var = this.N;
                if (o54Var != null) {
                    o54Var.r(false);
                    this.N.z();
                }
                k0();
                return false;
            }
        } else if (this.O) {
            i0(false);
            return false;
        } else if (!this.K.I2() && !g0()) {
            return true;
        }
        return false;
    }

    public final void s0(boolean z) {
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
                        f2 = bm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new l12(b32Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    v12Var.setAlpha(f);
                    if (z2) {
                        f2 = bm.M(48.0f);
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
            i2 = bm.M(62.0f);
        }
        this.g0 = i2;
        k0();
        if (this.f0 == z2) {
            this.f0 = !z2;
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
        if (!this.K.n3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            b32 b32Var = this.d;
            if (!b32Var.S0 && b32Var.b2) {
                i = bm.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
            k0();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.u0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        or9 or9Var = this.L;
        if (or9Var != null) {
            jr9 jr9Var = this.K;
            boolean t2 = jr9Var.t2();
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null && !xp9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = or9Var.r;
            ImageView imageView2 = or9Var.n;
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

    public final void w0() {
        boolean z;
        or9 or9Var = this.L;
        if (or9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!lj7.s1(i).E4() && !dlc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            i02 sendButton = or9Var.getSendButton();
            if (z) {
                jr9 jr9Var = this.K;
                if (os9.d(jr9Var.u3, jr9Var.v3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            or9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void x() {
        bd7 bd7Var = this.l0;
        if (bd7Var != null) {
            bd7Var.g();
            this.l0 = null;
        }
        x7c x7cVar = this.M;
        if (x7cVar != null) {
            x7cVar.a();
        }
        jr9 jr9Var = this.K;
        if (jr9Var != null) {
            jr9Var.y2();
        }
        o54 o54Var = this.N;
        if (o54Var != null) {
            o54Var.A();
        }
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.x0():void");
    }

    @Override
    public final boolean y() {
        jr9 jr9Var = this.K;
        if (jr9Var != null) {
            jr9Var.y2();
            return false;
        }
        return false;
    }

    public final void y0() {
        or9 or9Var = this.L;
        if (or9Var == null) {
            return;
        }
        b32 b32Var = this.d;
        int i = b32Var.T.c;
        b32Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - bm.M(44.0f)) / 2) + i) - bm.M(8.0f);
        or9Var.setTopButtonsOffset(currentActionBarHeight);
        or9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }
}
