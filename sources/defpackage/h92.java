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
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h92 extends j22 implements uv7 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final mq9 N;
    public final rq9 O;
    public rse P;
    public t54 Q;
    public boolean R;
    public boolean S;
    public int T;
    public do9 U;
    public int V;
    public g16 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final z82 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public vc7 o0;
    public final z82 p0;

    public h92(int i, v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        pp6 pp6Var = new pp6(this, (byte) 21);
        this.b0 = -1;
        this.h0 = new z82(this, (byte) 3);
        this.i0 = true;
        this.p0 = new z82(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        mq9 mq9Var = new mq9(context, i, wieVar, new fj2(this, wieVar, false, (byte) 16));
        this.N = mq9Var;
        mq9Var.setAdaptiveLinkDialogs(false);
        mq9Var.setAllowTapAboveContent(false);
        addView(mq9Var, nqh.e(-1, -1, 119));
        addView(mq9Var.getOverlayView(), nqh.e(-1, -1, 119));
        a(mq9Var);
        mq9Var.K4();
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        rq9 rq9Var = new rq9(context, pp6Var);
        this.O = rq9Var;
        rq9Var.setBackVisible(false);
        rq9Var.setTopGradientVisible(false);
        w0();
        addView(rq9Var, nqh.e(-1, -1, 119));
        rq9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, (byte) 0));
    }

    private int getEmojiPanelHeight() {
        String str;
        v22 v22Var = this.d;
        int J = v22Var.B2.J();
        if (J <= 0) {
            SharedPreferences f1 = gj7.f1();
            if (v22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = f1.getInt(str, nm.M(200.0f));
        }
        if (J <= 0) {
            J = nm.M(200.0f);
        }
        return J + v22Var.W.e;
    }

    public static void p0(Context context, final String str, final d8f d8fVar, wie wieVar) {
        String str2;
        dz0 h = g59.h(1, wieVar, context, true);
        LinearLayout j = g59.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        int M = nm.M(8.0f);
        int i = aje.A6;
        ShapeDrawable Z = aje.Z(M, aje.q1(0.05f, aje.u0(i, wieVar)));
        yje K = cke.K(0.05f, i);
        imageView.setBackground(Z);
        cke.j(imageView, Z, K, null, wieVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, nqh.t(-1, -2, 49, 12, 2, 12, 0));
        v61 h2 = emb.h(24, wieVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lp0 lp0Var = new lp0((Object) strArr, (Object) horizontalScrollView, (Object) h2, (Serializable) zArr2, (Object) new d(strArr, (byte) 29), (Object) imageView, (Object) wieVar, (Object) new int[]{6}, (byte) 2);
        final px3 px3Var = new px3(context, ki6.M0(2131753961, null), true, false, -1, wieVar);
        ox3 ox3Var = px3Var.d;
        ox3Var.setImeOptions(6);
        ox3Var.setMaxLines(5);
        int M2 = nm.M(24.0f);
        int i2 = aje.X5;
        ShapeDrawable Z2 = aje.Z(M2, aje.u0(i2, wieVar));
        yje M3 = cke.M(i2);
        px3Var.setBackground(Z2);
        cke.j(px3Var, Z2, M3, null, wieVar);
        px3Var.setText(strArr[0]);
        ox3Var.addTextChangedListener(new q00(strArr, lp0Var, false, (byte) 3));
        j.addView(px3Var, nqh.t(-1, -2, 55, 12, 8, 12, 0));
        h2.setText(ki6.M0(2131751277, null));
        j.addView(h2, nqh.t(-1, 48, 55, 12, 12, 12, 12));
        lp0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                ox3 ox3Var2 = px3.this.d;
                ox3Var2.clearFocus();
                nm.x1(ox3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        d8fVar.a(strArr2[0]);
                    }
                }
            }
        };
        h.show();
        int i3 = aje.U6;
        h.q0(i3);
        h.F(i3);
        h2.setOnClickListener(new yi(h2, zArr, d8fVar, strArr, h, (byte) 6));
        nm.i3(new x82(px3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        mq9 mq9Var = this.N;
        if (mq9Var.getTranslationY() != f2) {
            mq9Var.setTranslationY(f2);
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
        rse rseVar = this.P;
        if (rseVar != null) {
            rseVar.b();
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
    public final void H() {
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
    public final void I(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.k0 = z;
        v22 v22Var = this.d;
        int i = v22Var.e0;
        if (i < 0) {
            i = v22Var.W.g;
        }
        this.n0 = Math.max(0, i - v22Var.W.e) - v22Var.r3.a;
        int h0 = h0();
        int i2 = this.b0;
        mq9 mq9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = h0 + mq9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (mq9Var.getChildCount() > 0) {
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
            z82 z82Var = this.h0;
            mq9Var.removeCallbacks(z82Var);
            mq9Var.postOnAnimation(z82Var);
        }
        k0();
        if (z && this.R && !this.S) {
            i0(false);
        }
        y0();
    }

    @Override
    public final void M(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        g16 g16Var;
        boolean z = this.k0;
        v22 v22Var = this.d;
        boolean x0 = v22Var.x0();
        this.k0 = x0;
        if (!x0 && z && (g16Var = this.W) != null) {
            g16Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= nm.M(20.0f)) {
            if (v22Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - nm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            v22Var.M = true;
        } else {
            M = nm.M(52.0f);
            v22Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + v22Var.W.c + M;
        mq9 mq9Var = this.N;
        if (!mq9Var.p3() && !this.R && v22Var.e2) {
            i3 = nm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = v22Var.W.e;
        } else {
            i4 = 0;
        }
        int v = g59.v(110.0f, i4, i3) + this.T;
        if (mq9Var.getPaddingTop() != currentActionBarHeight || mq9Var.getPaddingBottom() != v) {
            this.m0 = true;
            mq9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        y0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(j22 j22Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        s0(false);
        post(new z82(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        xa7 xa7Var;
        pv1 pv1Var;
        fda fdaVar;
        long j2;
        xa7 xa7Var2;
        rs1 rs1Var;
        yz1 yz1Var;
        rs1 rs1Var2;
        int i3 = this.M;
        boolean K4 = gj7.w1(i3).K4();
        mq9 mq9Var = this.N;
        if (!K4 && !b6f.h(i3).p() && sr9.d(mq9Var.w3, mq9Var.x3)) {
            xo9.z0(this.c, getContext(), new b92(mq9Var, (byte) 0), new z82(this, (byte) 2));
            return false;
        }
        if (mq9Var.p3() && !mq9Var.r3()) {
            if (!mq9Var.R3()) {
                rq9 rq9Var = this.O;
                if (rq9Var != null) {
                    rq9Var.setSendEnabled(mq9Var.R3());
                    return false;
                }
            } else {
                boolean K42 = gj7.w1(i3).K4();
                v22 v22Var = this.d;
                if (!K42) {
                    e eVar = v22Var.n1;
                    if ((eVar instanceof yv1) && (rs1Var2 = ((yv1) eVar).e0) != null) {
                        rs1Var2.J1(sr9.g(mq9Var.w3), z, i, i2);
                        v22Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList e3 = mq9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = mq9Var.G2();
                        ArrayList D2 = mq9Var.D2();
                        ArrayList a = rr9.a(i3, e3);
                        e eVar2 = v22Var.n1;
                        if (eVar2 instanceof yv1) {
                            yv1 yv1Var = (yv1) eVar2;
                            xa7 xa7Var3 = yv1Var.K5;
                            xa7 xa7Var4 = yv1Var.q4;
                            pv1 pv1Var2 = yv1Var.I5;
                            long t7 = yv1Var.t7();
                            fdaVar = yv1Var.h7();
                            xa7Var = xa7Var4;
                            pv1Var = pv1Var2;
                            j2 = t7;
                            xa7Var2 = xa7Var3;
                        } else {
                            xa7Var = null;
                            pv1Var = null;
                            fdaVar = null;
                            j2 = 0;
                            xa7Var2 = null;
                        }
                        vfa.Q(j5.a(v22Var.Q2), e3, G2, D2, a, v22Var.k0(), xa7Var2, xa7Var, pv1Var, z, i, i2, fdaVar, j, j2, 0L);
                        e eVar3 = v22Var.n1;
                        if ((eVar3 instanceof yv1) && (rs1Var = ((yv1) eVar3).e0) != null && (yz1Var = rs1Var.R3) != null) {
                            yz1Var.o(null, z, i, i2, 0L);
                        }
                        v22Var.V(true);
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
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.o5) {
            w0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        mq9 mq9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof yv1) && mq9Var.v2() && m0()) {
                du2.v(null, 2131745564, new u41(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!mq9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        t54 t54Var;
        mq9 mq9Var = this.N;
        aq9 aq9Var = mq9Var.y3;
        nhe nheVar = mq9Var.z3;
        if (!aq9Var.w() || !nheVar.onTouchEvent(motionEvent)) {
            if (this.S && (t54Var = this.Q) != null) {
                height = (int) t54Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - nm.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                i0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > nm.M(60.0f) && motionEvent.getY() < M)) && nheVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && mq9Var.n3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(g16 g16Var, nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, g16 g16Var2) {
        boolean z;
        if (nm0Var != null && nm0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        g16Var.i(z, i, null, str, new mp1(this, nm0Var, pageBlock, g16Var2, (byte) 7));
        g16Var.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        g16Var.B().a.setTextSize(1, i2);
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
        mq9 mq9Var = this.N;
        if (mq9Var == null || !mq9Var.p3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = ki6.M0(2131753946, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131753947, null);
        alertDialog$Builder.g(ki6.M0(2131751521, null), new re(this) {
            public final h92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                h92 h92Var = this.b;
                switch (b) {
                    case 0:
                        h92Var.m0();
                        h92Var.d.dismiss();
                        return;
                    default:
                        h92Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(ki6.M0(2131745508, null), new re(this) {
            public final h92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(ze zeVar2, int i) {
                byte b = r2;
                h92 h92Var = this.b;
                switch (b) {
                    case 0:
                        h92Var.m0();
                        h92Var.d.dismiss();
                        return;
                    default:
                        h92Var.d.dismiss();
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
        mq9 mq9Var = this.N;
        if (mq9Var.getChildCount() <= 0) {
            int paddingTop = mq9Var.getPaddingTop();
            this.a0 = paddingTop;
            mq9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < mq9Var.getChildCount(); i2++) {
            View childAt = mq9Var.getChildAt(i2);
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
        v22 v22Var = this.d;
        if (!z2 && mq9Var.getTranslationY() == 0.0f && !v22Var.k() && !v22Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) mq9Var.getTranslationY());
        mq9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - v22Var.W.c;
        int M = nm.M(7.0f);
        if (i3 < nm.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        v22 v22Var = this.d;
        v22Var.getClass();
        return (paddingTop - v22Var.W.c) - a.getCurrentActionBarHeight();
    }

    public che getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final int h0() {
        mq9 mq9Var = this.N;
        if (mq9Var.getChildCount() <= 0) {
            return mq9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < mq9Var.getChildCount(); i2++) {
            View childAt = mq9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return mq9Var.getPaddingTop();
        }
        return i;
    }

    public final void i0(boolean z) {
        if (this.S) {
            this.S = false;
            t54 t54Var = this.Q;
            if (t54Var != null) {
                t54Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        t54 t54Var2 = this.Q;
        if (t54Var2 != null) {
            t54Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        rq9 rq9Var = this.O;
        if (rq9Var != null) {
            rq9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override
    public final void j(ArrayList arrayList) {
        mq9 mq9Var = this.N;
        arrayList.add(mq9Var);
        arrayList.add(mq9Var.getOverlayView());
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
            i = nm.M(245.0f);
        } else {
            i = this.T;
        }
        t54 t54Var = this.Q;
        float f4 = 0.0f;
        if (t54Var != null) {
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
            t54Var.setTranslationY(f2);
        }
        rq9 rq9Var = this.O;
        if (rq9Var != null) {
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
            rq9Var.getBottomContainer().animate().cancel();
            rq9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            rq9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = rq9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(h63.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        v22 v22Var = this.d;
        if (v22Var.n1 == null) {
            return;
        }
        v22 v22Var2 = new v22(getContext(), v22Var.n1, false, false, true, this.c);
        v22Var2.g3 = new v37(this, v22Var2, false, (byte) 15);
        v22Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        v22Var2.X0(1, true);
        v22Var2.Z(i);
        v22Var2.y4 = new a92(this, v22Var2);
        v22Var2.c1 = new a92(this, v22Var2);
        v22Var2.b1 = new f92(this, v22Var2);
        v22Var2.v0();
        if (i2 != 0) {
            v22Var2.I0(i2);
        }
        v22Var2.u(true, false);
        v22Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.n1;
        if (eVar instanceof yv1) {
            yv1 yv1Var = (yv1) eVar;
            mq9 mq9Var = this.N;
            if (!mq9Var.v2()) {
                return false;
            }
            ylc n2 = mq9Var.n2();
            sy6.e0(j5.a(this.M).a).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), "", null, null, null, null, 0L, false, false, n2);
            rs1 rs1Var = yv1Var.e0;
            if (rs1Var != null) {
                rs1Var.setRichDraftPreview(n2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final do9 n0() {
        mq9 mq9Var = this.N;
        do9 focusedEditTextOrNull = mq9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        do9 do9Var = this.U;
        if (do9Var != null) {
            return do9Var;
        }
        return mq9Var.U2();
    }

    public final int o0(do9 do9Var) {
        if (do9Var == this.U && this.N.getFocusedEditTextOrNull() != do9Var) {
            return Math.min(this.V, do9Var.length());
        }
        return Math.max(0, do9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.M).b(this, yv7.o5);
        w0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.M).n(this, yv7.o5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ht1(this, (byte) 8));
        ofFloat.addListener(new sz0(this, (byte) 23));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(h63.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    @Override
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.R;
        v22 v22Var = this.d;
        mq9 mq9Var = this.N;
        if (z) {
            do9 U2 = mq9Var.U2();
            if (U2 != null) {
                U2.P();
                v22Var.v(U2);
            }
            i0(true);
            return;
        }
        if (this.Q == null) {
            t54 t54Var = new t54(v22Var.n1, true, false, false, getContext(), true, null, v22Var.B2, true, this.c, false, false);
            this.Q = t54Var;
            t54Var.setVisibility(8);
            t54 t54Var2 = this.Q;
            t54Var2.z2 = false;
            t54Var2.setBottomInset(v22Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new g92(this));
            addView(this.Q, nqh.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        do9 U22 = mq9Var.U2();
        if (U22 != null) {
            v22Var.j(U22);
        }
        rq9 rq9Var = this.O;
        if (rq9Var != null) {
            rq9Var.setEmojiOpened(true);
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
                t54 t54Var = this.Q;
                if (t54Var != null) {
                    t54Var.r(false);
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
        v22 v22Var = this.d;
        s12 s12Var = v22Var.E2;
        if (v22Var.z4 != z2) {
            v22Var.z4 = z2;
            if (v22Var.e2) {
                s12Var.animate().cancel();
                if (!z2) {
                    s12Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = s12Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = nm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new i12(v22Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    s12Var.setAlpha(f);
                    if (z2) {
                        f2 = nm.M(48.0f);
                    }
                    s12Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    s12Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !v22Var.V0 && v22Var.e2) {
            i2 = nm.M(62.0f);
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
            v22 v22Var = this.d;
            if (!v22Var.V0 && v22Var.e2) {
                i = nm.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            k0();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h92.u0():void");
    }

    public final void v0() {
        boolean z;
        float f;
        rq9 rq9Var = this.O;
        if (rq9Var != null) {
            mq9 mq9Var = this.N;
            boolean v2 = mq9Var.v2();
            bp9 bp9Var = mq9Var.U3;
            if (bp9Var != null && !bp9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = rq9Var.r;
            ImageView imageView2 = rq9Var.n;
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
        vc7 vc7Var = this.o0;
        if (vc7Var != null) {
            vc7Var.g();
            this.o0 = null;
        }
        rse rseVar = this.P;
        if (rseVar != null) {
            rseVar.b();
        }
        mq9 mq9Var = this.N;
        if (mq9Var != null) {
            mq9Var.A2();
        }
        t54 t54Var = this.Q;
        if (t54Var != null) {
            t54Var.z();
        }
    }

    public final void w0() {
        boolean z;
        rq9 rq9Var = this.O;
        if (rq9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!gj7.w1(i).K4() && !b6f.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            e02 sendButton = rq9Var.getSendButton();
            if (z) {
                mq9 mq9Var = this.N;
                if (sr9.d(mq9Var.w3, mq9Var.x3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            rq9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final boolean x() {
        mq9 mq9Var = this.N;
        if (mq9Var != null) {
            mq9Var.A2();
            return false;
        }
        return false;
    }

    public final void x0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h92.x0():void");
    }

    public final void y0() {
        rq9 rq9Var = this.O;
        if (rq9Var == null) {
            return;
        }
        v22 v22Var = this.d;
        int i = v22Var.W.c;
        v22Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - nm.M(44.0f)) / 2) + i) - nm.M(8.0f);
        rq9Var.setTopButtonsOffset(currentActionBarHeight);
        rq9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }
}
