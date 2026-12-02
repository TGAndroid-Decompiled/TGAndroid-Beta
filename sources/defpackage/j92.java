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
public final class j92 extends k22 implements as7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int J;
    public final yn9 K;
    public final do9 L;
    public o3c M;
    public r44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public nl9 R;
    public int S;
    public cy5 T;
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
    public ta7 l0;
    public final z82 m0;

    public j92(int i, w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        f92 f92Var = new f92(this);
        this.V = -1;
        this.e0 = new z82(this, (byte) 3);
        this.f0 = true;
        this.m0 = new z82(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        yn9 yn9Var = new yn9(context, i, stbVar, new n17(this, stbVar, (byte) 14));
        this.K = yn9Var;
        yn9Var.setAdaptiveLinkDialogs(false);
        yn9Var.setAllowTapAboveContent(false);
        addView(yn9Var, tye.e(-1, -1, 119));
        addView(yn9Var.getOverlayView(), tye.e(-1, -1, 119));
        a(yn9Var);
        yn9Var.I4();
        lm9 lm9Var = yn9Var.R3;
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
        do9 do9Var = new do9(context, f92Var);
        this.L = do9Var;
        do9Var.setBackVisible(false);
        do9Var.setTopGradientVisible(false);
        v0();
        addView(do9Var, tye.e(-1, -1, 119));
        do9Var.setClipChildren(false);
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
            SharedPreferences d1 = zg7.d1();
            if (w22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            R = d1.getInt(str, ol.M(200.0f));
        }
        if (R <= 0) {
            R = ol.M(200.0f);
        }
        return R + w22Var.T.e;
    }

    public static void o0(Context context, final String str, final qic qicVar, stb stbVar) {
        String str2;
        ky0 h = dn9.h(1, stbVar, context, true);
        LinearLayout j = dn9.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        int M = ol.M(8.0f);
        int i = xtb.G6;
        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.05f, xtb.v0(i, stbVar)));
        rub K = vub.K(0.05f, i);
        imageView.setBackground(b0);
        vub.j(imageView, b0, K, null, stbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, tye.t(-1, -2, 49, 12, 2, 12, 0));
        a61 i2 = utb.i(24, stbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        ko0 ko0Var = new ko0(strArr, horizontalScrollView, i2, zArr2, new c(strArr, (byte) 29), imageView, stbVar, new int[]{6}, (byte) 2);
        final bw3 bw3Var = new bw3(context, pf6.M0(2131753993, null), true, false, -1, stbVar);
        aw3 aw3Var = bw3Var.d;
        aw3Var.setImeOptions(6);
        aw3Var.setMaxLines(5);
        int M2 = ol.M(24.0f);
        int i3 = xtb.d6;
        ShapeDrawable b02 = xtb.b0(M2, xtb.v0(i3, stbVar));
        rub M3 = vub.M(i3);
        bw3Var.setBackground(b02);
        vub.j(bw3Var, b02, M3, null, stbVar);
        bw3Var.setText(strArr[0]);
        aw3Var.addTextChangedListener(new pz(strArr, ko0Var, false, (byte) 3));
        j.addView(bw3Var, tye.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(pf6.M0(2131751311, null));
        j.addView(i2, tye.t(-1, 48, 55, 12, 12, 12, 12));
        ko0Var.run();
        h.N = j;
        h.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                aw3 aw3Var2 = bw3.this.d;
                aw3Var2.clearFocus();
                ol.u1(aw3Var2);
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
        h.show();
        int i4 = xtb.a7;
        h.p0(i4);
        h.I(i4);
        i2.setOnClickListener(new uh(i2, zArr, qicVar, strArr, h, (byte) 6));
        ol.e3(new x82(bw3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        yn9 yn9Var = this.K;
        if (yn9Var.getTranslationY() != f2) {
            yn9Var.setTranslationY(f2);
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
        w22 w22Var = this.d;
        int i = w22Var.b0;
        if (i < 0) {
            i = w22Var.T.g;
        }
        this.k0 = Math.max(0, i - w22Var.T.e) - w22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        yn9 yn9Var = this.K;
        if (i2 >= 0 && !this.a0) {
            translationY = i2;
        } else {
            translationY = g0 + yn9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (yn9Var.getChildCount() > 0) {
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
            yn9Var.removeCallbacks(z82Var);
            yn9Var.postOnAnimation(z82Var);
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
        cy5 cy5Var;
        boolean z = this.h0;
        w22 w22Var = this.d;
        boolean x0 = w22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (cy5Var = this.T) != null) {
            cy5Var.v();
            this.T = null;
        }
        if (!this.h0 && this.Q <= ol.M(20.0f)) {
            if (w22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - ol.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            w22Var.J = true;
        } else {
            M = ol.M(52.0f);
            w22Var.J = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + w22Var.T.c + M;
        yn9 yn9Var = this.K;
        if (!yn9Var.n3() && !this.O && w22Var.b2) {
            i3 = ol.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.h0 && this.Q <= 0) {
            i4 = w22Var.T.e;
        } else {
            i4 = 0;
        }
        int w = dn9.w(110.0f, i4, i3) + this.Q;
        if (yn9Var.getPaddingTop() != currentActionBarHeight || yn9Var.getPaddingBottom() != w) {
            this.j0 = true;
            yn9Var.x1(0, currentActionBarHeight, 0, w);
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
        t87 t87Var;
        qv1 qv1Var;
        naa naaVar;
        long j2;
        t87 t87Var2;
        ns1 ns1Var;
        zz1 zz1Var;
        ns1 ns1Var2;
        int i3 = this.J;
        boolean C4 = zg7.s1(i3).C4();
        yn9 yn9Var = this.K;
        if (!C4 && !ygc.h(i3).p() && ep9.d(yn9Var.t3, yn9Var.u3)) {
            hm9.r0(this.c, getContext(), new b92(yn9Var, (byte) 0), new z82(this, (byte) 2));
            return false;
        }
        if (yn9Var.n3() && !yn9Var.p3()) {
            if (!yn9Var.P3()) {
                do9 do9Var = this.L;
                if (do9Var != null) {
                    do9Var.setSendEnabled(yn9Var.P3());
                    return false;
                }
            } else {
                boolean C42 = zg7.s1(i3).C4();
                w22 w22Var = this.d;
                if (!C42) {
                    e eVar = w22Var.k1;
                    if ((eVar instanceof bw1) && (ns1Var2 = ((bw1) eVar).a0) != null) {
                        ns1Var2.D1(ep9.g(yn9Var.t3), z, i, i2);
                        w22Var.W(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = yn9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = yn9Var.E2();
                        ArrayList B2 = yn9Var.B2();
                        ArrayList a = dp9.a(i3, c3);
                        e eVar2 = w22Var.k1;
                        if (eVar2 instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar2;
                            t87 t87Var3 = bw1Var.F5;
                            t87 t87Var4 = bw1Var.m4;
                            qv1 qv1Var2 = bw1Var.D5;
                            long j7 = bw1Var.j7();
                            naaVar = bw1Var.X6();
                            t87Var = t87Var4;
                            qv1Var = qv1Var2;
                            j2 = j7;
                            t87Var2 = t87Var3;
                        } else {
                            t87Var = null;
                            qv1Var = null;
                            naaVar = null;
                            j2 = 0;
                            t87Var2 = null;
                        }
                        dda.Q(k5.a(w22Var.N2), c3, E2, B2, a, w22Var.k0(), t87Var2, t87Var, qv1Var, z, i, i2, naaVar, j, j2, 0L);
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

    public final void d0(cy5 cy5Var, jl0 jl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, cy5 cy5Var2) {
        boolean z;
        if (jl0Var != null && jl0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        cy5Var.i(z, i, null, str, new cp1(this, jl0Var, pageBlock, cy5Var2, (byte) 7));
        cy5Var.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        cy5Var.B().a.setTextSize(1, i2);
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
        yn9 yn9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof bw1) && yn9Var.t2() && l0()) {
                wt2.v(null, 2131745717, new b41(this.L, this.c), 2131623990, 36);
                return true;
            }
        } else if (!yn9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        r44 r44Var;
        yn9 yn9Var = this.K;
        mn9 mn9Var = yn9Var.v3;
        ksb ksbVar = yn9Var.w3;
        if (!mn9Var.w() || !ksbVar.onTouchEvent(motionEvent)) {
            if (this.P && (r44Var = this.N) != null) {
                height = (int) r44Var.getY();
            } else {
                height = getHeight() - this.Q;
            }
            int M = (height - ol.M(60.0f)) - this.g0;
            if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > ol.M(60.0f) && motionEvent.getY() < M)) && ksbVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && yn9Var.l3(motionEvent)) {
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
        yn9 yn9Var = this.K;
        if (yn9Var == null || !yn9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = pf6.M0(2131753978, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131753979, null);
        alertDialog$Builder.g(pf6.M0(2131751555, null), new md(this) {
            public final j92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(pd pdVar2, int i) {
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
        alertDialog$Builder.j(pf6.M0(2131745661, null), new md(this) {
            public final j92 b;

            {
                this.b = this;
            }

            @Override
            public final void n(pd pdVar2, int i) {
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
        yn9 yn9Var = this.K;
        if (yn9Var.getChildCount() <= 0) {
            return yn9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < yn9Var.getChildCount(); i2++) {
            View childAt = yn9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return yn9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        yn9 yn9Var = this.K;
        if (yn9Var.getChildCount() <= 0) {
            int paddingTop = yn9Var.getPaddingTop();
            this.U = paddingTop;
            yn9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < yn9Var.getChildCount(); i2++) {
            View childAt = yn9Var.getChildAt(i2);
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
        if (!z2 && yn9Var.getTranslationY() == 0.0f && !w22Var.k() && !w22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) yn9Var.getTranslationY());
        yn9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - w22Var.T.c;
        int M = ol.M(7.0f);
        if (i3 < ol.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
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

    public zrb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            r44 r44Var = this.N;
            if (r44Var != null) {
                r44Var.r(false);
                if (!z) {
                    this.N.y();
                }
            }
        }
        this.R = null;
        r44 r44Var2 = this.N;
        if (r44Var2 != null) {
            r44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        do9 do9Var = this.L;
        if (do9Var != null) {
            do9Var.setEmojiOpened(false);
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
        yn9 yn9Var = this.K;
        arrayList.add(yn9Var);
        arrayList.add(yn9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.P) {
            i = ol.M(245.0f);
        } else {
            i = this.Q;
        }
        r44 r44Var = this.N;
        float f4 = 0.0f;
        if (r44Var != null) {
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
            r44Var.setTranslationY(f2);
        }
        do9 do9Var = this.L;
        if (do9Var != null) {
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
            do9Var.getBottomContainer().animate().cancel();
            do9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.P) {
                f4 -= this.k0;
            }
            do9Var.setBottomGradientTranslationY(-f4);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = do9Var.getBottomInnerContainer().animate();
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
            yn9 yn9Var = this.K;
            if (!yn9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = yn9Var.l2();
            hw6.d0(k5.a(this.J).a).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var != null) {
                ns1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final nl9 m0() {
        yn9 yn9Var = this.K;
        nl9 focusedEditTextOrNull = yn9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.R = focusedEditTextOrNull;
            this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        nl9 nl9Var = this.R;
        if (nl9Var != null) {
            return nl9Var;
        }
        return yn9Var.S2();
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
        ofFloat.addUpdateListener(new gt1(this, (byte) 7));
        ofFloat.addListener(new z81(this, (byte) 21));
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
        yn9 yn9Var = this.K;
        if (z) {
            nl9 S2 = yn9Var.S2();
            if (S2 != null) {
                S2.P();
                w22Var.v(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            r44 r44Var = new r44(w22Var.k1, true, false, false, getContext(), true, null, w22Var.y2, true, this.c, false, false);
            this.N = r44Var;
            r44Var.setVisibility(8);
            r44 r44Var2 = this.N;
            r44Var2.x2 = false;
            r44Var2.setBottomInset(w22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new i92(this));
            addView(this.N, tye.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        nl9 S22 = yn9Var.S2();
        if (S22 != null) {
            w22Var.j(S22);
        }
        do9 do9Var = this.L;
        if (do9Var != null) {
            do9Var.setEmojiOpened(true);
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
                r44 r44Var = this.N;
                if (r44Var != null) {
                    r44Var.r(false);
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
                        f2 = ol.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new g12(w22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    q12Var.setAlpha(f);
                    if (z2) {
                        f2 = ol.M(48.0f);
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
            i2 = ol.M(62.0f);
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
            w22 w22Var = this.d;
            if (!w22Var.S0 && w22Var.b2) {
                i = ol.M(62.0f);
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
        do9 do9Var = this.L;
        if (do9Var != null) {
            yn9 yn9Var = this.K;
            boolean t2 = yn9Var.t2();
            lm9 lm9Var = yn9Var.R3;
            if (lm9Var != null && !lm9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = do9Var.r;
            ImageView imageView2 = do9Var.n;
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
        ta7 ta7Var = this.l0;
        if (ta7Var != null) {
            ta7Var.g();
            this.l0 = null;
        }
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
        }
        yn9 yn9Var = this.K;
        if (yn9Var != null) {
            yn9Var.y2();
        }
        r44 r44Var = this.N;
        if (r44Var != null) {
            r44Var.z();
        }
    }

    public final void v0() {
        boolean z;
        do9 do9Var = this.L;
        if (do9Var != null) {
            int i = this.J;
            boolean z2 = false;
            if (!zg7.s1(i).C4() && !ygc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            c02 sendButton = do9Var.getSendButton();
            if (z) {
                yn9 yn9Var = this.K;
                if (ep9.d(yn9Var.t3, yn9Var.u3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            do9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean w() {
        yn9 yn9Var = this.K;
        if (yn9Var != null) {
            yn9Var.y2();
            return false;
        }
        return false;
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j92.w0():void");
    }

    public final void x0() {
        do9 do9Var = this.L;
        if (do9Var == null) {
            return;
        }
        w22 w22Var = this.d;
        int i = w22Var.T.c;
        w22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - ol.M(44.0f)) / 2) + i) - ol.M(8.0f);
        do9Var.setTopButtonsOffset(currentActionBarHeight);
        do9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean y() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
