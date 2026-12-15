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
public final class q92 extends p22 implements ov7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final kr9 K;
    public final pr9 L;
    public z7c M;
    public p54 N;
    public boolean O;
    public boolean P;
    public int Q;
    public zo9 R;
    public int S;
    public t06 T;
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
    public cd7 l0;
    public final g92 m0;

    public q92(int i, b32 b32Var, ayb aybVar, Context context) {
        super(b32Var, aybVar, context);
        m92 m92Var = new m92(this);
        this.V = -1;
        this.e0 = new g92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new g92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        kr9 kr9Var = new kr9(context, i, aybVar, new v37(this, aybVar, (byte) 13));
        this.K = kr9Var;
        kr9Var.setAdaptiveLinkDialogs(false);
        kr9Var.setAllowTapAboveContent(false);
        addView(kr9Var, j3f.e(-1, -1, 119));
        addView(kr9Var.getOverlayView(), j3f.e(-1, -1, 119));
        a(kr9Var);
        kr9Var.I4();
        yp9 yp9Var = kr9Var.S3;
        if (yp9Var != null) {
            yp9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        pr9 pr9Var = new pr9(context, m92Var);
        this.L = pr9Var;
        pr9Var.setBackVisible(false);
        pr9Var.setTopGradientVisible(false);
        w0();
        addView(pr9Var, j3f.e(-1, -1, 119));
        pr9Var.setClipChildren(false);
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
            SharedPreferences d1 = mj7.d1();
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

    public static void p0(Context context, final String str, final zmc zmcVar, ayb aybVar) {
        String str2;
        vy0 g = qs9.g(1, aybVar, context, true);
        LinearLayout i = qs9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(8.0f);
        int i2 = eyb.A6;
        ShapeDrawable Y = eyb.Y(M, eyb.p1(0.05f, eyb.u0(i2, aybVar)));
        czb K = gzb.K(0.05f, i2);
        imageView.setBackground(Y);
        gzb.j(imageView, Y, K, null, aybVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, j3f.t(-1, -2, 49, 12, 2, 12, 0));
        o61 i3 = l4c.i(24, aybVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        wo0 wo0Var = new wo0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, aybVar, new int[]{6}, (byte) 2);
        final ax3 ax3Var = new ax3(context, ii6.M0(2131753993, null), true, false, -1, aybVar);
        zw3 zw3Var = ax3Var.d;
        zw3Var.setImeOptions(6);
        zw3Var.setMaxLines(5);
        int M2 = bm.M(24.0f);
        int i4 = eyb.X5;
        ShapeDrawable Y2 = eyb.Y(M2, eyb.u0(i4, aybVar));
        czb M3 = gzb.M(i4);
        ax3Var.setBackground(Y2);
        gzb.j(ax3Var, Y2, M3, null, aybVar);
        ax3Var.setText(strArr[0]);
        zw3Var.addTextChangedListener(new b00(strArr, wo0Var, false, (byte) 3));
        i.addView(ax3Var, j3f.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(ii6.M0(2131751313, null));
        i.addView(i3, j3f.t(-1, 48, 55, 12, 12, 12, 12));
        wo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                zw3 zw3Var2 = ax3.this.d;
                zw3Var2.clearFocus();
                bm.w1(zw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        zmcVar.a(strArr2[0]);
                    }
                }
            }
        };
        g.show();
        int i5 = eyb.U6;
        g.p0(i5);
        g.I(i5);
        i3.setOnClickListener(new hi(i3, zArr, zmcVar, strArr, g, (byte) 6));
        bm.g3(new e92(ax3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        kr9 kr9Var = this.K;
        if (kr9Var.getTranslationY() != f2) {
            kr9Var.setTranslationY(f2);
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
        z7c z7cVar = this.M;
        if (z7cVar != null) {
            z7cVar.a();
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
        kr9 kr9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = h0 + kr9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (kr9Var.getChildCount() > 0) {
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
            kr9Var.removeCallbacks(g92Var);
            kr9Var.postOnAnimation(g92Var);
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
        t06 t06Var;
        boolean z = this.h0;
        b32 b32Var = this.d;
        boolean x0 = b32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (t06Var = this.T) != null) {
            t06Var.v();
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
        kr9 kr9Var = this.K;
        if (!kr9Var.n3() && !this.O && b32Var.b2) {
            i3 = bm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = b32Var.T.e;
        } else {
            i4 = 0;
        }
        int v = qs9.v(110.0f, i4, i3) + this.Q;
        if (kr9Var.getPaddingTop() != currentActionBarHeight || kr9Var.getPaddingBottom() != v) {
            this.j0 = true;
            kr9Var.x1(0, currentActionBarHeight, 0, v);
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
        bb7 bb7Var;
        vv1 vv1Var;
        bea beaVar;
        long j2;
        bb7 bb7Var2;
        ws1 ws1Var;
        e02 e02Var;
        ws1 ws1Var2;
        int i3 = this.J;
        boolean E4 = mj7.s1(i3).E4();
        kr9 kr9Var = this.K;
        if (!E4 && !glc.h(i3).p() && ps9.d(kr9Var.u3, kr9Var.v3)) {
            up9.s0(this.c, getContext(), new i92(kr9Var, (byte) 0), new g92(this, (byte) 2));
            return false;
        }
        if (kr9Var.n3() && !kr9Var.p3()) {
            if (!kr9Var.P3()) {
                pr9 pr9Var = this.L;
                if (pr9Var != null) {
                    pr9Var.setSendEnabled(kr9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = mj7.s1(i3).E4();
                b32 b32Var = this.d;
                if (!E42) {
                    e eVar = b32Var.k1;
                    if ((eVar instanceof gw1) && (ws1Var2 = ((gw1) eVar).a0) != null) {
                        ws1Var2.C1(ps9.g(kr9Var.u3), z, i, i2);
                        b32Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = kr9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = kr9Var.E2();
                        ArrayList B2 = kr9Var.B2();
                        ArrayList a = os9.a(i3, c3);
                        e eVar2 = b32Var.k1;
                        if (eVar2 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar2;
                            bb7 bb7Var3 = gw1Var.F5;
                            bb7 bb7Var4 = gw1Var.m4;
                            vv1 vv1Var2 = gw1Var.D5;
                            long i7 = gw1Var.i7();
                            beaVar = gw1Var.W6();
                            bb7Var = bb7Var4;
                            vv1Var = vv1Var2;
                            j2 = i7;
                            bb7Var2 = bb7Var3;
                        } else {
                            bb7Var = null;
                            vv1Var = null;
                            beaVar = null;
                            j2 = 0;
                            bb7Var2 = null;
                        }
                        rga.Q(k5.a(b32Var.N2), c3, E2, B2, a, b32Var.k0(), bb7Var2, bb7Var, vv1Var, z, i, i2, beaVar, j, j2, 0L);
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
        if (i == sv7.k5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        kr9 kr9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof gw1) && kr9Var.t2() && m0()) {
                zu2.u(null, 2131745642, new m41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!kr9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        p54 p54Var;
        kr9 kr9Var = this.K;
        yq9 yq9Var = kr9Var.w3;
        swb swbVar = kr9Var.x3;
        if (!yq9Var.w() || !swbVar.onTouchEvent(motionEvent)) {
            if (this.P && (p54Var = this.N) != null) {
                height = (int) p54Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - bm.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                i0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > bm.M(60.0f) && motionEvent.getY() < M)) && swbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && kr9Var.l3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(t06 t06Var, wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, t06 t06Var2) {
        boolean z;
        if (wl0Var != null && wl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        t06Var.i(z, i, null, str, new kp1(this, wl0Var, pageBlock, t06Var2, (byte) 7));
        t06Var.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        t06Var.B().a.setTextSize(1, i2);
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
        kr9 kr9Var = this.K;
        if (kr9Var == null || !kr9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ii6.M0(2131753978, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131753979, null);
        alertDialog$Builder.g(ii6.M0(2131751557, null), new vd(this) {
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
        alertDialog$Builder.j(ii6.M0(2131745586, null), new vd(this) {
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
        kr9 kr9Var = this.K;
        if (kr9Var.getChildCount() <= 0) {
            int paddingTop = kr9Var.getPaddingTop();
            this.U = paddingTop;
            kr9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < kr9Var.getChildCount(); i2++) {
            View childAt = kr9Var.getChildAt(i2);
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
        if (!z2 && kr9Var.getTranslationY() == 0.0f && !b32Var.k() && !b32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) kr9Var.getTranslationY());
        kr9Var.setTopGlowOffset(Math.max(0, translationY));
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

    public hwb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final int h0() {
        kr9 kr9Var = this.K;
        if (kr9Var.getChildCount() <= 0) {
            return kr9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < kr9Var.getChildCount(); i2++) {
            View childAt = kr9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return kr9Var.getPaddingTop();
        }
        return i;
    }

    public final void i0(boolean z) {
        if (this.P) {
            this.P = false;
            p54 p54Var = this.N;
            if (p54Var != null) {
                p54Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        p54 p54Var2 = this.N;
        if (p54Var2 != null) {
            p54Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        pr9 pr9Var = this.L;
        if (pr9Var != null) {
            pr9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void j(ArrayList arrayList) {
        kr9 kr9Var = this.K;
        arrayList.add(kr9Var);
        arrayList.add(kr9Var.getOverlayView());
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
        p54 p54Var = this.N;
        float f4 = 0.0f;
        if (p54Var != null) {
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
            p54Var.setTranslationY(f2);
        }
        pr9 pr9Var = this.L;
        if (pr9Var != null) {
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
            pr9Var.getBottomContainer().animate().cancel();
            pr9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            pr9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = pr9Var.getBottomInnerContainer().animate();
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
            kr9 kr9Var = this.K;
            if (!kr9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = kr9Var.l2();
            qy6.d0(k5.a(this.J).a).U1(gw1Var.a(), gw1Var.M5(gw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            ws1 ws1Var = gw1Var.a0;
            if (ws1Var != null) {
                ws1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final zo9 n0() {
        kr9 kr9Var = this.K;
        zo9 focusedEditTextOrNull = kr9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        zo9 zo9Var = this.R;
        if (zo9Var != null) {
            return zo9Var;
        }
        return kr9Var.S2();
    }

    public final int o0(zo9 zo9Var) {
        if (zo9Var == this.R && this.K.getFocusedEditTextOrNull() != zo9Var) {
            return Math.min(this.S, zo9Var.length());
        }
        return Math.max(0, zo9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.J).b(this, sv7.k5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.J).n(this, sv7.k5);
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
        kr9 kr9Var = this.K;
        if (z) {
            zo9 S2 = kr9Var.S2();
            if (S2 != null) {
                S2.P();
                b32Var.w(S2);
            }
            i0(true);
            return;
        }
        if (this.N == null) {
            p54 p54Var = new p54(b32Var.k1, true, false, false, getContext(), true, null, b32Var.y2, true, this.c, false, false);
            this.N = p54Var;
            p54Var.setVisibility(8);
            p54 p54Var2 = this.N;
            p54Var2.x2 = false;
            p54Var2.setBottomInset(b32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new p92(this));
            addView(this.N, j3f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        zo9 S22 = kr9Var.S2();
        if (S22 != null) {
            b32Var.j(S22);
        }
        pr9 pr9Var = this.L;
        if (pr9Var != null) {
            pr9Var.setEmojiOpened(true);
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
                p54 p54Var = this.N;
                if (p54Var != null) {
                    p54Var.r(false);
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
        pr9 pr9Var = this.L;
        if (pr9Var != null) {
            kr9 kr9Var = this.K;
            boolean t2 = kr9Var.t2();
            yp9 yp9Var = kr9Var.S3;
            if (yp9Var != null && !yp9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = pr9Var.r;
            ImageView imageView2 = pr9Var.n;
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
        pr9 pr9Var = this.L;
        if (pr9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!mj7.s1(i).E4() && !glc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            i02 sendButton = pr9Var.getSendButton();
            if (z) {
                kr9 kr9Var = this.K;
                if (ps9.d(kr9Var.u3, kr9Var.v3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            pr9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void x() {
        cd7 cd7Var = this.l0;
        if (cd7Var != null) {
            cd7Var.g();
            this.l0 = null;
        }
        z7c z7cVar = this.M;
        if (z7cVar != null) {
            z7cVar.a();
        }
        kr9 kr9Var = this.K;
        if (kr9Var != null) {
            kr9Var.y2();
        }
        p54 p54Var = this.N;
        if (p54Var != null) {
            p54Var.A();
        }
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.x0():void");
    }

    @Override
    public final boolean y() {
        kr9 kr9Var = this.K;
        if (kr9Var != null) {
            kr9Var.y2();
            return false;
        }
        return false;
    }

    public final void y0() {
        pr9 pr9Var = this.L;
        if (pr9Var == null) {
            return;
        }
        b32 b32Var = this.d;
        int i = b32Var.T.c;
        b32Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - bm.M(44.0f)) / 2) + i) - bm.M(8.0f);
        pr9Var.setTopButtonsOffset(currentActionBarHeight);
        pr9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }
}
