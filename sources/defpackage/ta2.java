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
public final class ta2 extends r32 implements r18 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, 16384, 32768};
    public final int M;
    public final ky9 N;
    public final py9 O;
    public igc P;
    public i84 Q;
    public boolean R;
    public boolean S;
    public int T;
    public yv9 U;
    public int V;
    public y56 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final ja2 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public ui7 o0;
    public final ja2 p0;

    public ta2(int i, d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        pa2 pa2Var = new pa2(this);
        this.b0 = -1;
        this.h0 = new ja2(this, (byte) 3);
        this.i0 = true;
        this.p0 = new ja2(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        ky9 ky9Var = new ky9(context, i, f6cVar, new yk2(this, f6cVar, false, (byte) 15));
        this.N = ky9Var;
        ky9Var.setAdaptiveLinkDialogs(false);
        ky9Var.setAllowTapAboveContent(false);
        addView(ky9Var, zdf.e(-1, -1, 119));
        addView(ky9Var.getOverlayView(), zdf.e(-1, -1, 119));
        a(ky9Var);
        ky9Var.I4();
        xw9 xw9Var = ky9Var.V3;
        if (xw9Var != null) {
            xw9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        py9 py9Var = new py9(context, pa2Var);
        this.O = py9Var;
        py9Var.setBackVisible(false);
        py9Var.setTopGradientVisible(false);
        v0();
        addView(py9Var, zdf.e(-1, -1, 119));
        py9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new na2(this, (byte) 0));
    }

    public static void c0(ta2 ta2Var) {
        ta2Var.setListTopProgress(1.0f);
    }

    private int getEmojiPanelHeight() {
        String str;
        d42 d42Var = this.d;
        int J = d42Var.B2.J();
        if (J <= 0) {
            SharedPreferences d1 = ep7.d1();
            if (d42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            J = d1.getInt(str, cm.M(200.0f));
        }
        if (J <= 0) {
            J = cm.M(200.0f);
        }
        return J + d42Var.W.e;
    }

    public static void o0(Context context, final String str, final yvc yvcVar, f6c f6cVar) {
        String str2;
        jz0 i = le9.i(1, f6cVar, context, true);
        LinearLayout k = le9.k(context, 1);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        int M = cm.M(8.0f);
        int i2 = j6c.A6;
        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.05f, j6c.u0(i2, f6cVar)));
        i7c K = m7c.K(0.05f, i2);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, K, null, f6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        k.addView(horizontalScrollView, zdf.t(-1, -2, 49, 12, 2, 12, 0));
        f71 f = cyb.f(24, f6cVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        mp0 mp0Var = new mp0(strArr, horizontalScrollView, f, zArr2, new c(strArr, (byte) 29), imageView, f6cVar, new int[]{6}, (byte) 2);
        final nz3 nz3Var = new nz3(context, on6.M0(2131753993, null), true, false, -1, f6cVar);
        mz3 mz3Var = nz3Var.d;
        mz3Var.setImeOptions(6);
        mz3Var.setMaxLines(5);
        int M2 = cm.M(24.0f);
        int i3 = j6c.X5;
        ShapeDrawable Y2 = j6c.Y(M2, j6c.u0(i3, f6cVar));
        i7c M3 = m7c.M(i3);
        nz3Var.setBackground(Y2);
        m7c.j(nz3Var, Y2, M3, null, f6cVar);
        nz3Var.setText(strArr[0]);
        mz3Var.addTextChangedListener(new h00(strArr, mp0Var, false, (byte) 3));
        k.addView(nz3Var, zdf.t(-1, -2, 55, 12, 8, 12, 0));
        f.setText(on6.M0(2131751313, null));
        k.addView(f, zdf.t(-1, 48, 55, 12, 12, 12, 12));
        mp0Var.run();
        i.Q = k;
        i.J0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                mz3 mz3Var2 = nz3.this.d;
                mz3Var2.clearFocus();
                cm.w1(mz3Var2);
                boolean[] zArr3 = zArr;
                if (!zArr3[0] && !zArr2[0]) {
                    String[] strArr2 = strArr;
                    if (!TextUtils.equals(str, strArr2[0])) {
                        zArr3[0] = true;
                        yvcVar.a(strArr2[0]);
                    }
                }
            }
        };
        i.show();
        int i4 = j6c.U6;
        i.o0(i4);
        i.G(i4);
        f.setOnClickListener(new ii(f, zArr, yvcVar, strArr, i, (byte) 6));
        cm.g3(new ha2(nz3Var, (byte) 0), 200L);
    }

    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        ky9 ky9Var = this.N;
        if (ky9Var.getTranslationY() != f2) {
            ky9Var.setTranslationY(f2);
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
        igc igcVar = this.P;
        if (igcVar != null) {
            igcVar.a();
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
        d42 d42Var = this.d;
        int i = d42Var.e0;
        if (i < 0) {
            i = d42Var.W.g;
        }
        this.n0 = Math.max(0, i - d42Var.W.e) - d42Var.r3.a;
        int g0 = g0();
        int i2 = this.b0;
        ky9 ky9Var = this.N;
        if (i2 >= 0 && !this.d0) {
            translationY = i2;
        } else {
            translationY = g0 + ky9Var.getTranslationY();
        }
        float f2 = 0.0f;
        if (ky9Var.getChildCount() > 0) {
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
            ja2 ja2Var = this.h0;
            ky9Var.removeCallbacks(ja2Var);
            ky9Var.postOnAnimation(ja2Var);
        }
        j0();
        if (z && this.R && !this.S) {
            h0(false);
        }
        x0();
    }

    @Override
    public final void M(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        y56 y56Var;
        boolean z = this.k0;
        d42 d42Var = this.d;
        boolean w0 = d42Var.w0();
        this.k0 = w0;
        if (!w0 && z && (y56Var = this.W) != null) {
            y56Var.v();
            this.W = null;
        }
        if (!this.k0 && this.T <= cm.M(20.0f)) {
            if (d42Var.l()) {
                i5 = (int) (i2 / 3.5f);
            } else {
                i5 = (i2 / 5) << 1;
            }
            M = i5 - cm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            d42Var.M = true;
        } else {
            M = cm.M(52.0f);
            d42Var.M = false;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + d42Var.W.c + M;
        ky9 ky9Var = this.N;
        if (!ky9Var.n3() && !this.R && d42Var.e2) {
            i3 = cm.M(62.0f);
        } else {
            i3 = 0;
        }
        if (!this.k0 && this.T <= 0) {
            i4 = d42Var.W.e;
        } else {
            i4 = 0;
        }
        int w = le9.w(110.0f, i4, i3) + this.T;
        if (ky9Var.getPaddingTop() != currentActionBarHeight || ky9Var.getPaddingBottom() != w) {
            this.m0 = true;
            ky9Var.x1(0, currentActionBarHeight, 0, w);
            this.m0 = false;
        }
        x0();
    }

    @Override
    public final void S() {
        this.b0 = -1;
    }

    @Override
    public final void T(r32 r32Var) {
        this.d.j2.setTitle("");
        this.N.k3.O(false);
        r0(false);
        post(new ja2(this, (byte) 5));
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        ug7 ug7Var;
        ow1 ow1Var;
        yla ylaVar;
        long j2;
        ug7 ug7Var2;
        ot1 ot1Var;
        c12 c12Var;
        ot1 ot1Var2;
        int i3 = this.M;
        boolean E4 = ep7.s1(i3).E4();
        ky9 ky9Var = this.N;
        if (!E4 && !ztc.h(i3).p() && pz9.d(ky9Var.x3, ky9Var.y3)) {
            tw9.y0(this.c, getContext(), new la2(ky9Var, (byte) 0), new ja2(this, (byte) 2));
            return false;
        }
        if (ky9Var.n3() && !ky9Var.p3()) {
            if (!ky9Var.P3()) {
                py9 py9Var = this.O;
                if (py9Var != null) {
                    py9Var.setSendEnabled(ky9Var.P3());
                    return false;
                }
            } else {
                boolean E42 = ep7.s1(i3).E4();
                d42 d42Var = this.d;
                if (!E42) {
                    e eVar = d42Var.n1;
                    if ((eVar instanceof zw1) && (ot1Var2 = ((zw1) eVar).d0) != null) {
                        ot1Var2.F1(pz9.g(ky9Var.x3), z, i, i2);
                        d42Var.V(true);
                        return true;
                    }
                } else {
                    ArrayList c3 = ky9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = ky9Var.E2();
                        ArrayList B2 = ky9Var.B2();
                        ArrayList a = oz9.a(i3, c3);
                        e eVar2 = d42Var.n1;
                        if (eVar2 instanceof zw1) {
                            zw1 zw1Var = (zw1) eVar2;
                            ug7 ug7Var3 = zw1Var.I5;
                            ug7 ug7Var4 = zw1Var.p4;
                            ow1 ow1Var2 = zw1Var.G5;
                            long p7 = zw1Var.p7();
                            ylaVar = zw1Var.d7();
                            ug7Var = ug7Var4;
                            ow1Var = ow1Var2;
                            j2 = p7;
                            ug7Var2 = ug7Var3;
                        } else {
                            ug7Var = null;
                            ow1Var = null;
                            ylaVar = null;
                            j2 = 0;
                            ug7Var2 = null;
                        }
                        noa.Q(k5.a(d42Var.Q2), c3, E2, B2, a, d42Var.j0(), ug7Var2, ug7Var, ow1Var, z, i, i2, ylaVar, j, j2, 0L);
                        e eVar3 = d42Var.n1;
                        if ((eVar3 instanceof zw1) && (ot1Var = ((zw1) eVar3).d0) != null && (c12Var = ot1Var.R3) != null) {
                            c12Var.o(null, z, i, i2, 0L);
                        }
                        d42Var.V(true);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X() {
        return !this.N.n3();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void d0(y56 y56Var, mm0 mm0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, y56 y56Var2) {
        boolean z;
        if (mm0Var != null && mm0Var.b.getClass() == pageBlock.getClass()) {
            z = true;
        } else {
            z = false;
        }
        y56Var.i(z, i, null, str, new eq1(this, mm0Var, pageBlock, y56Var2, (byte) 7));
        y56Var.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        y56Var.B().a.setTextSize(1, i2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.k5) {
            v0();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        ky9 ky9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof zw1) && ky9Var.t2() && l0()) {
                xv2.v(null, 2131745606, new d51(this.O, this.c), 2131623990, 36);
                return true;
            }
        } else if (!ky9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int height;
        i84 i84Var;
        ky9 ky9Var = this.N;
        xx9 xx9Var = ky9Var.z3;
        v4c v4cVar = ky9Var.A3;
        if (!xx9Var.w() || !v4cVar.onTouchEvent(motionEvent)) {
            if (this.S && (i84Var = this.Q) != null) {
                height = (int) i84Var.getY();
            } else {
                height = getHeight() - this.T;
            }
            int M = (height - cm.M(60.0f)) - this.j0;
            if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < M) {
                h0(false);
            }
            if ((motionEvent.getAction() != 0 || (motionEvent.getY() > cm.M(60.0f) && motionEvent.getY() < M)) && v4cVar.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getY() < M && ky9Var.l3(motionEvent)) {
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
        ky9 ky9Var = this.N;
        if (ky9Var == null || !ky9Var.n3()) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = on6.M0(2131753978, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131753979, null);
        alertDialog$Builder.g(on6.M0(2131751557, null), new wd(this) {
            public final ta2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i) {
                byte b = r2;
                ta2 ta2Var = this.b;
                switch (b) {
                    case 0:
                        ta2Var.l0();
                        ta2Var.d.dismiss();
                        return;
                    default:
                        ta2Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.j(on6.M0(2131745550, null), new wd(this) {
            public final ta2 b;

            {
                this.b = this;
            }

            @Override
            public final void p(ee eeVar2, int i) {
                byte b = r2;
                ta2 ta2Var = this.b;
                switch (b) {
                    case 0:
                        ta2Var.l0();
                        ta2Var.d.dismiss();
                        return;
                    default:
                        ta2Var.d.dismiss();
                        return;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        ky9 ky9Var = this.N;
        if (ky9Var.getChildCount() <= 0) {
            return ky9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ky9Var.getChildCount(); i2++) {
            View childAt = ky9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ky9Var.getPaddingTop();
        }
        return i;
    }

    @Override
    public int getCurrentItemTop() {
        ky9 ky9Var = this.N;
        if (ky9Var.getChildCount() <= 0) {
            int paddingTop = ky9Var.getPaddingTop();
            this.a0 = paddingTop;
            ky9Var.setTopGlowOffset(paddingTop);
            return Integer.MAX_VALUE;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ky9Var.getChildCount(); i2++) {
            View childAt = ky9Var.getChildAt(i2);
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
        d42 d42Var = this.d;
        if (!z2 && ky9Var.getTranslationY() == 0.0f && !d42Var.k() && !d42Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) ky9Var.getTranslationY());
        ky9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - d42Var.W.c;
        int M = cm.M(7.0f);
        if (i3 < cm.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getImeMode() {
        return 1;
    }

    @Override
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        d42 d42Var = this.d;
        d42Var.getClass();
        return (paddingTop - d42Var.W.c) - a.getCurrentActionBarHeight();
    }

    public k4c getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.S) {
            this.S = false;
            i84 i84Var = this.Q;
            if (i84Var != null) {
                i84Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        i84 i84Var2 = this.Q;
        if (i84Var2 != null) {
            i84Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        py9 py9Var = this.O;
        if (py9Var != null) {
            py9Var.setEmojiOpened(false);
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
        ky9 ky9Var = this.N;
        arrayList.add(ky9Var);
        arrayList.add(ky9Var.getOverlayView());
    }

    public final void j0() {
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        if (this.S) {
            i = cm.M(245.0f);
        } else {
            i = this.T;
        }
        i84 i84Var = this.Q;
        float f4 = 0.0f;
        if (i84Var != null) {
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
            i84Var.setTranslationY(f2);
        }
        py9 py9Var = this.O;
        if (py9Var != null) {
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
            py9Var.getBottomContainer().animate().cancel();
            py9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            if (z2) {
                f4 = i;
            }
            if (!z2 || this.S) {
                f4 -= this.n0;
            }
            py9Var.setBottomGradientTranslationY(-f4);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = py9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-i3).setDuration(320L).setInterpolator(i83.h).start();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        d42 d42Var = this.d;
        if (d42Var.n1 == null) {
            return;
        }
        d42 d42Var2 = new d42(getContext(), d42Var.n1, false, false, true, this.c);
        d42Var2.g3 = new qa2(this, d42Var2);
        d42Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        d42Var2.X0(1, true);
        d42Var2.Z(i);
        d42Var2.y4 = new ka2(this, d42Var2);
        d42Var2.c1 = new ka2(this, d42Var2);
        d42Var2.b1 = new ra2(this, d42Var2);
        d42Var2.u0();
        if (i2 != 0) {
            d42Var2.I0(i2);
        }
        d42Var2.u(true, false);
        d42Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.n1;
        if (eVar instanceof zw1) {
            zw1 zw1Var = (zw1) eVar;
            ky9 ky9Var = this.N;
            if (!ky9Var.t2()) {
                return false;
            }
            TL_iv.RichMessage l2 = ky9Var.l2();
            l47.d0(k5.a(this.M).a).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), "", null, null, null, null, 0L, false, false, l2);
            ot1 ot1Var = zw1Var.d0;
            if (ot1Var != null) {
                ot1Var.setRichDraftPreview(l2);
                return true;
            }
            return true;
        }
        return false;
    }

    public final yv9 m0() {
        ky9 ky9Var = this.N;
        yv9 focusedEditTextOrNull = ky9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.U = focusedEditTextOrNull;
            this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        yv9 yv9Var = this.U;
        if (yv9Var != null) {
            return yv9Var;
        }
        return ky9Var.S2();
    }

    public final int n0(yv9 yv9Var) {
        if (yv9Var == this.U && this.N.getFocusedEditTextOrNull() != yv9Var) {
            return Math.min(this.V, yv9Var.length());
        }
        return Math.max(0, yv9Var.getSelectionEnd());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.M).b(this, v18.k5);
        v0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.M).n(this, v18.k5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new h12(this, (byte) 7));
        ofFloat.addListener(new fa1(this, (byte) 22));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i83.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.R;
        d42 d42Var = this.d;
        ky9 ky9Var = this.N;
        if (z) {
            yv9 S2 = ky9Var.S2();
            if (S2 != null) {
                S2.P();
                d42Var.v(S2);
            }
            h0(true);
            return;
        }
        if (this.Q == null) {
            i84 i84Var = new i84(d42Var.n1, true, false, false, getContext(), true, null, d42Var.B2, true, this.c, false, false);
            this.Q = i84Var;
            i84Var.setVisibility(8);
            i84 i84Var2 = this.Q;
            i84Var2.z2 = false;
            i84Var2.setBottomInset(d42Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new sa2(this));
            addView(this.Q, zdf.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        yv9 S22 = ky9Var.S2();
        if (S22 != null) {
            d42Var.j(S22);
        }
        py9 py9Var = this.O;
        if (py9Var != null) {
            py9Var.setEmojiOpened(true);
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
        if (!this.N.n3() && !this.R) {
            z2 = false;
        } else {
            z2 = true;
        }
        d42 d42Var = this.d;
        x22 x22Var = d42Var.E2;
        if (d42Var.z4 != z2) {
            d42Var.z4 = z2;
            if (d42Var.e2) {
                x22Var.animate().cancel();
                if (!z2) {
                    x22Var.setVisibility(0);
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    ViewPropertyAnimator animate = x22Var.animate();
                    if (z2) {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z2) {
                        f2 = cm.M(48.0f);
                    }
                    alpha.translationY(f2).setDuration(180L).withEndAction(new n22(d42Var, z2, (byte) 2)).start();
                } else {
                    if (z2) {
                        f = 0.0f;
                    }
                    x22Var.setAlpha(f);
                    if (z2) {
                        f2 = cm.M(48.0f);
                    }
                    x22Var.setTranslationY(f2);
                    if (z2) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    x22Var.setVisibility(i);
                }
            }
        }
        if (!z2 && !d42Var.V0 && d42Var.e2) {
            i2 = cm.M(62.0f);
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
                i84 i84Var = this.Q;
                if (i84Var != null) {
                    i84Var.r(false);
                    this.Q.y();
                }
                j0();
                return false;
            }
        } else if (this.R) {
            h0(false);
            return false;
        } else if (!this.N.I2() && !f0()) {
            return true;
        }
        return false;
    }

    public final void s0() {
        boolean z;
        int i = 0;
        if (!this.N.n3() && !this.R) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            d42 d42Var = this.d;
            if (!d42Var.V0 && d42Var.e2) {
                i = cm.M(62.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.t0():void");
    }

    public final void u0() {
        boolean z;
        float f;
        py9 py9Var = this.O;
        if (py9Var != null) {
            ky9 ky9Var = this.N;
            boolean t2 = ky9Var.t2();
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null && !xw9Var.c.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView = py9Var.r;
            ImageView imageView2 = py9Var.n;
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
        py9 py9Var = this.O;
        if (py9Var != null) {
            int i = this.M;
            boolean z2 = false;
            if (!ep7.s1(i).E4() && !ztc.h(i).p()) {
                z = true;
            } else {
                z = false;
            }
            j12 sendButton = py9Var.getSendButton();
            if (z) {
                ky9 ky9Var = this.N;
                if (pz9.d(ky9Var.x3, ky9Var.y3)) {
                    z2 = true;
                }
            }
            sendButton.setLocked(z2);
            py9Var.setPremiumLocked(z);
        }
    }

    @Override
    public final void w() {
        ui7 ui7Var = this.o0;
        if (ui7Var != null) {
            ui7Var.g();
            this.o0 = null;
        }
        igc igcVar = this.P;
        if (igcVar != null) {
            igcVar.a();
        }
        ky9 ky9Var = this.N;
        if (ky9Var != null) {
            ky9Var.y2();
        }
        i84 i84Var = this.Q;
        if (i84Var != null) {
            i84Var.z();
        }
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.w0():void");
    }

    @Override
    public final boolean x() {
        ky9 ky9Var = this.N;
        if (ky9Var != null) {
            ky9Var.y2();
            return false;
        }
        return false;
    }

    public final void x0() {
        py9 py9Var = this.O;
        if (py9Var == null) {
            return;
        }
        d42 d42Var = this.d;
        int i = d42Var.W.c;
        d42Var.getClass();
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - cm.M(44.0f)) / 2) + i) - cm.M(8.0f);
        py9Var.setTopButtonsOffset(currentActionBarHeight);
        py9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.N.getTranslationY())) - currentActionBarHeight));
    }

    @Override
    public final boolean z() {
        if (!f0()) {
            return false;
        }
        return true;
    }
}
