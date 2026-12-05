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
public final class j92 extends k22 implements nt7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final dp9 K;
    public final ip9 L;
    public c5c M;
    public s44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public tm9 R;
    public int S;
    public ny5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final z82 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public eb7 l0;
    public final z82 m0;

    public j92(int i, w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        f92 f92Var = new f92(this);
        this.V = -1;
        this.e0 = new z82(this, (byte) 3);
        this.f0 = true;
        this.m0 = new z82(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        dp9 dp9Var = new dp9(context, i, hvbVar, new y17(this, hvbVar, (byte) 14));
        this.K = dp9Var;
        dp9Var.setAdaptiveLinkDialogs(false);
        dp9Var.setAllowTapAboveContent(false);
        addView(dp9Var, j0f.e(-1, -1, 119));
        addView(dp9Var.getOverlayView(), j0f.e(-1, -1, 119));
        a(dp9Var);
        dp9Var.H4();
        rn9 rn9Var = dp9Var.R3;
        if (rn9Var != null) {
            rn9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        ip9 ip9Var = new ip9(context, f92Var);
        this.L = ip9Var;
        ip9Var.setBackVisible(false);
        ip9Var.setTopGradientVisible(false);
        v0();
        addView(ip9Var, j0f.e(-1, -1, 119));
        ip9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 0));
    }

    public static void c0(j92 j92Var) {
        j92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        w22 w22Var = this.d;
        int R = w22Var.y2.R();
        if (R <= 0) {
            SharedPreferences d1 = kh7.d1();
            if (w22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            R = d1.getInt(str, pl.M(200.0f));
        }
        if (R <= 0) {
            R = pl.M(200.0f);
        }
        return R + w22Var.T.e;
    }

    public static void o0(Context context, final String str, final fkc fkcVar, hvb hvbVar) {
        String str2;
        ly0 h = io9.h(1, hvbVar, context, true);
        LinearLayout i = io9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        int M = pl.M(8.0f);
        int i2 = lvb.G6;
        ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.05f, lvb.v0(i2, hvbVar)));
        fwb K = jwb.K(0.05f, i2);
        imageView.setBackground(b0);
        jwb.j(imageView, b0, K, null, hvbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, j0f.t(-1, -2, 49, 12, 2, 12, 0));
        b61 i3 = wub.i(24, hvbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lo0 lo0Var = new lo0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, hvbVar, new int[]{6}, (byte) 2);
        final dw3 dw3Var = new dw3(context, ag6.M0(2131753993, null), true, false, -1, hvbVar);
        cw3 cw3Var = dw3Var.d;
        cw3Var.setImeOptions(6);
        cw3Var.setMaxLines(5);
        int M2 = pl.M(24.0f);
        int i4 = lvb.d6;
        ShapeDrawable b02 = lvb.b0(M2, lvb.v0(i4, hvbVar));
        fwb M3 = jwb.M(i4);
        dw3Var.setBackground(b02);
        jwb.j(dw3Var, b02, M3, null, hvbVar);
        dw3Var.setText(strArr[0]);
        cw3Var.addTextChangedListener(new qz(strArr, lo0Var, false, (byte) 3));
        i.addView(dw3Var, j0f.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(ag6.M0(2131751311, null));
        i.addView(i3, j0f.t(-1, 48, 55, 12, 12, 12, 12));
        lo0Var.run();
        h.N = i;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                cw3 cw3Var2 = dw3.this.d;
                cw3Var2.clearFocus();
                pl.v1(cw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        fkcVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i5 = lvb.a7;
        h.p0(i5);
        h.H(i5);
        i3.setOnClickListener(new vh(i3, zArr, fkcVar, strArr, h, (byte) 6));
        pl.f3(new x82(dw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        dp9 dp9Var = this.K;
        if (dp9Var.getTranslationY() != f2) {
            dp9Var.setTranslationY(f2);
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
        c5c c5cVar = this.M;
        if (c5cVar != null) {
            c5cVar.a();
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
        w22 w22Var = this.d;
        int i = w22Var.b0;
        if (i < 0) {
            i = w22Var.T.g;
        }
        this.k0 = Math.max(0, i - w22Var.T.e) - w22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        dp9 dp9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + dp9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (dp9Var.getChildCount() > 0) {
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
            z82 z82Var = this.e0;
            dp9Var.removeCallbacks(z82Var);
            dp9Var.postOnAnimation(z82Var);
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
        ny5 ny5Var;
        boolean z = this.h0;
        w22 w22Var = this.d;
        boolean x0 = w22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (ny5Var = this.T) != null) {
            ny5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= pl.M(20.0f)) {
            if (w22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - pl.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            w22Var.J = true;
        } else {
            M = pl.M(52.0f);
            w22Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + w22Var.T.c + M;
        dp9 dp9Var = this.K;
        if (!dp9Var.m3() && !this.O && w22Var.b2) {
            i3 = pl.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = w22Var.T.e;
        } else {
            i4 = 0;
        }
        int v = io9.v(110.0f, i4, i3) + this.Q;
        if (dp9Var.getPaddingTop() != currentActionBarHeight || dp9Var.getPaddingBottom() != v) {
            this.j0 = true;
            dp9Var.w1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(k22 k22Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        r0(false);
        post(new z82(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        e97 e97Var;
        qv1 qv1Var;
        vba vbaVar;
        long j2;
        e97 e97Var2;
        ns1 ns1Var;
        zz1 zz1Var;
        ns1 ns1Var2;
        int i3 = this.J;
        boolean E4 = kh7.s1(i3).E4();
        dp9 dp9Var = this.K;
        if (!E4 && !nic.h(i3).p() && iq9.d(dp9Var.t3, dp9Var.u3)) {
            nn9.r0(this.c, getContext(), new b92(dp9Var, (byte) 0), new z82(this, (byte) 2));
            return false;
        }
        if (dp9Var.m3() && !dp9Var.o3()) {
            if (!dp9Var.O3()) {
                ip9 ip9Var = this.L;
                if (ip9Var != null) {
                    ip9Var.setSendEnabled(dp9Var.O3());
                    return false;
                }
            } else {
                boolean E42 = kh7.s1(i3).E4();
                w22 w22Var = this.d;
                if (!E42) {
                    e eVar = w22Var.k1;
                    if ((eVar instanceof bw1) && (ns1Var2 = ((bw1) eVar).a0) != null) {
                        ns1Var2.C1(iq9.g(dp9Var.t3), z, i, i2);
                        w22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList b3 = dp9Var.b3();
                    if (!b3.isEmpty()) {
                        ArrayList D2 = dp9Var.D2();
                        ArrayList A2 = dp9Var.A2();
                        ArrayList a = hq9.a(i3, b3);
                        e eVar2 = w22Var.k1;
                        if (eVar2 instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar2;
                            e97 e97Var3 = bw1Var.F5;
                            e97 e97Var4 = bw1Var.m4;
                            qv1 qv1Var2 = bw1Var.D5;
                            long j7 = bw1Var.j7();
                            vbaVar = bw1Var.X6();
                            e97Var = e97Var4;
                            qv1Var = qv1Var2;
                            j2 = j7;
                            e97Var2 = e97Var3;
                        } else {
                            e97Var = null;
                            qv1Var = null;
                            vbaVar = null;
                            j2 = 0;
                            e97Var2 = null;
                        }
                        kea.Q(k5.a(w22Var.N2), b3, D2, A2, a, w22Var.k0(), e97Var2, e97Var, qv1Var, z, i, i2, vbaVar, j, j2, 0L);
                        e eVar3 = w22Var.k1;
                        if ((eVar3 instanceof bw1) && (ns1Var = ((bw1) eVar3).a0) != null && (zz1Var = ns1Var.O3) != null) {
                            zz1Var.w(null, z, i, i2, 0L);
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
    public final boolean X() {
        return !this.K.m3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(ny5 ny5Var, kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, ny5 ny5Var2) {
        boolean z;
        if (kl0Var != null && kl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        ny5Var.i(z, i, null, str, new dp1(this, kl0Var, pageBlock, ny5Var2, (byte) 7));
        ny5Var.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        ny5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.k5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        dp9 dp9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof bw1) && dp9Var.s2() && l0()) {
                zt2.u(null, 2131745674, new c41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!dp9Var.j3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        s44 s44Var;
        dp9 dp9Var = this.K;
        ro9 ro9Var = dp9Var.v3;
        xtb xtbVar = dp9Var.w3;
        if (!ro9Var.w() || !xtbVar.onTouchEvent(motionEvent)) {
            if (this.P && (s44Var = this.N) != null) {
                height = (int) s44Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - pl.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > pl.M(60.0f) && motionEvent.getY() < M)) && xtbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && dp9Var.k3(motionEvent)) {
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
        dp9 dp9Var = this.K;
        if (dp9Var == null || !dp9Var.m3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ag6.M0(2131753978, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131753979, null);
        alertDialog$Builder.g(ag6.M0(2131751555, null), new nd(this) {
            public final j92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                j92 j92Var = this.b;
                switch (b) {
                    case 0:
                        j92Var.l0();
                        j92Var.d.dismiss();
                        return;
                    default:
                        j92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(ag6.M0(2131745618, null), new nd(this) {
            public final j92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                j92 j92Var = this.b;
                switch (b) {
                    case 0:
                        j92Var.l0();
                        j92Var.d.dismiss();
                        return;
                    default:
                        j92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        dp9 dp9Var = this.K;
        if (dp9Var.getChildCount() <= 0) {
            return dp9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < dp9Var.getChildCount(); i2++) {
            View childAt = dp9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return dp9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        dp9 dp9Var = this.K;
        if (dp9Var.getChildCount() <= 0) {
            int paddingTop = dp9Var.getPaddingTop();
            this.U = paddingTop;
            dp9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < dp9Var.getChildCount(); i2++) {
            View childAt = dp9Var.getChildAt(i2);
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
        w22 w22Var = this.d;
        if (!z2 && dp9Var.getTranslationY() == 0.0f && !w22Var.k() && !w22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) dp9Var.getTranslationY());
        dp9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - w22Var.T.c;
        int M = pl.M(7.0f);
        if (i3 < pl.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        w22 w22Var = this.d;
        w22Var.getClass();
        return (paddingTop - w22Var.T.c) - a.getCurrentActionBarHeight();
    }

    public mtb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            s44 s44Var = this.N;
            if (s44Var != null) {
                s44Var.r(false);
                if (!z) {
                    this.N.y();
                }
            }
        }
        this.R = null;
        s44 s44Var2 = this.N;
        if (s44Var2 != null) {
            s44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        ip9 ip9Var = this.L;
        if (ip9Var != null) {
            ip9Var.setEmojiOpened(false);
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
        dp9 dp9Var = this.K;
        arrayList.add(dp9Var);
        arrayList.add(dp9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.P) {
            i = pl.M(245.0f);
        } else {
            i = this.Q;
        }
        s44 s44Var = this.N;
        float f4 = 0.0f;
        if (s44Var != null) {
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
            s44Var.setTranslationY(f2);
        }
        ip9 ip9Var = this.L;
        if (ip9Var != null) {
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
            ip9Var.getBottomContainer().animate().cancel();
            ip9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            ip9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = ip9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(j63.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        w22 w22Var = this.d;
        if (w22Var.k1 == null) {
            return;
        }
        w22 w22Var2 = new w22(getContext(), w22Var.k1, false, false, true, this.c);
        w22Var2.d3 = new g92(this, w22Var2);
        w22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        w22Var2.X0(1, true);
        w22Var2.a0(i);
        w22Var2.v4 = new a92(this, w22Var2);
        w22Var2.Z0 = new a92(this, w22Var2);
        w22Var2.Y0 = new h92(this, w22Var2);
        w22Var2.v0();
        if (i2 != 0) {
            w22Var2.I0(i2);
        }
        w22Var2.u(true, false);
        w22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof bw1) {
            bw1 bw1Var = (bw1) eVar;
            dp9 dp9Var = this.K;
            if (!dp9Var.s2()) {
                return false;
            }
            TL_iv.RichMessage k2 = dp9Var.k2();
            sw6.d0(k5.a(this.J).a).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, k2);
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var != null) {
                ns1Var.setRichDraftPreview(k2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final tm9 m0() {
        dp9 dp9Var = this.K;
        tm9 focusedEditTextOrNull = dp9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        tm9 tm9Var = this.R;
        if (tm9Var != null) {
            return tm9Var;
        }
        return dp9Var.R2();
    }

    public final int n0(tm9 tm9Var) {
        if (tm9Var == this.R && this.K.getFocusedEditTextOrNull() != tm9Var) {
            return Math.min(this.S, tm9Var.length());
        }
        return Math.max(0, tm9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.J).b(this, rt7.k5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.J).n(this, rt7.k5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gt1(this, (byte) 7));
        ofFloat.addListener(new a91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        w22 w22Var = this.d;
        dp9 dp9Var = this.K;
        if (z) {
            tm9 R2 = dp9Var.R2();
            if (R2 != null) {
                R2.P();
                w22Var.v(R2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            s44 s44Var = new s44(w22Var.k1, true, false, false, getContext(), true, null, w22Var.y2, true, this.c, false, false);
            this.N = s44Var;
            s44Var.setVisibility(8);
            s44 s44Var2 = this.N;
            s44Var2.x2 = false;
            s44Var2.setBottomInset(w22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new i92(this));
            addView(this.N, j0f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        tm9 R22 = dp9Var.R2();
        if (R22 != null) {
            w22Var.j(R22);
        }
        ip9 ip9Var = this.L;
        if (ip9Var != null) {
            ip9Var.setEmojiOpened(true);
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
                s44 s44Var = this.N;
                if (s44Var != null) {
                    s44Var.r(false);
                    this.N.y();
                }
                j0();
                return false;
            }
        } else if (this.O) {
            h0(false);
            return false;
        } else if (!this.K.H2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void r0(boolean z) {
        boolean z2;
        int i;
        int i2 = 0;
        if (!this.K.m3() && !this.O) {
            z2 = false;
        } else {
            z2 = true;
        }
        w22 w22Var = this.d;
        q12 q12Var = w22Var.B2;
        if (w22Var.w4 != z2) {
            w22Var.w4 = z2;
            if (w22Var.b2) {
                q12Var.animate().cancel();
                if (!z2) {
                    q12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = q12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = pl.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new g12(w22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    q12Var.setAlpha(f);
                    if (z2) {
                        f2 = pl.M(48.0f);
                    }
                    q12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    q12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !w22Var.S0 && w22Var.b2) {
            i2 = pl.M(62.0f);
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
        if (!this.K.m3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            w22 w22Var = this.d;
            if (!w22Var.S0 && w22Var.b2) {
                i = pl.M(62.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j92.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        ip9 ip9Var = this.L;
        if (ip9Var != null) {
            dp9 dp9Var = this.K;
            boolean s2 = dp9Var.s2();
            rn9 rn9Var = dp9Var.R3;
            if (rn9Var != null && !rn9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = ip9Var.r;
            ImageView imageView2 = ip9Var.n;
            imageView2.setEnabled(s2);
            float f2 = 0.35f;
            if (s2) {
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
    public final void v() {
        eb7 eb7Var = this.l0;
        if (eb7Var != null) {
            eb7Var.g();
            this.l0 = null;
        }
        c5c c5cVar = this.M;
        if (c5cVar != null) {
            c5cVar.a();
        }
        dp9 dp9Var = this.K;
        if (dp9Var != null) {
            dp9Var.x2();
        }
        s44 s44Var = this.N;
        if (s44Var != null) {
            s44Var.z();
        }
    }

    public final void v0() {
        boolean z;
        ip9 ip9Var = this.L;
        if (ip9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!kh7.s1(i).E4() && !nic.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            c02 sendButton = ip9Var.getSendButton();
            if (z) {
                dp9 dp9Var = this.K;
                if (iq9.d(dp9Var.t3, dp9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            ip9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean w() {
        dp9 dp9Var = this.K;
        if (dp9Var != null) {
            dp9Var.x2();
            return false;
        }
        return false;
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j92.w0():void");
    }

    public final void x0() {
        ip9 ip9Var = this.L;
        if (ip9Var == null) {
            return;
        }
        w22 w22Var = this.d;
        int i = w22Var.T.c;
        w22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - pl.M(44.0f)) / 2) + i) - pl.M(8.0f);
        ip9Var.setTopButtonsOffset(currentActionBarHeight);
        ip9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean y() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
