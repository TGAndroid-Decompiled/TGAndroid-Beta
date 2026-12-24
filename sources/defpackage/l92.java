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
public final class l92 extends i22 implements tw7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final ht9 K;
    public final mt9 L;
    public qac M;
    public n54 N;
    public boolean O;
    public boolean P;
    public int Q;
    public wq9 R;
    public int S;
    public g16 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final b92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public fe7 l0;
    public final b92 m0;

    public l92(int i, u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        h92 h92Var = new h92(this);
        this.V = -1;
        this.e0 = new b92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new b92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        ht9 ht9Var = new ht9(context, i, k0cVar, new vj2(this, k0cVar, false, (byte) 15));
        this.K = ht9Var;
        ht9Var.setAdaptiveLinkDialogs(false);
        ht9Var.setAllowTapAboveContent(false);
        addView(ht9Var, o6f.e(-1, -1, 119));
        addView(ht9Var.getOverlayView(), o6f.e(-1, -1, 119));
        a(ht9Var);
        ht9Var.J4();
        wr9 wr9Var = ht9Var.R3;
        if (wr9Var != null) {
            wr9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        mt9 mt9Var = new mt9(context, h92Var);
        this.L = mt9Var;
        mt9Var.setBackVisible(false);
        mt9Var.setTopGradientVisible(false);
        w0();
        addView(mt9Var, o6f.e(-1, -1, 119));
        mt9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new f92(this, (byte) 0));
    }

    public static void c0(l92 l92Var) {
        l92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        u22 u22Var = this.d;
        int J = u22Var.y2.J();
        if (J <= 0) {
            SharedPreferences d1 = pk7.d1();
            if (u22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = d1.getInt(str, bm.M(200.0f));
        }
        if (J <= 0) {
            J = bm.M(200.0f);
        }
        return J + u22Var.T.e;
    }

    public static void p0(Context context, final String str, final cqc cqcVar, k0c k0cVar) {
        String str2;
        ry0 g = nu9.g(1, k0cVar, context, true);
        LinearLayout i = nu9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(8.0f);
        int i2 = p0c.A6;
        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.05f, p0c.u0(i2, k0cVar)));
        n1c K = r1c.K(0.05f, i2);
        imageView.setBackground(Z);
        r1c.j(imageView, Z, K, null, k0cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, o6f.t(-1, -2, 49, 12, 2, 12, 0));
        l61 i3 = m0c.i(24, k0cVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        uo0 uo0Var = new uo0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, k0cVar, new int[]{6}, (byte) 2);
        final bx3 bx3Var = new bx3(context, wi6.M0(2131753993, null), true, false, -1, k0cVar);
        ax3 ax3Var = bx3Var.d;
        ax3Var.setImeOptions(6);
        ax3Var.setMaxLines(5);
        int M2 = bm.M(24.0f);
        int i4 = p0c.X5;
        ShapeDrawable Z2 = p0c.Z(M2, p0c.u0(i4, k0cVar));
        n1c M3 = r1c.M(i4);
        bx3Var.setBackground(Z2);
        r1c.j(bx3Var, Z2, M3, null, k0cVar);
        bx3Var.setText(strArr[0]);
        ax3Var.addTextChangedListener(new c00(strArr, uo0Var, false, (byte) 3));
        i.addView(bx3Var, o6f.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(wi6.M0(2131751310, null));
        i.addView(i3, o6f.t(-1, 48, 55, 12, 12, 12, 12));
        uo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                ax3 ax3Var2 = bx3.this.d;
                ax3Var2.clearFocus();
                bm.x1(ax3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        cqcVar.a(strArr2[0]);
                    }
                }
            }
        };
        g.show();
        int i5 = p0c.U6;
        g.q0(i5);
        g.H(i5);
        i3.setOnClickListener(new hi(i3, zArr, cqcVar, strArr, g, (byte) 6));
        bm.h3(new z82(bx3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        ht9 ht9Var = this.K;
        if (ht9Var.getTranslationY() != f2) {
            ht9Var.setTranslationY(f2);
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
        qac qacVar = this.M;
        if (qacVar != null) {
            qacVar.b();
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
                q0();
            } else {
                this.a0 = false;
                e0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        j0();
        y0();
    }

    @Override
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.h0 = z;
        u22 u22Var = this.d;
        int i = u22Var.b0;
        if (i < 0) {
            i = u22Var.T.g;
        }
        this.k0 = Math.max(0, i - u22Var.T.e) - u22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        ht9 ht9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + ht9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (ht9Var.getChildCount() > 0) {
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
            b92 b92Var = this.e0;
            ht9Var.removeCallbacks(b92Var);
            ht9Var.postOnAnimation(b92Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        y0();
    }

    @Override
    public final void N(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        g16 g16Var;
        boolean z = this.h0;
        u22 u22Var = this.d;
        boolean x0 = u22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (g16Var = this.T) != null) {
            g16Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= bm.M(20.0f)) {
            if (u22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - bm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            u22Var.J = true;
        } else {
            M = bm.M(52.0f);
            u22Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + u22Var.T.c + M;
        ht9 ht9Var = this.K;
        if (!ht9Var.o3() && !this.O && u22Var.b2) {
            i3 = bm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = u22Var.T.e;
        } else {
            i4 = 0;
        }
        int w = nu9.w(110.0f, i4, i3) + this.Q;
        if (ht9Var.getPaddingTop() != currentActionBarHeight || ht9Var.getPaddingBottom() != w) {
            this.j0 = true;
            ht9Var.y1(0, currentActionBarHeight, 0, w);
            this.j0 = false;
        }
        y0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(i22 i22Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        s0(false);
        post(new b92(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        fc7 fc7Var;
        ov1 ov1Var;
        zfa zfaVar;
        long j2;
        fc7 fc7Var2;
        ps1 ps1Var;
        xz1 xz1Var;
        ps1 ps1Var2;
        int i3 = this.J;
        boolean G4 = pk7.u1(i3).G4();
        ht9 ht9Var = this.K;
        if (!G4 && !znc.h(i3).p() && mu9.d(ht9Var.t3, ht9Var.u3)) {
            sr9.s0(this.c, getContext(), new d92(ht9Var, (byte) 0), new b92(this, (byte) 2));
            return false;
        }
        if (ht9Var.o3() && !ht9Var.q3()) {
            if (!ht9Var.Q3()) {
                mt9 mt9Var = this.L;
                if (mt9Var != null) {
                    mt9Var.setSendEnabled(ht9Var.Q3());
                    return false;
                }
            } else {
                boolean G42 = pk7.u1(i3).G4();
                u22 u22Var = this.d;
                if (!G42) {
                    e eVar = u22Var.k1;
                    if ((eVar instanceof zv1) && (ps1Var2 = ((zv1) eVar).b0) != null) {
                        ps1Var2.D1(mu9.g(ht9Var.t3), z, i, i2);
                        u22Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList d3 = ht9Var.d3();
                    if (!d3.isEmpty()) {
                        ArrayList F2 = ht9Var.F2();
                        ArrayList C2 = ht9Var.C2();
                        ArrayList a = lu9.a(i3, d3);
                        e eVar2 = u22Var.k1;
                        if (eVar2 instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar2;
                            fc7 fc7Var3 = zv1Var.G5;
                            fc7 fc7Var4 = zv1Var.n4;
                            ov1 ov1Var2 = zv1Var.E5;
                            long i7 = zv1Var.i7();
                            zfaVar = zv1Var.W6();
                            fc7Var = fc7Var4;
                            ov1Var = ov1Var2;
                            j2 = i7;
                            fc7Var2 = fc7Var3;
                        } else {
                            fc7Var = null;
                            ov1Var = null;
                            zfaVar = null;
                            j2 = 0;
                            fc7Var2 = null;
                        }
                        pia.Q(k5.a(u22Var.N2), d3, F2, C2, a, u22Var.j0(), fc7Var2, fc7Var, ov1Var, z, i, i2, zfaVar, j, j2, 0L);
                        e eVar3 = u22Var.k1;
                        if ((eVar3 instanceof zv1) && (ps1Var = ((zv1) eVar3).b0) != null && (xz1Var = ps1Var.O3) != null) {
                            xz1Var.u(null, z, i, i2, 0L);
                        }
                        u22Var.V(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X() {
        return !this.K.o3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(g16 g16Var, vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, g16 g16Var2) {
        boolean z;
        if (vl0Var != null && vl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        g16Var.i(z, i, null, str, new hp1(this, vl0Var, pageBlock, g16Var2, (byte) 7));
        g16Var.B().a.setTypeface(bm.r1("fonts/mw_bold.ttf"));
        g16Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.n5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        ht9 ht9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof zv1) && ht9Var.u2() && l0()) {
                xu2.u(null, 2131745592, new j41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!ht9Var.l3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        n54 n54Var;
        ht9 ht9Var = this.K;
        vs9 vs9Var = ht9Var.v3;
        bzb bzbVar = ht9Var.w3;
        if (!vs9Var.w() || !bzbVar.onTouchEvent(motionEvent)) {
            if (this.P && (n54Var = this.N) != null) {
                height = (int) n54Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - bm.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > bm.M(60.0f) && motionEvent.getY() < M)) && bzbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && ht9Var.m3(motionEvent)) {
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
        ht9 ht9Var = this.K;
        if (ht9Var == null || !ht9Var.o3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = wi6.M0(2131753978, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131753979, null);
        alertDialog$Builder.g(wi6.M0(2131751554, null), new vd(this) {
            public final l92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i) {
                byte b = r2;
                l92 l92Var = this.b;
                switch (b) {
                    case 0:
                        l92Var.l0();
                        l92Var.d.dismiss();
                        return;
                    default:
                        l92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(wi6.M0(2131745536, null), new vd(this) {
            public final l92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(de deVar2, int i) {
                byte b = r2;
                l92 l92Var = this.b;
                switch (b) {
                    case 0:
                        l92Var.l0();
                        l92Var.d.dismiss();
                        return;
                    default:
                        l92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        ht9 ht9Var = this.K;
        if (ht9Var.getChildCount() <= 0) {
            return ht9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ht9Var.getChildCount(); i2++) {
            View childAt = ht9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ht9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        ht9 ht9Var = this.K;
        if (ht9Var.getChildCount() <= 0) {
            int paddingTop = ht9Var.getPaddingTop();
            this.U = paddingTop;
            ht9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ht9Var.getChildCount(); i2++) {
            View childAt = ht9Var.getChildAt(i2);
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
        boolean z2 = this.a0;
        u22 u22Var = this.d;
        if (!z2 && ht9Var.getTranslationY() == 0.0f && !u22Var.k() && !u22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) ht9Var.getTranslationY());
        ht9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - u22Var.T.c;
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
        u22 u22Var = this.d;
        u22Var.getClass();
        return (paddingTop - u22Var.T.c) - a.getCurrentActionBarHeight();
    }

    public qyb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            n54 n54Var = this.N;
            if (n54Var != null) {
                n54Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        n54 n54Var2 = this.N;
        if (n54Var2 != null) {
            n54Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        mt9 mt9Var = this.L;
        if (mt9Var != null) {
            mt9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    public final void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        ht9 ht9Var = this.K;
        arrayList.add(ht9Var);
        arrayList.add(ht9Var.getOverlayView());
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
        n54 n54Var = this.N;
        float f4 = 0.0f;
        if (n54Var != null) {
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
            n54Var.setTranslationY(f2);
        }
        mt9 mt9Var = this.L;
        if (mt9Var != null) {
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
            mt9Var.getBottomContainer().animate().cancel();
            mt9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            mt9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = mt9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(a73.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        u22 u22Var = this.d;
        if (u22Var.k1 == null) {
            return;
        }
        u22 u22Var2 = new u22(getContext(), u22Var.k1, false, false, true, this.c);
        u22Var2.d3 = new i92(this, u22Var2);
        u22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        u22Var2.X0(1, true);
        u22Var2.Z(i);
        u22Var2.v4 = new c92(this, u22Var2);
        u22Var2.Z0 = new c92(this, u22Var2);
        u22Var2.Y0 = new j92(this, u22Var2);
        u22Var2.v0();
        if (i2 != 0) {
            u22Var2.I0(i2);
        }
        u22Var2.u(true, false);
        u22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof zv1) {
            zv1 zv1Var = (zv1) eVar;
            ht9 ht9Var = this.K;
            if (!ht9Var.u2()) {
                return false;
            }
            TL_iv.RichMessage m2 = ht9Var.m2();
            uz6.e0(k5.a(this.J).a).V1(zv1Var.a(), zv1Var.M5(zv1Var.G5), "", null, null, null, null, 0L, false, false, m2);
            ps1 ps1Var = zv1Var.b0;
            if (ps1Var != null) {
                ps1Var.setRichDraftPreview(m2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final wq9 m0() {
        ht9 ht9Var = this.K;
        wq9 focusedEditTextOrNull = ht9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wq9 wq9Var = this.R;
        if (wq9Var != null) {
            return wq9Var;
        }
        return ht9Var.T2();
    }

    public final int n0(wq9 wq9Var) {
        if (wq9Var == this.R && this.K.getFocusedEditTextOrNull() != wq9Var) {
            return Math.min(this.S, wq9Var.length());
        }
        return Math.max(0, wq9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.J).b(this, xw7.n5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.J).n(this, xw7.n5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a02(this, (byte) 6));
        ofFloat.addListener(new l91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(a73.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.O;
        u22 u22Var = this.d;
        ht9 ht9Var = this.K;
        if (z) {
            wq9 T2 = ht9Var.T2();
            if (T2 != null) {
                T2.P();
                u22Var.v(T2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            n54 n54Var = new n54(u22Var.k1, true, false, false, getContext(), true, null, u22Var.y2, true, this.c, false, false);
            this.N = n54Var;
            n54Var.setVisibility(8);
            n54 n54Var2 = this.N;
            n54Var2.w2 = false;
            n54Var2.setBottomInset(u22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new k92(this));
            addView(this.N, o6f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        wq9 T22 = ht9Var.T2();
        if (T22 != null) {
            u22Var.j(T22);
        }
        mt9 mt9Var = this.L;
        if (mt9Var != null) {
            mt9Var.setEmojiOpened(true);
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
                n54 n54Var = this.N;
                if (n54Var != null) {
                    n54Var.r(false);
                    this.N.z();
                }
                j0();
                return false;
            }
        } else if (this.O) {
            h0(false);
            return false;
        } else if (!this.K.J2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void s0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.K.o3() && !this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        u22 u22Var = this.d;
        o12 o12Var = u22Var.B2;
        if (u22Var.w4 != z2) {
            u22Var.w4 = z2;
            if (u22Var.b2) {
                o12Var.animate().cancel();
                if (!z2) {
                    o12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = o12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = bm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new e12(u22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    o12Var.setAlpha(f);
                    if (z2) {
                        f2 = bm.M(48.0f);
                    }
                    o12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    o12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !u22Var.S0 && u22Var.b2) {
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
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    public final void t0() {
        boolean z;
        int i = 0;
        if (!this.K.o3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            u22 u22Var = this.d;
            if (!u22Var.S0 && u22Var.b2) {
                i = bm.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
            j0();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l92.u0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        mt9 mt9Var = this.L;
        if (mt9Var != null) {
            ht9 ht9Var = this.K;
            boolean u2 = ht9Var.u2();
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null && !wr9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = mt9Var.r;
            ImageView imageView2 = mt9Var.n;
            imageView2.setEnabled(u2);
            float f2 = 0.35f;
            if (u2) {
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
        fe7 fe7Var = this.l0;
        if (fe7Var != null) {
            fe7Var.g();
            this.l0 = null;
        }
        qac qacVar = this.M;
        if (qacVar != null) {
            qacVar.b();
        }
        ht9 ht9Var = this.K;
        if (ht9Var != null) {
            ht9Var.z2();
        }
        n54 n54Var = this.N;
        if (n54Var != null) {
            n54Var.A();
        }
    }

    public final void w0() {
        boolean z;
        mt9 mt9Var = this.L;
        if (mt9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!pk7.u1(i).G4() && !znc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            b02 sendButton = mt9Var.getSendButton();
            if (z) {
                ht9 ht9Var = this.K;
                if (mu9.d(ht9Var.t3, ht9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            mt9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean x() {
        ht9 ht9Var = this.K;
        if (ht9Var != null) {
            ht9Var.z2();
            return false;
        }
        return false;
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l92.x0():void");
    }

    public final void y0() {
        mt9 mt9Var = this.L;
        if (mt9Var == null) {
            return;
        }
        u22 u22Var = this.d;
        int i = u22Var.T.c;
        u22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - bm.M(44.0f)) / 2) + i) - bm.M(8.0f);
        mt9Var.setTopButtonsOffset(currentActionBarHeight);
        mt9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }
}
