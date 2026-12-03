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
public final class k92 extends l22 implements as7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final xn9 K;
    public final co9 L;
    public o3c M;
    public s44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public nl9 R;
    public int S;
    public dy5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final a92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public ua7 l0;
    public final a92 m0;

    public k92(int i, x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        g92 g92Var = new g92(this);
        this.V = -1;
        this.e0 = new a92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new a92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        xn9 xn9Var = new xn9(context, i, stbVar, new o17(this, stbVar, (byte) 14));
        this.K = xn9Var;
        xn9Var.setAdaptiveLinkDialogs(false);
        xn9Var.setAllowTapAboveContent(false);
        addView(xn9Var, sye.e(-1, -1, 119));
        addView(xn9Var.getOverlayView(), sye.e(-1, -1, 119));
        a(xn9Var);
        xn9Var.I4();
        lm9 lm9Var = xn9Var.R3;
        if (lm9Var != null) {
            lm9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        co9 co9Var = new co9(context, g92Var);
        this.L = co9Var;
        co9Var.setBackVisible(false);
        co9Var.setTopGradientVisible(false);
        v0();
        addView(co9Var, sye.e(-1, -1, 119));
        co9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, (byte) 0));
    }

    public static void c0(k92 k92Var) {
        k92Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        x22 x22Var = this.d;
        int R = x22Var.y2.R();
        if (R <= 0) {
            SharedPreferences d1 = ah7.d1();
            if (x22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            R = d1.getInt(str, pl.M(200.0f));
        }
        if (R <= 0) {
            R = pl.M(200.0f);
        }
        return R + x22Var.T.e;
    }

    public static void o0(Context context, final String str, final qic qicVar, stb stbVar) {
        String str2;
        ly0 g = ep9.g(1, stbVar, context, true);
        LinearLayout i = ep9.i(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        int M = pl.M(8.0f);
        int i2 = wtb.G6;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.05f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.05f, i2);
        imageView.setBackground(b0);
        uub.j(imageView, b0, K, null, stbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, sye.t(-1, -2, 49, 12, 2, 12, 0));
        b61 i3 = zzb.i(24, stbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lo0 lo0Var = new lo0(strArr, horizontalScrollView, i3, zArr2, new c(strArr, (byte) 29), imageView, stbVar, new int[]{6}, (byte) 2);
        final cw3 cw3Var = new cw3(context, qf6.M0(2131753993, null), true, false, -1, stbVar);
        bw3 bw3Var = cw3Var.d;
        bw3Var.setImeOptions(6);
        bw3Var.setMaxLines(5);
        int M2 = pl.M(24.0f);
        int i4 = wtb.d6;
        ShapeDrawable b02 = wtb.b0(M2, wtb.v0(i4, stbVar));
        qub M3 = uub.M(i4);
        cw3Var.setBackground(b02);
        uub.j(cw3Var, b02, M3, null, stbVar);
        cw3Var.setText(strArr[0]);
        bw3Var.addTextChangedListener(new qz(strArr, lo0Var, false, (byte) 3));
        i.addView(cw3Var, sye.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(qf6.M0(2131751311, null));
        i.addView(i3, sye.t(-1, 48, 55, 12, 12, 12, 12));
        lo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                bw3 bw3Var2 = cw3.this.d;
                bw3Var2.clearFocus();
                pl.v1(bw3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        qicVar.a(strArr2[0]);
                    }
                }
            }
        };
        g.show();
        int i5 = wtb.a7;
        g.p0(i5);
        g.I(i5);
        i3.setOnClickListener(new vh(i3, zArr, qicVar, strArr, g, (byte) 6));
        pl.f3(new y82(cw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        xn9 xn9Var = this.K;
        if (xn9Var.getTranslationY() != f2) {
            xn9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override
    public final void A() {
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
    public final void B() {
        this.V = -1;
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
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
        x22 x22Var = this.d;
        int i = x22Var.b0;
        if (i < 0) {
            i = x22Var.T.g;
        }
        this.k0 = Math.max(0, i - x22Var.T.e) - x22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        xn9 xn9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + xn9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (xn9Var.getChildCount() > 0) {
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
            a92 a92Var = this.e0;
            xn9Var.removeCallbacks(a92Var);
            xn9Var.postOnAnimation(a92Var);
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
        dy5 dy5Var;
        boolean z = this.h0;
        x22 x22Var = this.d;
        boolean x0 = x22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (dy5Var = this.T) != null) {
            dy5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= pl.M(20.0f)) {
            if (x22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - pl.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            x22Var.J = true;
        } else {
            M = pl.M(52.0f);
            x22Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + x22Var.T.c + M;
        xn9 xn9Var = this.K;
        if (!xn9Var.n3() && !this.O && x22Var.b2) {
            i3 = pl.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = x22Var.T.e;
        } else {
            i4 = 0;
        }
        int v = ep9.v(110.0f, i4, i3) + this.Q;
        if (xn9Var.getPaddingTop() != currentActionBarHeight || xn9Var.getPaddingBottom() != v) {
            this.j0 = true;
            xn9Var.x1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.V = -1;
    }

    @Override
    public final void T(l22 l22Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        r0(false);
        post(new a92(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        u87 u87Var;
        rv1 rv1Var;
        naa naaVar;
        long j2;
        u87 u87Var2;
        os1 os1Var;
        a02 a02Var;
        os1 os1Var2;
        int i3 = this.J;
        boolean E4 = ah7.s1(i3).E4();
        xn9 xn9Var = this.K;
        if (!E4 && !ygc.h(i3).p() && dp9.d(xn9Var.t3, xn9Var.u3)) {
            hm9.r0(this.c, getContext(), new c92(xn9Var, (byte) 0), new a92(this, (byte) 2));
            return false;
        }
        if (xn9Var.n3() && !xn9Var.p3()) {
            if (!xn9Var.P3()) {
                co9 co9Var = this.L;
                if (co9Var != null) {
                    co9Var.setSendEnabled(xn9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = ah7.s1(i3).E4();
                x22 x22Var = this.d;
                if (!E42) {
                    e eVar = x22Var.k1;
                    if ((eVar instanceof cw1) && (os1Var2 = ((cw1) eVar).a0) != null) {
                        os1Var2.C1(dp9.g(xn9Var.t3), z, i, i2);
                        x22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = xn9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = xn9Var.E2();
                        ArrayList B2 = xn9Var.B2();
                        ArrayList a = cp9.a(i3, c3);
                        e eVar2 = x22Var.k1;
                        if (eVar2 instanceof cw1) {
                            cw1 cw1Var = (cw1) eVar2;
                            u87 u87Var3 = cw1Var.F5;
                            u87 u87Var4 = cw1Var.m4;
                            rv1 rv1Var2 = cw1Var.D5;
                            long j7 = cw1Var.j7();
                            naaVar = cw1Var.X6();
                            u87Var = u87Var4;
                            rv1Var = rv1Var2;
                            j2 = j7;
                            u87Var2 = u87Var3;
                        } else {
                            u87Var = null;
                            rv1Var = null;
                            naaVar = null;
                            j2 = 0;
                            u87Var2 = null;
                        }
                        dda.Q(k5.a(x22Var.N2), c3, E2, B2, a, x22Var.k0(), u87Var2, u87Var, rv1Var, z, i, i2, naaVar, j, j2, 0L);
                        e eVar3 = x22Var.k1;
                        if ((eVar3 instanceof cw1) && (os1Var = ((cw1) eVar3).a0) != null && (a02Var = os1Var.O3) != null) {
                            a02Var.w(null, z, i, i2, 0L);
                        }
                        x22Var.W(true);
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

    public final void d0(dy5 dy5Var, kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, dy5 dy5Var2) {
        boolean z;
        if (kl0Var != null && kl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        dy5Var.i(z, i, null, str, new ep1(this, kl0Var, pageBlock, dy5Var2, (byte) 7));
        dy5Var.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        dy5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        xn9 xn9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof cw1) && xn9Var.t2() && l0()) {
                zt2.v(null, 2131745715, new c41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!xn9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        s44 s44Var;
        xn9 xn9Var = this.K;
        ln9 ln9Var = xn9Var.v3;
        ksb ksbVar = xn9Var.w3;
        if (!ln9Var.w() || !ksbVar.onTouchEvent(motionEvent)) {
            if (this.P && (s44Var = this.N) != null) {
                height = (int) s44Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - pl.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > pl.M(60.0f) && motionEvent.getY() < M)) && ksbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && xn9Var.l3(motionEvent)) {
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
        xn9 xn9Var = this.K;
        if (xn9Var == null || !xn9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qf6.M0(2131753978, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131753979, null);
        alertDialog$Builder.g(qf6.M0(2131751555, null), new nd(this) {
            public final k92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                k92 k92Var = this.b;
                switch (b) {
                    case 0:
                        k92Var.l0();
                        k92Var.d.dismiss();
                        return;
                    default:
                        k92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(qf6.M0(2131745659, null), new nd(this) {
            public final k92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                k92 k92Var = this.b;
                switch (b) {
                    case 0:
                        k92Var.l0();
                        k92Var.d.dismiss();
                        return;
                    default:
                        k92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        xn9 xn9Var = this.K;
        if (xn9Var.getChildCount() <= 0) {
            return xn9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xn9Var.getChildCount(); i2++) {
            View childAt = xn9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return xn9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        xn9 xn9Var = this.K;
        if (xn9Var.getChildCount() <= 0) {
            int paddingTop = xn9Var.getPaddingTop();
            this.U = paddingTop;
            xn9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xn9Var.getChildCount(); i2++) {
            View childAt = xn9Var.getChildAt(i2);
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
        x22 x22Var = this.d;
        if (!z2 && xn9Var.getTranslationY() == 0.0f && !x22Var.k() && !x22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) xn9Var.getTranslationY());
        xn9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - x22Var.T.c;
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
        x22 x22Var = this.d;
        x22Var.getClass();
        return (paddingTop - x22Var.T.c) - a.getCurrentActionBarHeight();
    }

    public zrb getTextSelectionHelper() {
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
        co9 co9Var = this.L;
        if (co9Var != null) {
            co9Var.setEmojiOpened(false);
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
        xn9 xn9Var = this.K;
        arrayList.add(xn9Var);
        arrayList.add(xn9Var.getOverlayView());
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
        co9 co9Var = this.L;
        if (co9Var != null) {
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
            co9Var.getBottomContainer().animate().cancel();
            co9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            co9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = co9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(k63.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        x22 x22Var = this.d;
        if (x22Var.k1 == null) {
            return;
        }
        x22 x22Var2 = new x22(getContext(), x22Var.k1, false, false, true, this.c);
        x22Var2.d3 = new h92(this, x22Var2);
        x22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        x22Var2.X0(1, true);
        x22Var2.a0(i);
        x22Var2.v4 = new b92(this, x22Var2);
        x22Var2.Z0 = new b92(this, x22Var2);
        x22Var2.Y0 = new i92(this, x22Var2);
        x22Var2.v0();
        if (i2 != 0) {
            x22Var2.I0(i2);
        }
        x22Var2.u(true, false);
        x22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (eVar instanceof cw1) {
            cw1 cw1Var = (cw1) eVar;
            xn9 xn9Var = this.K;
            if (!xn9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = xn9Var.l2();
            iw6.d0(k5.a(this.J).a).U1(cw1Var.a(), cw1Var.N5(cw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            os1 os1Var = cw1Var.a0;
            if (os1Var != null) {
                os1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final nl9 m0() {
        xn9 xn9Var = this.K;
        nl9 focusedEditTextOrNull = xn9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        nl9 nl9Var = this.R;
        if (nl9Var != null) {
            return nl9Var;
        }
        return xn9Var.S2();
    }

    public final int n0(nl9 nl9Var) {
        if (nl9Var == this.R && this.K.getFocusedEditTextOrNull() != nl9Var) {
            return Math.min(this.S, nl9Var.length());
        }
        return Math.max(0, nl9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.J).b(this, es7.i5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.J).n(this, es7.i5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ht1(this, (byte) 7));
        ofFloat.addListener(new a91(this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        x22 x22Var = this.d;
        xn9 xn9Var = this.K;
        if (z) {
            nl9 S2 = xn9Var.S2();
            if (S2 != null) {
                S2.P();
                x22Var.v(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            s44 s44Var = new s44(x22Var.k1, true, false, false, getContext(), true, null, x22Var.y2, true, this.c, false, false);
            this.N = s44Var;
            s44Var.setVisibility(8);
            s44 s44Var2 = this.N;
            s44Var2.x2 = false;
            s44Var2.setBottomInset(x22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new j92(this));
            addView(this.N, sye.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        nl9 S22 = xn9Var.S2();
        if (S22 != null) {
            x22Var.j(S22);
        }
        co9 co9Var = this.L;
        if (co9Var != null) {
            co9Var.setEmojiOpened(true);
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
        x22 x22Var = this.d;
        r12 r12Var = x22Var.B2;
        if (x22Var.w4 != z2) {
            x22Var.w4 = z2;
            if (x22Var.b2) {
                r12Var.animate().cancel();
                if (!z2) {
                    r12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = r12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = pl.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new h12(x22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    r12Var.setAlpha(f);
                    if (z2) {
                        f2 = pl.M(48.0f);
                    }
                    r12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    r12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !x22Var.S0 && x22Var.b2) {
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
        if (!this.K.n3() && !this.O) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            x22 x22Var = this.d;
            if (!x22Var.S0 && x22Var.b2) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k92.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        co9 co9Var = this.L;
        if (co9Var != null) {
            xn9 xn9Var = this.K;
            boolean t2 = xn9Var.t2();
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null && !lm9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = co9Var.r;
            ImageView imageView2 = co9Var.n;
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

    @Override
    public final void v() {
        ua7 ua7Var = this.l0;
        if (ua7Var != null) {
            ua7Var.g();
            this.l0 = null;
        }
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
        }
        xn9 xn9Var = this.K;
        if (xn9Var != null) {
            xn9Var.y2();
        }
        s44 s44Var = this.N;
        if (s44Var != null) {
            s44Var.z();
        }
    }

    public final void v0() {
        boolean z;
        co9 co9Var = this.L;
        if (co9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!ah7.s1(i).E4() && !ygc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            d02 sendButton = co9Var.getSendButton();
            if (z) {
                xn9 xn9Var = this.K;
                if (dp9.d(xn9Var.t3, xn9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            co9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean w() {
        xn9 xn9Var = this.K;
        if (xn9Var != null) {
            xn9Var.y2();
            return false;
        }
        return false;
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k92.w0():void");
    }

    public final void x0() {
        co9 co9Var = this.L;
        if (co9Var == null) {
            return;
        }
        x22 x22Var = this.d;
        int i = x22Var.T.c;
        x22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - pl.M(44.0f)) / 2) + i) - pl.M(8.0f);
        co9Var.setTopButtonsOffset(currentActionBarHeight);
        co9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean y() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
