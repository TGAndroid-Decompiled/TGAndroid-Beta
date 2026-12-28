package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ny0 extends Dialog implements uv7, uz0 {
    public static final HashSet e1 = new HashSet();
    public static final eua f1;
    public static int g1;
    public zwf A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public qt0 G0;
    public final fy0 H;
    public boolean H0;
    public final ly0 I;
    public nz0 I0;
    public final wie J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public int L;
    public float L0;
    public long M;
    public boolean M0;
    public long N;
    public boolean N0;
    public long O;
    public int O0;
    public int P;
    public hje P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public g16 S0;
    public final Paint T;
    public hr0 T0;
    public final Paint U;
    public boolean U0;
    public int V;
    public float V0;
    public int W;
    public ValueAnimator W0;
    public boolean X;
    public ValueAnimator X0;
    public final Paint Y;
    public boolean Y0;
    public boolean Z;
    public ValueAnimator Z0;
    public int a;
    public boolean a0;
    public boolean a1;
    public int b;
    public final ky0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public lx c1;
    public xxa d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public r7 e0;
    public final my0 f;
    public tr0 f0;
    public boolean g0;
    public final Rect h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public boolean m0;
    public final Rect n;
    public int n0;
    public int o0;
    public Activity p0;
    public final jy0 q0;
    public int r;
    public final ur0 r0;
    public final oz0 s;
    public n41 s0;
    public gr0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final kz0 w;
    public boolean w0;
    public final ey0 x;
    public final a88 x0;
    public final FrameLayout.LayoutParams y;
    public final mx0 y0;
    public int z0;

    static {
        eua euaVar = new eua(new pn0((byte) 10), new pn0((byte) 11));
        euaVar.c = 100.0f;
        f1 = euaVar;
        g1 = 0;
    }

    public ny0(Context context, wie wieVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        oz0 oz0Var;
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        this.r = 0;
        Paint paint = new Paint(1);
        this.S = paint;
        Paint paint2 = new Paint();
        this.T = paint2;
        this.U = new Paint(1);
        this.Y = new Paint(1);
        this.y0 = new mx0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = wieVar;
        int v0 = aje.v0(null, aje.rj, false);
        this.b = v0;
        this.a = v0;
        ey0 ey0Var = new ey0((byte) 0, context, this);
        this.x = ey0Var;
        ey0Var.setAllowFullSizeSwipe(true);
        ey0Var.setShouldWaitWebViewScroll(true);
        int i = aje.X5;
        fy0 fy0Var = new fy0(this, context, wieVar, aje.u0(i, wieVar), (byte) 0);
        this.H = fy0Var;
        fy0Var.setOnVerifiedAge(this.P0);
        fy0Var.setDelegate(new iy0(this, context, wieVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = aje.u0(i, wieVar);
        int u0 = aje.u0(aje.U6, wieVar);
        this.W = u0;
        nm.t3(this, u0, false, null);
        my0 my0Var = new my0(this, context);
        this.f = my0Var;
        my0Var.setDelegate(new ox0(this, (byte) 0));
        FrameLayout.LayoutParams e = nqh.e(-1, -1, 49);
        this.y = e;
        my0Var.addView(ey0Var, e);
        jy0 jy0Var = new jy0(this, getContext(), wieVar);
        this.q0 = jy0Var;
        jy0Var.setOnButtonClickListener(new px0(this, (byte) 0));
        jy0Var.setOnResizeListener(new mx0(this, (byte) 3));
        my0Var.addView(jy0Var, nqh.e(-1, -2, 81));
        ur0 ur0Var = new ur0(getContext());
        this.r0 = ur0Var;
        ur0Var.setAlpha(0.0f);
        ur0Var.setVisibility(8);
        if (!gj7.w1(this.L).r4.V1.f && fna.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = ey0Var.getRenderNode();
        } else {
            obj = null;
        }
        ur0Var.setParentRenderNode(obj);
        my0Var.addView(ur0Var, nqh.e(-1, -1, 119));
        ur0Var.setOnCloseClickListener(new mx0(this, (byte) 4));
        ur0Var.setOnCollapseClickListener(new mx0(this, (byte) 5));
        ur0Var.setOnMenuClickListener(new mx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = nqh.e(-1, 200, 55);
        this.v0 = e2;
        my0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, wieVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new xx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = nqh.e(-1, -2, 49);
        this.c0 = e3;
        my0Var.addView((View) aVar, e3);
        ?? j32Var = new j32(context, wieVar);
        this.I = j32Var;
        my0Var.addView((View) j32Var, nqh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        fy0Var.setWebViewProgressListener(new px(this, (byte) 1));
        ey0Var.addView(fy0Var, nqh.c(-1.0f, -1));
        ey0Var.setScrollListener(new mx0(this, (byte) 7));
        ey0Var.setScrollEndListener(new mx0(this, (byte) 8));
        ey0Var.setDelegate(new nx0(this));
        ey0Var.setIsKeyboardVisible(new nx0(this));
        a88 a88Var = new a88(context);
        this.x0 = a88Var;
        my0Var.addView(a88Var, nqh.c(-1.0f, -1));
        setContentView(my0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            oz0Var = launchActivity.P();
        } else {
            oz0Var = null;
        }
        this.s = oz0Var;
        if (oz0Var != null) {
            nt0 nt0Var = new nt0(my0Var, (byte) 6);
            mx0 mx0Var = new mx0(this, (byte) 2);
            oz0Var.M.add(nt0Var);
            oz0Var.N.add(mx0Var);
            this.w = new kz0(oz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        ppb ppbVar;
        ArrayList<ppb> arrayList = sy6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                ppb ppbVar2 = arrayList.get(i2);
                i2++;
                ppb ppbVar3 = ppbVar2;
                if (ppbVar3.bot_id == j) {
                    ppbVar = ppbVar3;
                    break;
                }
            } else {
                ppbVar = null;
                break;
            }
        }
        if (ppbVar == null) {
            return;
        }
        String a0 = ki6.a0(null, null, 2131752945, ppbVar.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = ki6.M0(2131752944, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(a0);
        alertDialog$Builder.j(ki6.M0(2131747396, null), new xg(i, j, ppbVar, runnable));
        vs8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(wie wieVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = aje.s(-16777216, aje.u0(aje.b5, wieVar));
            e8f e8fVar = new e8f() {
                @Override
                public final Object a(Object obj) {
                    int s2 = aje.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", e8fVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", e8fVar.a(Integer.valueOf(aje.u0(aje.X5, wieVar))));
            int i = aje.U6;
            jSONObject.put("secondary_bg_color", e8fVar.a(Integer.valueOf(aje.u0(i, wieVar))));
            jSONObject.put("text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.A6, wieVar))));
            jSONObject.put("hint_color", e8fVar.a(Integer.valueOf(aje.u0(aje.B6, wieVar))));
            jSONObject.put("link_color", e8fVar.a(Integer.valueOf(aje.u0(aje.D6, wieVar))));
            jSONObject.put("button_color", e8fVar.a(Integer.valueOf(aje.u0(aje.xi, wieVar))));
            jSONObject.put("button_text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.Bi, wieVar))));
            jSONObject.put("header_bg_color", e8fVar.a(Integer.valueOf(aje.u0(aje.m8, wieVar))));
            jSONObject.put("accent_text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.k6, wieVar))));
            jSONObject.put("section_header_text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.F6, wieVar))));
            jSONObject.put("subtitle_text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.t6, wieVar))));
            jSONObject.put("destructive_text_color", e8fVar.a(Integer.valueOf(aje.u0(aje.j7, wieVar))));
            jSONObject.put("section_separator_color", e8fVar.a(Integer.valueOf(aje.u0(aje.X6, wieVar))));
            jSONObject.put("bottom_bar_bg_color", e8fVar.a(Integer.valueOf(aje.u0(i, wieVar))));
            return jSONObject;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.U;
        int color = paint.getColor();
        boolean z2 = true;
        this.a0 = true;
        ValueAnimator valueAnimator = this.X0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.X0 = duration;
            duration.setInterpolator(h63.f);
            this.X0.addUpdateListener(new kx0(this, color, i, (byte) 0));
            this.X0.addListener(new qo(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        lx lxVar = this.c1;
        if (lxVar != null) {
            if (nm.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            lxVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        int currentActionBarHeight;
        float f5;
        Point point;
        Object obj;
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        int i = 0;
        if (z3 && !gj7.w1(this.L).r4.V1.f && fna.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            qz qzVar = ur0Var.e0;
            nm.r(qzVar);
            ur0Var.Q = z;
            if (!z2) {
                ur0Var.R.g(z, true);
            }
            ur0Var.invalidate();
            if (z) {
                nm.i3(qzVar, 2500L);
            }
            ur0 ur0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            ur0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (nm.S1() && !nm.E && !nm.R1()) {
                int i2 = nm.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -nm.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -nm.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
            ey0 ey0Var = this.x;
            xxa xxaVar = ey0Var.w;
            if (xxaVar != null) {
                xxaVar.d();
            }
            xxa xxaVar2 = ey0Var.K;
            if (xxaVar2 != null) {
                xxaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            ey0 ey0Var2 = this.x;
            if (z) {
                ey0Var2.setTopActionBarOffsetY(-nm.M(24.0f));
            } else {
                ey0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - nm.M(24.0f));
            }
            this.x.c();
            this.x.invalidate();
            this.l0 = 0.0f;
            if (z) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            this.k0 = f5;
            this.b0.setAlpha(1.0f - f5);
            this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
            this.x.setTranslationY(nm.V1(f4, f6, this.l0));
            this.x.setTranslationX(nm.V1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(nm.V1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new ay0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new by0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(h63.h);
            this.Z0.start();
            return;
        }
        this.m0 = false;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.k0 = f;
        this.l0 = 0.0f;
        I();
        L();
        ky0 ky0Var = this.b0;
        if (z) {
            i = 8;
        }
        ky0Var.setVisibility(i);
        this.b0.setAlpha(1.0f - this.k0);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.q0.setTranslationX(0.0f);
        this.r0.setAlpha(this.k0);
        this.H.setViewPortHeightOffset(0.0f);
        this.H.l(true, true);
        H();
    }

    public final void D(int i, boolean z) {
        this.M0 = false;
        int i2 = this.W;
        jy0 jy0Var = this.q0;
        Paint paint = jy0Var.a;
        jy0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            jy0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(h63.f);
            duration.addUpdateListener(new kx0(this, i2, i, (byte) 1));
            duration.addListener(new cy0(this, i2, i, (byte) 0));
            duration.start();
        }
        nm.t3(this, this.W, false, null);
    }

    public final void E(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.V0;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (Math.abs(f2 - f) < 0.01f) {
            return;
        }
        float f4 = this.V0;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.W0 = ofFloat;
        ofFloat.addListener(new y7(this, z, (byte) 7));
        this.W0.addUpdateListener(new lx0(this, (byte) 0));
        this.W0.setInterpolator(h63.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = aje.A6;
            wie wieVar = this.J;
            int u0 = aje.u0(i, wieVar);
            ky0 ky0Var = this.b0;
            ky0Var.setTitleColor(u0);
            ky0Var.M(aje.u0(i, wieVar), false);
            ky0Var.L(aje.u0(aje.o8, wieVar), false);
            ky0Var.N(aje.u0(aje.A8, wieVar), false);
            ky0Var.O(aje.u0(aje.y8, wieVar), false, false);
            ky0Var.O(aje.u0(aje.z8, wieVar), true, false);
            ky0Var.P(aje.u0(aje.C5, wieVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        n41 n41Var;
        boolean z;
        ir0 c = ir0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        hr0 hr0Var = c.f;
        boolean z2 = true;
        if (hr0Var == null) {
            n41 n41Var2 = this.s0;
            if (n41Var2 != null) {
                n41Var2.b();
                this.s0 = null;
            }
        } else if ((hr0Var.c() && !hr0Var.l) || hr0Var.k) {
            if (this.T0 != hr0Var && (n41Var = this.s0) != null) {
                n41Var.b();
                this.s0 = null;
            }
            n41 n41Var3 = this.s0;
            if (n41Var3 == null || !n41Var3.m) {
                this.T0 = hr0Var;
                gr0 gr0Var = new gr0(getContext(), this.J);
                this.t0 = gr0Var;
                n41 f = n41.f(this.u0, gr0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(hr0Var)) {
                this.s0 = null;
            }
            hr0Var.k = false;
            hr0Var.l = true;
        } else {
            gr0 gr0Var2 = this.t0;
            if (gr0Var2 != null) {
                this.T0 = hr0Var;
                if (gr0Var2.g(hr0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            hr0 hr0Var2 = (hr0) entry.getKey();
            a8Var.setText(hr0Var2.c);
            if (!hr0Var2.c()) {
                a8Var.setSubtext(nm.j0(hr0Var2.g, false, false));
            } else {
                Pair b = hr0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false) + " / " + nm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (hr0Var2.c()) {
                a8Var.setRightIcon(2131232111);
                a8Var.b.setPadding(0, 0, nm.M(32.0f), 0);
            } else if (hr0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new s(this, hr0Var2, (byte) 25));
        }
        tr0 tr0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((hr0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (tr0Var.e != z) {
            tr0Var.e = z;
            tr0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((hr0) obj3).c()) {
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        gr0 gr0Var = this.t0;
        if (gr0Var == null) {
            return;
        }
        if (this.i0) {
            gr0Var.setArrow(nm.Y1(this.k0, nm.M(24.0f), nm.M(26.0f)));
        } else if (this.c > 0.5f) {
            gr0Var.setArrow(nm.M(24.0f));
        } else {
            gr0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ur0 ur0Var = this.r0;
        Rect rect = this.n;
        ur0Var.setInsets(rect);
        boolean z = this.i0;
        fy0 fy0Var = this.H;
        my0 my0Var = this.f;
        jy0 jy0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (jy0Var != null && jy0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (jy0Var != null && jy0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = nm.M(46.0f);
            fy0Var.N(rect2, false);
            fy0Var.M(M, false);
            my0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            fy0Var.N(new Rect(0, 0, 0, 0), false);
            fy0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            oz0 oz0Var = this.s;
            if (oz0Var != null) {
                i = oz0Var.L;
            } else {
                i = 0;
            }
            my0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = nm.M(24.0f);
        boolean z2 = this.i0;
        if (!z2) {
            i2 = 0;
        } else {
            i2 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams = this.c0;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = 0;
        if (!z2) {
            i3 = 0;
        } else {
            i3 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams2 = this.v0;
        layoutParams2.leftMargin = i3;
        if (!z2) {
            i4 = 0;
        } else {
            i4 = rect.right;
        }
        layoutParams2.rightMargin = i4;
        boolean z3 = this.m0;
        ey0 ey0Var = this.x;
        if (!z3) {
            ey0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ey0Var.setTopActionBarOffsetY(-nm.M(24.0f));
            } else {
                ey0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f));
            }
            ey0Var.setSwipeOffsetAnimationDisallowed(false);
            ey0Var.c();
            ey0Var.invalidate();
            ey0Var.requestLayout();
        }
        if (ey0Var != null) {
            ey0Var.setFullSize(p());
        }
        jy0Var.requestLayout();
        my0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        ur0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (nm.S1() || ro2.h(aje.v0(null, aje.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        my0 my0Var = this.f;
        int systemUiVisibility = my0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        my0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        cx0 webView;
        fy0 fy0Var = this.H;
        if (fy0Var == null || (webView = fy0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.U.getColor());
    }

    public final void L() {
        int i;
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT <= 28) {
                i = 1024;
            } else {
                i = 512;
            }
            boolean z = this.i0;
            my0 my0Var = this.f;
            if (z) {
                attributes.flags |= i;
                jy0 jy0Var = this.q0;
                if ((jy0Var == null || jy0Var.getTotalHeight() <= 0) && !my0Var.b0) {
                    my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final nz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        nz0 nz0Var = new nz0();
        nz0Var.q = this.V;
        nz0Var.p = this.z0;
        nz0Var.n = this.Z;
        nz0Var.o = this.a0;
        nz0Var.r = this.U.getColor();
        nz0Var.a = this.A0;
        boolean z4 = false;
        fy0 fy0Var = this.H;
        if (fy0Var != null && fy0Var.R) {
            z = true;
        } else {
            z = false;
        }
        nz0Var.t = z;
        nz0Var.D = aje.I.o();
        cx0 cx0Var = null;
        if (fy0Var != null) {
            str = fy0Var.getUrlLoaded();
        } else {
            str = null;
        }
        nz0Var.x = str;
        if (fy0Var != null && fy0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nz0Var.e = z2;
        if (fy0Var != null) {
            str2 = fy0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        nz0Var.f = str2;
        ey0 ey0Var = this.x;
        if ((ey0Var == null || ey0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        nz0Var.j = z3;
        nz0Var.z = this.i0;
        nz0Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        nz0Var.B = booleanValue;
        if (ey0Var != null) {
            f = ey0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        nz0Var.k = f;
        nz0Var.C = this.F0;
        nz0Var.u = this.B0;
        nz0Var.y = this.w0;
        nz0Var.v = this.g0;
        if (ey0Var == null || ey0Var.Q) {
            z4 = true;
        }
        nz0Var.l = z4;
        nz0Var.w = this.q0.e;
        nz0Var.s = this.W;
        qt0 qt0Var = this.G0;
        if (qt0Var != null) {
            qt0Var.b();
        }
        nz0Var.K = this.G0;
        if (fy0Var != null) {
            cx0Var = fy0Var.getWebView();
        }
        if (cx0Var != null) {
            fy0Var.J();
            nz0Var.b = cx0Var;
            nz0Var.d = fy0Var.getBotProxy();
            nz0Var.g = cx0Var.getWidth();
            nz0Var.h = cx0Var.getHeight();
            cx0Var.onPause();
        }
        boolean z5 = this.a1;
        nz0Var.G = z5;
        if (z5) {
            nz0Var.H = this.b1;
        }
        nz0Var.L = this.H0;
        this.I0 = nz0Var;
        return nz0Var;
    }

    @Override
    public final vz0 mo4d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == yv7.w4) {
            this.f.invalidate();
            this.H.n.b(aje.u0(aje.X5, this.J), 153);
            F();
            J();
        } else if (i == yv7.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return ro2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = aje.I.o();
            int i6 = botappsettings.flags;
            if (o) {
                i = 4;
            } else {
                i = 2;
            }
            if ((i & i6) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (o) {
                i2 = 16;
            } else {
                i2 = 8;
            }
            if ((i6 & i2) != 0) {
                if (o) {
                    i5 = botappsettings.header_dark_color;
                } else {
                    i5 = botappsettings.header_color;
                }
                y(i5 | (-16777216), true, z);
            }
            if (z2) {
                if (o) {
                    i3 = botappsettings.background_dark_color;
                } else {
                    i3 = botappsettings.background_color;
                }
                A(i3 | (-16777216), z);
                if (o) {
                    i4 = botappsettings.background_dark_color;
                } else {
                    i4 = botappsettings.background_color;
                }
                D(i4 | (-16777216), z);
            }
        }
    }

    public final void h() {
        LaunchActivity launchActivity;
        if (!this.U0 && (launchActivity = LaunchActivity.N1) != null) {
            launchActivity.H(true, true, true);
        }
        my0 my0Var = this.f;
        if (my0Var != null) {
            my0Var.invalidate();
        }
    }

    public final void i() {
        if (this.c1 == null) {
            lx lxVar = new lx(getContext());
            this.c1 = lxVar;
            this.x.addView(lxVar, nqh.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new rx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            nm.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(iz0 iz0Var) {
        return false;
    }

    public final void m(boolean z) {
        int i;
        int i2;
        LaunchActivity launchActivity;
        if (this.h0) {
            return;
        }
        if (this.P0 != null) {
            z = false;
        }
        this.h0 = true;
        E(false);
        nm.r(this.y0);
        yv7.f(this.L).n(this, yv7.B1);
        yv7.f(this.L).n(this, yv7.Q3);
        yv7.e().n(this, yv7.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            xxa xxaVar = this.d;
            if (xxaVar != null) {
                xxaVar.m.i = 0.0d;
                xxaVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            jy0 jy0Var = this.q0;
            if (jy0Var != null) {
                jy0Var.animate().translationY(jy0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(h63.h).start();
            }
            this.H.f();
            ey0 ey0Var = this.x;
            int height = ey0Var.getHeight();
            if (jy0Var != null) {
                i = jy0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = nm.M(200.0f);
            } else {
                i2 = 0;
            }
            ey0Var.e(J + i2, true, new mx0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        if (ownerActivity == null) {
            return nm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        zwf zwfVar = this.A0;
        if (zwfVar != null && zwfVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            xxa xxaVar = new xxa(this, f1);
            yxa yxaVar = new yxa();
            yxaVar.b(1200.0f);
            yxaVar.a(1.0f);
            xxaVar.m = yxaVar;
            this.d = xxaVar;
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.x0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (this.H.A()) {
        } else {
            m(true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        jy0 jy0Var;
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(2131755178);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i2 = attributes.flags;
        int i3 = i2 & (-3);
        attributes.flags = i3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        boolean z = true;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        if (this.i0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        my0 my0Var = this.f;
        my0Var.setFitsSystemWindows(true);
        my0Var.setSystemUiVisibility(1792);
        my0Var.setOnApplyWindowInsetsListener(new ux0(this, (byte) 0));
        if (this.i0 && ((jy0Var = this.q0) == null || jy0Var.getTotalHeight() <= 0)) {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
        } else {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (ro2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            nm.n3(this, z);
        }
        yv7.e().b(this, yv7.w4);
        yv7.f(this.L).b(this, yv7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        xxa xxaVar = this.d;
        if (xxaVar != null) {
            xxaVar.d();
            this.d = null;
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.add(this.x0);
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.remove(this.x0);
        }
    }

    public final boolean p() {
        if (!this.i0) {
            Boolean bool = this.E0;
            if (bool == null) {
                if (!this.D0) {
                    return false;
                }
                return true;
            } else if (!bool.booleanValue()) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final void q() {
        if (!this.U0) {
            super.dismiss();
            this.U0 = true;
        }
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        int i;
        WindowInsets windowInsets3;
        d0g d0gVar = g0g.h(view, windowInsets).a;
        dx5 f = d0gVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        dx5 f2 = d0gVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = nm.X(getContext());
            if (X != null && X.getWindow() != null) {
                windowInsets3 = X.getWindow().getDecorView().getRootWindowInsets();
            } else {
                windowInsets3 = null;
            }
            if (windowInsets3 != null) {
                rect.set(Math.max(rect.left, windowInsets3.getStableInsetLeft()), Math.max(rect.top, windowInsets3.getStableInsetTop()), Math.max(rect.right, windowInsets3.getStableInsetRight()), Math.max(rect.bottom, windowInsets3.getStableInsetBottom()));
            }
        }
        if (i2 <= 29) {
            int i3 = rect.top;
            Context context = getContext();
            Typeface typeface = nm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = d0gVar.f(8).d;
        if (i4 > rect.bottom && i4 > nm.M(20.0f)) {
            this.r = i4;
        } else {
            this.r = 0;
        }
        I();
        if (i2 >= 30) {
            windowInsets2 = WindowInsets.CONSUMED;
            return windowInsets2;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    @Override
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            ?? r5 = 0;
            this.E0 = null;
            TLObject tLObject = this.A0.q;
            if (tLObject instanceof s2d) {
                s2d s2dVar = (s2d) tLObject;
                this.O = s2dVar.query_id;
                str = s2dVar.url;
                z = s2dVar.same_origin;
                this.E0 = Boolean.valueOf(s2dVar.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(s2dVar.fullscreen, !z2, this.j0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.J0) {
                sy6 e0 = sy6.e0(this.L);
                long j = this.A0.c;
                qzc b2 = e0.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null && b2.bot) {
                    if (e0.getUserConfig().K != 0) {
                        i = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().K);
                    } else {
                        i = 60;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= e0.p1.size()) {
                            break;
                        }
                        tsc tscVar = (tsc) e0.p1.get(i2);
                        if (tscVar.peer.user_id == j) {
                            r5 = tscVar;
                            break;
                        }
                        i2++;
                    }
                    if (r5 == 0) {
                        r5 = new TLObject();
                        ?? tLObject2 = new TLObject();
                        r5.peer = tLObject2;
                        tLObject2.user_id = j;
                        e0.p1.add(r5);
                    }
                    r5.rating = Math.exp(i / e0.getMessagesController().X2) + r5.rating;
                    Collections.sort(e0.p1, new uf6((byte) 8));
                    if (e0.p1.size() > 20) {
                        rh4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new jx6(e0, j, 2, r5.rating));
                    e0.getNotificationCenter().k(yv7.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            nm.i3(this.y0, max);
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        E(true);
        my0 my0Var = this.f;
        my0Var.setAlpha(0.0f);
        my0Var.addOnLayoutChangeListener(new zx0(this, (byte) 0));
        super.show();
        this.U0 = false;
        e1.add(this);
    }

    public final void t(boolean z) {
        if (this.H0 == z) {
            return;
        }
        this.H0 = z;
        if (this.d1) {
            int i = g1;
            if (z) {
                g1 = i + 1;
            } else {
                g1 = i - 1;
            }
        }
        if (g1 > 0) {
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            qzc b2 = gj7.w1(this.L).b2(Long.valueOf(this.M));
            if (b2 != null) {
                str = hx2.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = str;
            zeVar.X = ki6.M0(2131752860, null);
            alertDialog$Builder.j(ki6.M0(2131752859, null), new nx0(this));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.show();
            ((TextView) zeVar.d(-1)).setTextColor(aje.u0(aje.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny0.w():void");
    }

    public final void x(e eVar, zwf zwfVar) {
        boolean z;
        qzc b2;
        CharSequence charSequence;
        rzc c2;
        qzc qzcVar;
        r6 r6Var;
        ky0 ky0Var;
        ppb ppbVar;
        r6 r6Var2;
        boolean z2;
        boolean z3;
        p5c q1;
        p5c n1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.A0 = zwfVar;
        int i = zwfVar.a;
        this.L = i;
        this.N = zwfVar.b;
        this.M = zwfVar.c;
        this.P = zwfVar.h;
        this.Q = zwfVar.i;
        String str = zwfVar.e;
        this.R = str;
        if (zwfVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = gj7.w1(i).b2(Long.valueOf(this.M));
            charSequence = n6f.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(20.0f));
            charSequence = nz3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        ky0 ky0Var2 = this.b0;
        ky0Var2.setTitle(charSequence);
        if (z) {
            c2 = null;
        } else {
            c2 = gj7.w1(this.L).c2(this.M);
        }
        wie wieVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (qzcVar = c2.user) != null && qzcVar.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            cke.x(ky0Var2.getTitleTextView(), this.Q0, aje.xi, wieVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            ky0Var2.getTitleTextView().setDrawablePadding(nm.M(2.0f));
            ky0Var2.getTitleTextView().i(new xm5(this, (byte) 2));
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            if (z) {
                r = zwfVar.e;
            } else {
                r = n6f.r(b2);
            }
            if (b2 != null && b2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            ur0Var.a0 = new qfe(r, 13.0f, nm.o());
            if (!z6) {
                ur0Var.b0 = null;
                ur0Var.c0 = null;
            } else {
                ur0Var.b0 = ur0Var.getContext().getResources().getDrawable(2131232831).mutate();
                ur0Var.c0 = ur0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        r6 y = ky0Var2.y();
        y.removeAllViews();
        ArrayList<ppb> arrayList = sy6.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                ppb ppbVar2 = arrayList.get(i2);
                i2++;
                ppbVar = ppbVar2;
                r6Var = y;
                ky0Var = ky0Var2;
                if (ppbVar.bot_id == this.M) {
                    break;
                }
                y = r6Var;
                ky0Var2 = ky0Var;
            } else {
                r6Var = y;
                ky0Var = ky0Var2;
                ppbVar = null;
                break;
            }
        }
        if (!this.J0 && !z) {
            if (c2 != null) {
                oqb oqbVar = c2.bot_info;
                if (oqbVar != null && (botappsettings = oqbVar.app_settings) != null) {
                    z4 = false;
                    g(botappsettings, false);
                } else {
                    z4 = false;
                }
                z5 = true;
            } else {
                z4 = false;
                z5 = true;
                gj7.w1(this.L).k3(b2, 0, true, new px0(this, (byte) 1));
            }
            if (zwfVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(2131296494, 2131230875);
        } else {
            r6Var2 = r6Var;
        }
        tr0 tr0Var = new tr0(getContext());
        this.f0 = tr0Var;
        r7 c = r6Var2.c(0, tr0Var);
        this.e0 = c;
        c.setOnClickListener(new rx0(this, (byte) 1));
        ky0Var.setActionBarMenuOnItemClick(new xx0(this, (byte) 0));
        JSONObject u = u(wieVar, false);
        fy0 fy0Var = this.H;
        fy0Var.setBotUser(b2);
        if (!z) {
            fy0Var.p(this.L, this.M);
            qzc qzcVar2 = zwfVar.m;
            if (ppbVar != null && ppbVar.show_in_side_menu) {
                sy6.e0(this.L);
                if (!sy6.C0(sy6.i2 ? 1 : 0, this.M)) {
                    if (qzcVar2 == null) {
                        qzcVar2 = gj7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (qzcVar2 != null && qzcVar2.photo != null) {
                        og4.I(this.L);
                        if (!og4.M(qzcVar2.photo.photo_small, null, true, true).exists()) {
                            sy6.e0(this.L).o1(yt5.l(this.L, 1, qzcVar2), 0);
                        }
                    }
                }
            }
        }
        if (zwfVar.q != null) {
            s();
            return;
        }
        int i3 = zwfVar.g;
        int i4 = yv7.B1;
        switch (i3) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(this.L).n1(this.N);
                tLMethod.bot = gj7.w1(this.L).s1(this.M);
                tLMethod.platform = "android";
                tLMethod.compact = zwfVar.o;
                tLMethod.fullscreen = zwfVar.p;
                String str2 = zwfVar.f;
                if (str2 != null) {
                    tLMethod.url = str2;
                }
                if (this.P != 0) {
                    vfa.B(this.L);
                    int i5 = this.P;
                    t6c t6cVar = new t6c();
                    t6cVar.reply_to_msg_id = i5;
                    tLMethod.reply_to = t6cVar;
                    if (this.Q != 0) {
                        t6cVar.monoforum_peer_id = gj7.w1(this.L).n1(this.Q);
                        tLMethod.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    t6c t6cVar2 = new t6c();
                    tLMethod.reply_to = t6cVar2;
                    t6cVar2.monoforum_peer_id = gj7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod, new jx0(this, (byte) 4));
                yv7.f(this.L).b(this, i4);
                return;
            case 1:
                ?? tLMethod2 = new TLMethod();
                if ((zwfVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.from_switch_webview = z2;
                tLMethod2.bot = gj7.w1(this.L).s1(this.M);
                tLMethod2.platform = "android";
                if ((zwfVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod2.from_side_menu = z3;
                tLMethod2.compact = zwfVar.o;
                tLMethod2.fullscreen = zwfVar.p;
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod2.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                if (!TextUtils.isEmpty(zwfVar.f)) {
                    tLMethod2.url = zwfVar.f;
                }
                if (!TextUtils.isEmpty(zwfVar.l)) {
                    tLMethod2.start_param = zwfVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod2, new jx0(this, (byte) 3));
                return;
            case 2:
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = gj7.w1(this.L).s1(this.M);
                tLMethod3.peer = gj7.w1(this.L).n1(this.M);
                tLMethod3.platform = "android";
                tLMethod3.compact = zwfVar.o;
                tLMethod3.fullscreen = zwfVar.p;
                tLMethod3.url = zwfVar.f;
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod3.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod3, new jx0(this, (byte) 2));
                yv7.f(this.L).b(this, i4);
                return;
            case 3:
                ?? tLMethod4 = new TLMethod();
                ?? tLObject4 = new TLObject();
                iqb iqbVar = zwfVar.j;
                tLObject4.id = iqbVar.id;
                tLObject4.access_hash = iqbVar.access_hash;
                tLMethod4.app = tLObject4;
                tLMethod4.write_allowed = zwfVar.k;
                tLMethod4.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    if (yv1Var.i() != null) {
                        q1 = gj7.q1(yv1Var.i());
                    } else {
                        q1 = gj7.o1(yv1Var.e);
                    }
                } else {
                    q1 = gj7.q1(zwfVar.m);
                }
                tLMethod4.peer = q1;
                tLMethod4.compact = zwfVar.o;
                tLMethod4.fullscreen = zwfVar.p;
                if (!TextUtils.isEmpty(zwfVar.l)) {
                    tLMethod4.start_param = zwfVar.l;
                }
                if (u != null) {
                    ?? tLObject5 = new TLObject();
                    tLMethod4.theme_params = tLObject5;
                    tLObject5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod4, new jx0(this, (byte) 5), 66);
                return;
            case 4:
                ?? tLMethod5 = new TLMethod();
                tLMethod5.bot = gj7.w1(this.L).s1(zwfVar.c);
                tLMethod5.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar;
                    if (yv1Var2.i() != null) {
                        n1 = gj7.q1(yv1Var2.i());
                    } else {
                        n1 = gj7.o1(yv1Var2.e);
                    }
                } else {
                    n1 = gj7.w1(this.L).n1(zwfVar.b);
                }
                tLMethod5.peer = n1;
                tLMethod5.compact = zwfVar.o;
                tLMethod5.fullscreen = zwfVar.p;
                if (!TextUtils.isEmpty(zwfVar.l)) {
                    tLMethod5.start_param = zwfVar.l;
                }
                if (u != null) {
                    ?? tLObject6 = new TLObject();
                    tLMethod5.theme_params = tLObject6;
                    tLObject6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod5, new jx0(this, (byte) 0), 66);
                return;
            case 5:
                ?? tLMethod6 = new TLMethod();
                tLMethod6.platform = "android";
                tLMethod6.query_id = zwfVar.d;
                if (u != null) {
                    ?? tLObject7 = new TLObject();
                    tLMethod6.theme_params = tLObject7;
                    tLObject7.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod6, new lc((byte) 0), new d(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    fy0Var.q(this.L, zwfVar.f, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        final int i3 = this.V;
        aje.a(0.35f, -0.1f, i);
        final ix0 ix0Var = new ix0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        wie wieVar = this.J;
        ix0Var.m((SparseIntArray) ix0Var.b, i2, wieVar);
        this.Z = z;
        if (ro2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        ix0Var.m((SparseIntArray) ix0Var.c, i4, wieVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(h63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = ro2.f(floatValue, i3, i);
                    ny0 ny0Var = ny0.this;
                    ny0Var.V = f;
                    ny0Var.h();
                    my0 my0Var = ny0Var.f;
                    my0Var.invalidate();
                    ky0 ky0Var = ny0Var.b0;
                    ky0Var.setBackgroundColor(ny0Var.V);
                    ix0 ix0Var2 = ix0Var;
                    ix0Var2.j(ky0Var, floatValue);
                    ny0Var.a = ix0Var2.c(aje.rj);
                    my0Var.invalidate();
                }
            });
            duration.addListener(new dy0(this, i3, i, ix0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            my0 my0Var = this.f;
            my0Var.invalidate();
            int i5 = this.V;
            ky0 ky0Var = this.b0;
            ky0Var.setBackgroundColor(i5);
            ix0Var.j(ky0Var, 1.0f);
            this.a = ix0Var.c(aje.rj);
            my0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.d1 == z) {
            return;
        }
        this.d1 = z;
        boolean z2 = this.H0;
        if (z) {
            if (z2) {
                g1++;
            }
        } else if (z2) {
            g1--;
        }
        if (g1 > 0) {
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
