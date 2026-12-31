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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 extends g12 implements ss7 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final om9 N;
    public final tm9 O;
    public o4f P;
    public w34 Q;
    public boolean R;
    public boolean S;
    public int T;
    public gk9 U;
    public int V;
    public wx5 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final t72 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public w97 o0;
    public final t72 p0;

    public b82(int i, s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        jt2 jt2Var = new jt2(this, (byte) 22);
        this.b0 = -1;
        this.h0 = new t72(this, (byte) 3);
        this.i0 = true;
        this.p0 = new t72(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        om9 om9Var = new om9(context, i, wueVar, new uh2(this, wueVar, (byte) 16));
        this.N = om9Var;
        om9Var.setAdaptiveLinkDialogs(false);
        om9Var.setAllowTapAboveContent(false);
        addView(om9Var, g2i.e(-1, -1, 119));
        addView(om9Var.getOverlayView(), g2i.e(-1, -1, 119));
        a(om9Var);
        om9Var.K4();
        dl9 dl9Var = om9Var.U3;
        if (dl9Var != null) {
            dl9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        tm9 tm9Var = new tm9(context, jt2Var);
        this.O = tm9Var;
        tm9Var.setBackVisible(false);
        tm9Var.setTopGradientVisible(false);
        v0();
        addView(tm9Var, g2i.e(-1, -1, 119));
        tm9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new x72(this, (byte) 0));
    }

    private int getEmojiPanelHeight() {
        String str;
        s12 s12Var = this.d;
        int J = s12Var.B2.J();
        if (J <= 0) {
            SharedPreferences f1 = gg7.f1();
            if (s12Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = f1.getInt(str, pm.M(200.0f));
        }
        if (J <= 0) {
            J = pm.M(200.0f);
        }
        return J + s12Var.W.e;
    }

    public static void o0(Context context, final String str, final yjf yjfVar, wue wueVar) {
        String str2;
        sy0 g = dd8.g(1, wueVar, context, true);
        LinearLayout j = dd8.j(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        int M = pm.M(8.0f);
        int i = ave.A6;
        ShapeDrawable Z = ave.Z(M, ave.q1(0.05f, ave.u0(i, wueVar)));
        xve K = bwe.K(0.05f, i);
        imageView.setBackground(Z);
        bwe.j(imageView, Z, K, null, wueVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, g2i.t(-1, -2, 49, 12, 2, 12, 0));
        k61 i2 = loa.i(24, wueVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        ep0 ep0Var = new ep0((Object) strArr, (Object) horizontalScrollView, (Object) i2, (Serializable) zArr2, (Object) new d(strArr, (byte) 29), (Object) imageView, (Object) wueVar, (Object) new int[]{6}, (byte) 2);
        final zv3 zv3Var = new zv3(context, rf6.M0(2131753961, null), true, false, -1, wueVar);
        yv3 yv3Var = zv3Var.d;
        yv3Var.setImeOptions(6);
        yv3Var.setMaxLines(5);
        int M2 = pm.M(24.0f);
        int i3 = ave.X5;
        ShapeDrawable Z2 = ave.Z(M2, ave.u0(i3, wueVar));
        xve M3 = bwe.M(i3);
        zv3Var.setBackground(Z2);
        bwe.j(zv3Var, Z2, M3, null, wueVar);
        zv3Var.setText(strArr[0]);
        yv3Var.addTextChangedListener(new m00(strArr, ep0Var, false, (byte) 3));
        j.addView(zv3Var, g2i.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(rf6.M0(2131751277, null));
        j.addView(i2, g2i.t(-1, 48, 55, 12, 12, 12, 12));
        ep0Var.run();
        g.Q = j;
        g.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                yv3 yv3Var2 = zv3.this.d;
                yv3Var2.clearFocus();
                pm.x1(yv3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        yjfVar.a(strArr2[0]);
                    }
                }
            }
        };
        g.show();
        int i4 = ave.U6;
        g.p0(i4);
        g.F(i4);
        i2.setOnClickListener(new bj(i2, zArr, yjfVar, strArr, g, (byte) 6));
        pm.i3(new r72(zv3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        om9 om9Var = this.N;
        if (om9Var.getTranslationY() != f2) {
            om9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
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
        o4f o4fVar = this.P;
        if (o4fVar != null) {
            o4fVar.b();
        }
        if (this.R) {
            h0(false);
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
        e0(f);
        j0();
    }

    @Override
    public final void G() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                p0();
            } else {
                this.d0 = false;
                e0(1.0f);
            }
        }
        this.k0 = this.d.w0();
        j0();
        x0();
    }

    @Override
    public final void H(boolean z) {
        float translationY;
        float f;
        boolean z2;
        this.k0 = z;
        s12 s12Var = this.d;
        int i = s12Var.e0;
        if (i < 0) {
            i = s12Var.W.g;
        }
        this.n0 = Math.max(0, i - s12Var.W.e) - s12Var.r3.a;
        int g0 = g0();
        int i2 = this.b0;
        om9 om9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = g0 + om9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (om9Var.getChildCount() > 0) {
            f = translationY - g0;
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
        e0(f2);
        this.g0 = 0;
        if (this.d0) {
            t72 t72Var = this.h0;
            om9Var.removeCallbacks(t72Var);
            om9Var.postOnAnimation(t72Var);
        }
        j0();
        if (z && this.R && !this.S) {
            h0(false);
        }
        x0();
    }

    @Override
    public final void L(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        wx5 wx5Var;
        boolean z = this.k0;
        s12 s12Var = this.d;
        boolean w0 = s12Var.w0();
        this.k0 = w0;
        if (!w0 && z && (wx5Var = this.W) != null) {
            wx5Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= pm.M(20.0f)) {
            if (s12Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - pm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            s12Var.M = true;
        } else {
            M = pm.M(52.0f);
            s12Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + s12Var.W.c + M;
        om9 om9Var = this.N;
        if (!om9Var.p3() && !this.R && s12Var.e2) {
            i3 = pm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = s12Var.W.e;
        } else {
            i4 = 0;
        }
        int v = dd8.v(110.0f, i4, i3) + this.T;
        if (om9Var.getPaddingTop() != currentActionBarHeight || om9Var.getPaddingBottom() != v) {
            this.m0 = true;
            om9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(g12 g12Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        r0(false);
        post(new t72(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        z77 z77Var;
        nu1 nu1Var;
        v8a v8aVar;
        long j2;
        z77 z77Var2;
        xr1 xr1Var;
        vy1 vy1Var;
        xr1 xr1Var2;
        int i3 = this.M;
        boolean I4 = gg7.w1(i3).I4();
        om9 om9Var = this.N;
        if (!I4 && !zhf.h(i3).p() && tn9.d(om9Var.w3, om9Var.x3)) {
            zk9.y0(this.c, getContext(), new v72(om9Var, (byte) 0), new t72(this, (byte) 2));
            return false;
        }
        if (om9Var.p3() && !om9Var.r3()) {
            if (!om9Var.R3()) {
                tm9 tm9Var = this.O;
                if (tm9Var != null) {
                    tm9Var.setSendEnabled(om9Var.R3());
                    return false;
                }
            } else {
                boolean I42 = gg7.w1(i3).I4();
                s12 s12Var = this.d;
                if (!I42) {
                    e eVar = s12Var.n1;
                    if ((eVar instanceof wu1) && (xr1Var2 = ((wu1) eVar).e0) != null) {
                        xr1Var2.K1(tn9.g(om9Var.w3), z, i, i2);
                        s12Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList e3 = om9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = om9Var.G2();
                        ArrayList D2 = om9Var.D2();
                        ArrayList a = sn9.a(i3, e3);
                        e eVar2 = s12Var.n1;
                        if (eVar2 instanceof wu1) {
                            wu1 wu1Var = (wu1) eVar2;
                            z77 z77Var3 = wu1Var.K5;
                            z77 z77Var4 = wu1Var.q4;
                            nu1 nu1Var2 = wu1Var.I5;
                            long t7 = wu1Var.t7();
                            v8aVar = wu1Var.h7();
                            z77Var = z77Var4;
                            nu1Var = nu1Var2;
                            j2 = t7;
                            z77Var2 = z77Var3;
                        } else {
                            z77Var = null;
                            nu1Var = null;
                            v8aVar = null;
                            j2 = 0;
                            z77Var2 = null;
                        }
                        hba.Q(l5.a(s12Var.Q2), e3, G2, D2, a, s12Var.j0(), z77Var2, z77Var, nu1Var, z, i, i2, v8aVar, j, j2, 0L);
                        e eVar3 = s12Var.n1;
                        if ((eVar3 instanceof wu1) && (xr1Var = ((wu1) eVar3).e0) != null && (vy1Var = xr1Var.R3) != null) {
                            vy1Var.K(null, z, i, i2, 0L);
                        }
                        s12Var.V(true);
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

    public final void d0(wx5 wx5Var, hm0 hm0Var, wjc wjcVar, int i, String str, int i2, wx5 wx5Var2) {
        boolean z;
        if (hm0Var != null && hm0Var.b.getClass() == wjcVar.getClass()) {
            z = true;
        } else {
            z = false;
        }
        wx5Var.i(z, i, null, str, new wo1(this, hm0Var, wjcVar, wx5Var2, (byte) 7));
        wx5Var.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        wx5Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        om9 om9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof wu1) && om9Var.v2() && l0()) {
                os2.v(null, 2131745531, new j41(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!om9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        w34 w34Var;
        om9 om9Var = this.N;
        cm9 cm9Var = om9Var.y3;
        lte lteVar = om9Var.z3;
        if (!cm9Var.w() || !lteVar.onTouchEvent(motionEvent)) {
            if (this.S && (w34Var = this.Q) != null) {
                height = (int) w34Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - pm.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > pm.M(60.0f) && motionEvent.getY() < M)) && lteVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && om9Var.n3(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.f0 != null) {
            return;
        }
        if (!this.e0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        om9 om9Var = this.N;
        if (om9Var == null || !om9Var.p3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = rf6.M0(2131753946, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131753947, null);
        alertDialog$Builder.g(rf6.M0(2131751521, null), new te(this) {
            public final b82 b;

            {
                this.b = this;
            }

            @Override
            public final void q(bf bfVar2, int i) {
                byte b = r2;
                b82 b82Var = this.b;
                switch (b) {
                    case 0:
                        b82Var.l0();
                        b82Var.d.dismiss();
                        return;
                    default:
                        b82Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(rf6.M0(2131745475, null), new te(this) {
            public final b82 b;

            {
                this.b = this;
            }

            @Override
            public final void q(bf bfVar2, int i) {
                byte b = r2;
                b82 b82Var = this.b;
                switch (b) {
                    case 0:
                        b82Var.l0();
                        b82Var.d.dismiss();
                        return;
                    default:
                        b82Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        om9 om9Var = this.N;
        if (om9Var.getChildCount() <= 0) {
            return om9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < om9Var.getChildCount(); i2++) {
            View childAt = om9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return om9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        om9 om9Var = this.N;
        if (om9Var.getChildCount() <= 0) {
            int paddingTop = om9Var.getPaddingTop();
            this.a0 = paddingTop;
            om9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < om9Var.getChildCount(); i2++) {
            View childAt = om9Var.getChildAt(i2);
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
        s12 s12Var = this.d;
        if (!z2 && om9Var.getTranslationY() == 0.0f && !s12Var.k() && !s12Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) om9Var.getTranslationY());
        om9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - s12Var.W.c;
        int M = pm.M(7.0f);
        if (i3 < pm.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        s12 s12Var = this.d;
        s12Var.getClass();
        return (paddingTop - s12Var.W.c) - a.getCurrentActionBarHeight();
    }

    public ate getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.S) {
            this.S = false;
            w34 w34Var = this.Q;
            if (w34Var != null) {
                w34Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        w34 w34Var2 = this.Q;
        if (w34Var2 != null) {
            w34Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        tm9 tm9Var = this.O;
        if (tm9Var != null) {
            tm9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final void i0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        om9 om9Var = this.N;
        arrayList.add(om9Var);
        arrayList.add(om9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.S) {
            i = pm.M(245.0f);
        } else {
            i = this.T;
        }
        w34 w34Var = this.Q;
        float f4 = 0.0f;
        if (w34Var != null) {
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
            w34Var.setTranslationY(f2);
        }
        tm9 tm9Var = this.O;
        if (tm9Var != null) {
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
            tm9Var.getBottomContainer().animate().cancel();
            tm9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            tm9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = tm9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(t43.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        s12 s12Var = this.d;
        if (s12Var.n1 == null) {
            return;
        }
        s12 s12Var2 = new s12(getContext(), s12Var.n1, false, false, true, this.c);
        s12Var2.g3 = new e17(this, s12Var2, false, (byte) 16);
        s12Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        s12Var2.X0(1, true);
        s12Var2.Z(i);
        s12Var2.y4 = new u72(this, s12Var2);
        s12Var2.c1 = new u72(this, s12Var2);
        s12Var2.b1 = new z72(this, s12Var2, (byte) 0);
        s12Var2.u0();
        if (i2 != 0) {
            s12Var2.I0(i2);
        }
        s12Var2.u(true, false);
        s12Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.n1;
        if (eVar instanceof wu1) {
            wu1 wu1Var = (wu1) eVar;
            om9 om9Var = this.N;
            if (!om9Var.v2()) {
                return false;
            }
            trc n2 = om9Var.n2();
            cw6.e0(l5.a(this.M).a).W1(wu1Var.a(), wu1Var.U5(wu1Var.K5), "", null, null, null, null, 0L, false, false, n2);
            xr1 xr1Var = wu1Var.e0;
            if (xr1Var != null) {
                xr1Var.setRichDraftPreview(n2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final gk9 m0() {
        om9 om9Var = this.N;
        gk9 focusedEditTextOrNull = om9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        gk9 gk9Var = this.U;
        if (gk9Var != null) {
            return gk9Var;
        }
        return om9Var.U2();
    }

    public final int n0(gk9 gk9Var) {
        if (gk9Var == this.U && this.N.getFocusedEditTextOrNull() != gk9Var) {
            return Math.min(this.V, gk9Var.length());
        }
        return Math.max(0, gk9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.M).b(this, ws7.o5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.M).n(this, ws7.o5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ls1(this, (byte) 8));
        ofFloat.addListener(new hz0(this, (byte) 23));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(t43.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.R;
        s12 s12Var = this.d;
        om9 om9Var = this.N;
        if (z) {
            gk9 U2 = om9Var.U2();
            if (U2 != null) {
                U2.P();
                s12Var.v(U2);
            }
            h0(true);
            return;
        }
        if (this.Q == null) {
            w34 w34Var = new w34(s12Var.n1, true, false, false, getContext(), true, null, s12Var.B2, true, this.c, false, false);
            this.Q = w34Var;
            w34Var.setVisibility(8);
            w34 w34Var2 = this.Q;
            w34Var2.z2 = false;
            w34Var2.setBottomInset(s12Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new a82(this));
            addView(this.Q, g2i.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        gk9 U22 = om9Var.U2();
        if (U22 != null) {
            s12Var.j(U22);
        }
        tm9 tm9Var = this.O;
        if (tm9Var != null) {
            tm9Var.setEmojiOpened(true);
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
        if (!this.N.p3() && !this.R) {
            z2 = false;
        } else {
            z2 = true;
        }
        s12 s12Var = this.d;
        p02 p02Var = s12Var.E2;
        if (s12Var.z4 != z2) {
            s12Var.z4 = z2;
            if (s12Var.e2) {
                p02Var.animate().cancel();
                if (!z2) {
                    p02Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = p02Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = pm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new f02(s12Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    p02Var.setAlpha(f);
                    if (z2) {
                        f2 = pm.M(48.0f);
                    }
                    p02Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    p02Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !s12Var.V0 && s12Var.e2) {
            i2 = pm.M(62.0f);
        }
        this.j0 = i2;
        j0();
        if (this.i0 == z2) {
            this.i0 = !z2;
            requestLayout();
        }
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
                w34 w34Var = this.Q;
                if (w34Var != null) {
                    w34Var.r(false);
                    this.Q.y();
                }
                j0();
                return false;
            }
        } else if (this.R) {
            h0(false);
            return false;
        } else if (!this.N.K2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.N.p3() && !this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            s12 s12Var = this.d;
            if (!s12Var.V0 && s12Var.e2) {
                i = pm.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b82.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        tm9 tm9Var = this.O;
        if (tm9Var != null) {
            om9 om9Var = this.N;
            boolean v2 = om9Var.v2();
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null && !dl9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = tm9Var.r;
            ImageView imageView2 = tm9Var.n;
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

    public final void v0() {
        boolean z;
        tm9 tm9Var = this.O;
        if (tm9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!gg7.w1(i).I4() && !zhf.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            bz1 sendButton = tm9Var.getSendButton();
            if (z) {
                om9 om9Var = this.N;
                if (tn9.d(om9Var.w3, om9Var.x3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            tm9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        w97 w97Var = this.o0;
        if (w97Var != null) {
            w97Var.g();
            this.o0 = null;
        }
        o4f o4fVar = this.P;
        if (o4fVar != null) {
            o4fVar.b();
        }
        om9 om9Var = this.N;
        if (om9Var != null) {
            om9Var.A2();
        }
        w34 w34Var = this.Q;
        if (w34Var != null) {
            w34Var.z();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b82.w0():void");
    }

    @Override
    public final boolean x() {
        om9 om9Var = this.N;
        if (om9Var != null) {
            om9Var.A2();
            return false;
        }
        return false;
    }

    public final void x0() {
        tm9 tm9Var = this.O;
        if (tm9Var == null) {
            return;
        }
        s12 s12Var = this.d;
        int i = s12Var.W.c;
        s12Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - pm.M(44.0f)) / 2) + i) - pm.M(8.0f);
        tm9Var.setTopButtonsOffset(currentActionBarHeight);
        tm9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
