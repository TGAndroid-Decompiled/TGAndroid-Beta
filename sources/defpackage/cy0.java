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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cy0 extends Dialog implements ss7, jz0 {
    public static final HashSet e1 = new HashSet();
    public static final hpa f1;
    public static int g1;
    public m8g A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public ft0 G0;
    public final ux0 H;
    public boolean H0;
    public final ay0 I;
    public cz0 I0;
    public final wue J;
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
    public hve P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public wx5 S0;
    public final Paint T;
    public zq0 T0;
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
    public final zx0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public hx c1;
    public ata d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final by0 f;
    public lr0 f0;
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
    public final yx0 q0;
    public int r;
    public final mr0 r0;
    public final dz0 s;
    public c41 s0;
    public yq0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final zy0 w;
    public boolean w0;
    public final tx0 x;
    public final g58 x0;
    public final FrameLayout.LayoutParams y;
    public final bx0 y0;
    public int z0;

    static {
        hpa hpaVar = new hpa(new jn0((byte) 10), new jn0((byte) 11));
        hpaVar.c = 100.0f;
        f1 = hpaVar;
        g1 = 0;
    }

    public cy0(Context context, wue wueVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        dz0 dz0Var;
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
        this.y0 = new bx0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = wueVar;
        int v0 = ave.v0(null, ave.rj, false);
        this.b = v0;
        this.a = v0;
        tx0 tx0Var = new tx0((byte) 0, context, this);
        this.x = tx0Var;
        tx0Var.setAllowFullSizeSwipe(true);
        tx0Var.setShouldWaitWebViewScroll(true);
        int i = ave.X5;
        ux0 ux0Var = new ux0(this, context, wueVar, ave.u0(i, wueVar), (byte) 0);
        this.H = ux0Var;
        ux0Var.setOnVerifiedAge(this.P0);
        ux0Var.setDelegate(new xx0(this, context, wueVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = ave.u0(i, wueVar);
        int u0 = ave.u0(ave.U6, wueVar);
        this.W = u0;
        pm.t3(this, u0, false, null);
        by0 by0Var = new by0(this, context);
        this.f = by0Var;
        by0Var.setDelegate(new dx0(this, (byte) 0));
        FrameLayout.LayoutParams e = g2i.e(-1, -1, 49);
        this.y = e;
        by0Var.addView(tx0Var, e);
        yx0 yx0Var = new yx0(this, getContext(), wueVar);
        this.q0 = yx0Var;
        yx0Var.setOnButtonClickListener(new ex0(this, (byte) 0));
        yx0Var.setOnResizeListener(new bx0(this, (byte) 3));
        by0Var.addView(yx0Var, g2i.e(-1, -2, 81));
        mr0 mr0Var = new mr0(getContext());
        this.r0 = mr0Var;
        mr0Var.setAlpha(0.0f);
        mr0Var.setVisibility(8);
        if (!gg7.w1(this.L).r4.X1.f && oia.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = tx0Var.getRenderNode();
        } else {
            obj = null;
        }
        mr0Var.setParentRenderNode(obj);
        by0Var.addView(mr0Var, g2i.e(-1, -1, 119));
        mr0Var.setOnCloseClickListener(new bx0(this, (byte) 4));
        mr0Var.setOnCollapseClickListener(new bx0(this, (byte) 5));
        mr0Var.setOnMenuClickListener(new bx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = g2i.e(-1, 200, 55);
        this.v0 = e2;
        by0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, wueVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new mx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = g2i.e(-1, -2, 49);
        this.c0 = e3;
        by0Var.addView((View) aVar, e3);
        ?? g22Var = new g22(context, wueVar);
        this.I = g22Var;
        by0Var.addView((View) g22Var, g2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ux0Var.setWebViewProgressListener(new lx(this, (byte) 1));
        tx0Var.addView(ux0Var, g2i.c(-1.0f, -1));
        tx0Var.setScrollListener(new bx0(this, (byte) 7));
        tx0Var.setScrollEndListener(new bx0(this, (byte) 8));
        tx0Var.setDelegate(new cx0(this));
        tx0Var.setIsKeyboardVisible(new cx0(this));
        g58 g58Var = new g58(context);
        this.x0 = g58Var;
        by0Var.addView(g58Var, g2i.c(-1.0f, -1));
        setContentView(by0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            dz0Var = launchActivity.P();
        } else {
            dz0Var = null;
        }
        this.s = dz0Var;
        if (dz0Var != null) {
            ct0 ct0Var = new ct0(by0Var, (byte) 6);
            bx0 bx0Var = new bx0(this, (byte) 2);
            dz0Var.M.add(ct0Var);
            dz0Var.N.add(bx0Var);
            this.w = new zy0(dz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        mkb mkbVar;
        ArrayList<mkb> arrayList = cw6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                mkb mkbVar2 = arrayList.get(i2);
                i2++;
                mkb mkbVar3 = mkbVar2;
                if (mkbVar3.bot_id == j) {
                    mkbVar = mkbVar3;
                    break;
                }
            } else {
                mkbVar = null;
                break;
            }
        }
        if (mkbVar == null) {
            return;
        }
        String a0 = rf6.a0(null, null, 2131752945, mkbVar.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = rf6.M0(2131752944, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(a0);
        alertDialog$Builder.j(rf6.M0(2131747363, null), new zg(i, j, mkbVar, runnable));
        qp8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(wue wueVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = ave.s(-16777216, ave.u0(ave.b5, wueVar));
            zjf zjfVar = new zjf() {
                @Override
                public final Object a(Object obj) {
                    int s2 = ave.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", zjfVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", zjfVar.a(Integer.valueOf(ave.u0(ave.X5, wueVar))));
            int i = ave.U6;
            jSONObject.put("secondary_bg_color", zjfVar.a(Integer.valueOf(ave.u0(i, wueVar))));
            jSONObject.put("text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.A6, wueVar))));
            jSONObject.put("hint_color", zjfVar.a(Integer.valueOf(ave.u0(ave.B6, wueVar))));
            jSONObject.put("link_color", zjfVar.a(Integer.valueOf(ave.u0(ave.D6, wueVar))));
            jSONObject.put("button_color", zjfVar.a(Integer.valueOf(ave.u0(ave.xi, wueVar))));
            jSONObject.put("button_text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.Bi, wueVar))));
            jSONObject.put("header_bg_color", zjfVar.a(Integer.valueOf(ave.u0(ave.m8, wueVar))));
            jSONObject.put("accent_text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.k6, wueVar))));
            jSONObject.put("section_header_text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.F6, wueVar))));
            jSONObject.put("subtitle_text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.t6, wueVar))));
            jSONObject.put("destructive_text_color", zjfVar.a(Integer.valueOf(ave.u0(ave.j7, wueVar))));
            jSONObject.put("section_separator_color", zjfVar.a(Integer.valueOf(ave.u0(ave.X6, wueVar))));
            jSONObject.put("bottom_bar_bg_color", zjfVar.a(Integer.valueOf(ave.u0(i, wueVar))));
            return jSONObject;
        } catch (Exception e) {
            qe4.g(e, true);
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
            duration.setInterpolator(t43.f);
            this.X0.addUpdateListener(new zw0(this, color, i, (byte) 0));
            this.X0.addListener(new so(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        hx hxVar = this.c1;
        if (hxVar != null) {
            if (pm.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            hxVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            tx0 tx0Var = this.x;
            if (tx0Var != null) {
                tx0Var.setFullSize(p());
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
        if (z3 && !gg7.w1(this.L).r4.X1.f && oia.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mr0 mr0Var = this.r0;
        if (mr0Var != null) {
            mz mzVar = mr0Var.e0;
            pm.r(mzVar);
            mr0Var.Q = z;
            if (!z2) {
                mr0Var.R.g(z, true);
            }
            mr0Var.invalidate();
            if (z) {
                pm.i3(mzVar, 2500L);
            }
            mr0 mr0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            mr0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (pm.S1() && !pm.E && !pm.R1()) {
                int i2 = pm.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -pm.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -pm.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + pm.m) - pm.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
            tx0 tx0Var = this.x;
            ata ataVar = tx0Var.w;
            if (ataVar != null) {
                ataVar.d();
            }
            ata ataVar2 = tx0Var.K;
            if (ataVar2 != null) {
                ataVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            tx0 tx0Var2 = this.x;
            if (z) {
                tx0Var2.setTopActionBarOffsetY(-pm.M(24.0f));
            } else {
                tx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - pm.M(24.0f));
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
            this.x.setTranslationY(pm.V1(f4, f6, this.l0));
            this.x.setTranslationX(pm.V1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(pm.V1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new px0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new qx0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(t43.h);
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
        zx0 zx0Var = this.b0;
        if (z) {
            i = 8;
        }
        zx0Var.setVisibility(i);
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
        yx0 yx0Var = this.q0;
        Paint paint = yx0Var.a;
        yx0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            yx0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t43.f);
            duration.addUpdateListener(new zw0(this, i2, i, (byte) 1));
            duration.addListener(new rx0(this, i2, i, (byte) 0));
            duration.start();
        }
        pm.t3(this, this.W, false, null);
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
        ofFloat.addListener(new a8(this, z, (byte) 7));
        this.W0.addUpdateListener(new ax0(this, (byte) 0));
        this.W0.setInterpolator(t43.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = ave.A6;
            wue wueVar = this.J;
            int u0 = ave.u0(i, wueVar);
            zx0 zx0Var = this.b0;
            zx0Var.setTitleColor(u0);
            zx0Var.L(ave.u0(i, wueVar), false);
            zx0Var.K(ave.u0(ave.o8, wueVar), false);
            zx0Var.M(ave.u0(ave.A8, wueVar), false);
            zx0Var.N(ave.u0(ave.y8, wueVar), false, false);
            zx0Var.N(ave.u0(ave.z8, wueVar), true, false);
            zx0Var.O(ave.u0(ave.C5, wueVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        c41 c41Var;
        boolean z;
        ar0 c = ar0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        zq0 zq0Var = c.f;
        boolean z2 = true;
        if (zq0Var == null) {
            c41 c41Var2 = this.s0;
            if (c41Var2 != null) {
                c41Var2.b();
                this.s0 = null;
            }
        } else if ((zq0Var.c() && !zq0Var.l) || zq0Var.k) {
            if (this.T0 != zq0Var && (c41Var = this.s0) != null) {
                c41Var.b();
                this.s0 = null;
            }
            c41 c41Var3 = this.s0;
            if (c41Var3 == null || !c41Var3.m) {
                this.T0 = zq0Var;
                yq0 yq0Var = new yq0(getContext(), this.J);
                this.t0 = yq0Var;
                c41 f = c41.f(this.u0, yq0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(zq0Var)) {
                this.s0 = null;
            }
            zq0Var.k = false;
            zq0Var.l = true;
        } else {
            yq0 yq0Var2 = this.t0;
            if (yq0Var2 != null) {
                this.T0 = zq0Var;
                if (yq0Var2.g(zq0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            zq0 zq0Var2 = (zq0) entry.getKey();
            c8Var.setText(zq0Var2.c);
            if (!zq0Var2.c()) {
                c8Var.setSubtext(pm.j0(zq0Var2.g, false, false));
            } else {
                Pair b = zq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(pm.j0(((Long) obj).longValue(), false, false) + " / " + pm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(pm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (zq0Var2.c()) {
                c8Var.setRightIcon(2131232111);
                c8Var.b.setPadding(0, 0, pm.M(32.0f), 0);
            } else if (zq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, zq0Var2, (byte) 25));
        }
        lr0 lr0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((zq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (lr0Var.e != z) {
            lr0Var.e = z;
            lr0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((zq0) obj3).c()) {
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
        yq0 yq0Var = this.t0;
        if (yq0Var == null) {
            return;
        }
        if (this.i0) {
            yq0Var.setArrow(pm.Y1(this.k0, pm.M(24.0f), pm.M(26.0f)));
        } else if (this.c > 0.5f) {
            yq0Var.setArrow(pm.M(24.0f));
        } else {
            yq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        mr0 mr0Var = this.r0;
        Rect rect = this.n;
        mr0Var.setInsets(rect);
        boolean z = this.i0;
        ux0 ux0Var = this.H;
        by0 by0Var = this.f;
        yx0 yx0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (yx0Var != null && yx0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (yx0Var != null && yx0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = pm.M(46.0f);
            ux0Var.N(rect2, false);
            ux0Var.M(M, false);
            by0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            ux0Var.N(new Rect(0, 0, 0, 0), false);
            ux0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            dz0 dz0Var = this.s;
            if (dz0Var != null) {
                i = dz0Var.L;
            } else {
                i = 0;
            }
            by0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = pm.M(24.0f);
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
        tx0 tx0Var = this.x;
        if (!z3) {
            tx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                tx0Var.setTopActionBarOffsetY(-pm.M(24.0f));
            } else {
                tx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + pm.m) - pm.M(24.0f));
            }
            tx0Var.setSwipeOffsetAnimationDisallowed(false);
            tx0Var.c();
            tx0Var.invalidate();
            tx0Var.requestLayout();
        }
        if (tx0Var != null) {
            tx0Var.setFullSize(p());
        }
        yx0Var.requestLayout();
        by0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        mr0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (pm.S1() || en2.h(ave.v0(null, ave.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        by0 by0Var = this.f;
        int systemUiVisibility = by0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        by0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        sw0 webView;
        ux0 ux0Var = this.H;
        if (ux0Var == null || (webView = ux0Var.getWebView()) == null) {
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
            by0 by0Var = this.f;
            if (z) {
                attributes.flags |= i;
                yx0 yx0Var = this.q0;
                if ((yx0Var == null || yx0Var.getTotalHeight() <= 0) && !by0Var.b0) {
                    by0Var.setSystemUiVisibility(by0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            by0Var.setSystemUiVisibility(by0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final cz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        cz0 cz0Var = new cz0();
        cz0Var.q = this.V;
        cz0Var.p = this.z0;
        cz0Var.n = this.Z;
        cz0Var.o = this.a0;
        cz0Var.r = this.U.getColor();
        cz0Var.a = this.A0;
        boolean z4 = false;
        ux0 ux0Var = this.H;
        if (ux0Var != null && ux0Var.R) {
            z = true;
        } else {
            z = false;
        }
        cz0Var.t = z;
        cz0Var.D = ave.I.o();
        sw0 sw0Var = null;
        if (ux0Var != null) {
            str = ux0Var.getUrlLoaded();
        } else {
            str = null;
        }
        cz0Var.x = str;
        if (ux0Var != null && ux0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cz0Var.e = z2;
        if (ux0Var != null) {
            str2 = ux0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        cz0Var.f = str2;
        tx0 tx0Var = this.x;
        if ((tx0Var == null || tx0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        cz0Var.j = z3;
        cz0Var.z = this.i0;
        cz0Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        cz0Var.B = booleanValue;
        if (tx0Var != null) {
            f = tx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        cz0Var.k = f;
        cz0Var.C = this.F0;
        cz0Var.u = this.B0;
        cz0Var.y = this.w0;
        cz0Var.v = this.g0;
        if (tx0Var == null || tx0Var.Q) {
            z4 = true;
        }
        cz0Var.l = z4;
        cz0Var.w = this.q0.e;
        cz0Var.s = this.W;
        ft0 ft0Var = this.G0;
        if (ft0Var != null) {
            ft0Var.b();
        }
        cz0Var.K = this.G0;
        if (ux0Var != null) {
            sw0Var = ux0Var.getWebView();
        }
        if (sw0Var != null) {
            ux0Var.J();
            cz0Var.b = sw0Var;
            cz0Var.d = ux0Var.getBotProxy();
            cz0Var.g = sw0Var.getWidth();
            cz0Var.h = sw0Var.getHeight();
            sw0Var.onPause();
        }
        boolean z5 = this.a1;
        cz0Var.G = z5;
        if (z5) {
            cz0Var.H = this.b1;
        }
        cz0Var.L = this.H0;
        this.I0 = cz0Var;
        return cz0Var;
    }

    @Override
    public final kz0 mo24d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == ws7.w4) {
            this.f.invalidate();
            this.H.n.b(ave.u0(ave.X5, this.J), 153);
            F();
            J();
        } else if (i == ws7.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return en2.f(this.V0, i, this.W);
    }

    public final void g(klb klbVar, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (klbVar != null) {
            boolean o = ave.I.o();
            int i6 = klbVar.flags;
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
                    i5 = klbVar.header_dark_color;
                } else {
                    i5 = klbVar.header_color;
                }
                y(i5 | (-16777216), true, z);
            }
            if (z2) {
                if (o) {
                    i3 = klbVar.background_dark_color;
                } else {
                    i3 = klbVar.background_color;
                }
                A(i3 | (-16777216), z);
                if (o) {
                    i4 = klbVar.background_dark_color;
                } else {
                    i4 = klbVar.background_color;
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
        by0 by0Var = this.f;
        if (by0Var != null) {
            by0Var.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            hx hxVar = new hx(getContext());
            this.c1 = hxVar;
            this.x.addView(hxVar, g2i.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new gx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            pm.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(xy0 xy0Var) {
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
        pm.r(this.y0);
        ws7.f(this.L).n(this, ws7.B1);
        ws7.f(this.L).n(this, ws7.Q3);
        ws7.e().n(this, ws7.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            ata ataVar = this.d;
            if (ataVar != null) {
                ataVar.m.i = 0.0d;
                ataVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            yx0 yx0Var = this.q0;
            if (yx0Var != null) {
                yx0Var.animate().translationY(yx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(t43.h).start();
            }
            this.H.f();
            tx0 tx0Var = this.x;
            int height = tx0Var.getHeight();
            if (yx0Var != null) {
                i = yx0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = pm.M(200.0f);
            } else {
                i2 = 0;
            }
            tx0Var.e(J + i2, true, new bx0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        if (ownerActivity == null) {
            return pm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        m8g m8gVar = this.A0;
        if (m8gVar != null && m8gVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            ata ataVar = new ata(this, f1);
            bta btaVar = new bta();
            btaVar.b(1200.0f);
            btaVar.a(1.0f);
            ataVar.m = btaVar;
            this.d = ataVar;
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
        yx0 yx0Var;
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
            uh.d(attributes, 1);
        }
        if (this.i0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        by0 by0Var = this.f;
        by0Var.setFitsSystemWindows(true);
        by0Var.setSystemUiVisibility(1792);
        by0Var.setOnApplyWindowInsetsListener(new jx0(this, (byte) 0));
        if (this.i0 && ((yx0Var = this.q0) == null || yx0Var.getTotalHeight() <= 0)) {
            by0Var.setSystemUiVisibility(by0Var.getSystemUiVisibility() | 2);
        } else {
            by0Var.setSystemUiVisibility(by0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (en2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            pm.n3(this, z);
        }
        ws7.e().b(this, ws7.w4);
        ws7.f(this.L).b(this, ws7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        ata ataVar = this.d;
        if (ataVar != null) {
            ataVar.d();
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
        nbg nbgVar = qbg.h(view, windowInsets).a;
        ut5 f = nbgVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        ut5 f2 = nbgVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = pm.X(getContext());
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
            Typeface typeface = pm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = nbgVar.f(8).d;
        if (i4 > rect.bottom && i4 > pm.M(20.0f)) {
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
            qe4.g(e, true);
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
            if (tLObject instanceof odd) {
                odd oddVar = (odd) tLObject;
                this.O = oddVar.query_id;
                str = oddVar.url;
                z = oddVar.same_origin;
                this.E0 = Boolean.valueOf(oddVar.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(oddVar.fullscreen, !z2, this.j0);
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
                cw6 e0 = cw6.e0(this.L);
                long j = this.A0.c;
                s8d b2 = e0.getMessagesController().b2(Long.valueOf(j));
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
                        v1d v1dVar = (v1d) e0.p1.get(i2);
                        if (v1dVar.peer.user_id == j) {
                            r5 = v1dVar;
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
                    Collections.sort(e0.p1, new ic6((byte) 11));
                    if (e0.p1.size() > 20) {
                        of4.w(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new uu6(e0, j, 2, r5.rating));
                    e0.getNotificationCenter().k(ws7.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            pm.i3(this.y0, max);
            tx0 tx0Var = this.x;
            if (tx0Var != null) {
                tx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!pm.O1(getContext())) {
            return;
        }
        E(true);
        by0 by0Var = this.f;
        by0Var.setAlpha(0.0f);
        by0Var.addOnLayoutChangeListener(new ox0(this, (byte) 0));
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
            pm.h2(n());
        } else {
            pm.P3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            s8d b2 = gg7.w1(this.L).b2(Long.valueOf(this.M));
            if (b2 != null) {
                str = uv2.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = str;
            bfVar.X = rf6.M0(2131752860, null);
            alertDialog$Builder.j(rf6.M0(2131752859, null), new cx0(this));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.show();
            ((TextView) bfVar.d(-1)).setTextColor(ave.u0(ave.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy0.w():void");
    }

    public final void x(e eVar, m8g m8gVar) {
        boolean z;
        s8d b2;
        CharSequence charSequence;
        t8d c2;
        s8d s8dVar;
        t6 t6Var;
        zx0 zx0Var;
        mkb mkbVar;
        t6 t6Var2;
        boolean z2;
        boolean z3;
        h4c q1;
        h4c n1;
        boolean z4;
        boolean z5;
        klb klbVar;
        String r;
        boolean z6;
        this.A0 = m8gVar;
        int i = m8gVar.a;
        this.L = i;
        this.N = m8gVar.b;
        this.M = m8gVar.c;
        this.P = m8gVar.h;
        this.Q = m8gVar.i;
        String str = m8gVar.e;
        this.R = str;
        if (m8gVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = gg7.w1(i).b2(Long.valueOf(this.M));
            charSequence = iif.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(20.0f));
            charSequence = wx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        zx0 zx0Var2 = this.b0;
        zx0Var2.setTitle(charSequence);
        if (z) {
            c2 = null;
        } else {
            c2 = gg7.w1(this.L).c2(this.M);
        }
        wue wueVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (s8dVar = c2.user) != null && s8dVar.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            bwe.x(zx0Var2.getTitleTextView(), this.Q0, ave.xi, wueVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            zx0Var2.getTitleTextView().setDrawablePadding(pm.M(2.0f));
            zx0Var2.getTitleTextView().i(new vj5(this, (byte) 2));
        }
        mr0 mr0Var = this.r0;
        if (mr0Var != null) {
            if (z) {
                r = m8gVar.e;
            } else {
                r = iif.r(b2);
            }
            if (b2 != null && b2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            mr0Var.a0 = new ore(r, 13.0f, pm.o());
            if (!z6) {
                mr0Var.b0 = null;
                mr0Var.c0 = null;
            } else {
                mr0Var.b0 = mr0Var.getContext().getResources().getDrawable(2131232831).mutate();
                mr0Var.c0 = mr0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        t6 y = zx0Var2.y();
        y.removeAllViews();
        ArrayList<mkb> arrayList = cw6.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                mkb mkbVar2 = arrayList.get(i2);
                i2++;
                mkbVar = mkbVar2;
                t6Var = y;
                zx0Var = zx0Var2;
                if (mkbVar.bot_id == this.M) {
                    break;
                }
                y = t6Var;
                zx0Var2 = zx0Var;
            } else {
                t6Var = y;
                zx0Var = zx0Var2;
                mkbVar = null;
                break;
            }
        }
        if (!this.J0 && !z) {
            if (c2 != null) {
                qlb qlbVar = c2.bot_info;
                if (qlbVar != null && (klbVar = qlbVar.app_settings) != null) {
                    z4 = false;
                    g(klbVar, false);
                } else {
                    z4 = false;
                }
                z5 = true;
            } else {
                z4 = false;
                z5 = true;
                gg7.w1(this.L).i3(b2, 0, true, new ex0(this, (byte) 1));
            }
            if (m8gVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            t6Var2 = t6Var;
            t6Var2.a(2131296494, 2131230875);
        } else {
            t6Var2 = t6Var;
        }
        lr0 lr0Var = new lr0(getContext());
        this.f0 = lr0Var;
        t7 c = t6Var2.c(0, lr0Var);
        this.e0 = c;
        c.setOnClickListener(new gx0(this, (byte) 1));
        zx0Var.setActionBarMenuOnItemClick(new mx0(this, (byte) 0));
        JSONObject u = u(wueVar, false);
        ux0 ux0Var = this.H;
        ux0Var.setBotUser(b2);
        if (!z) {
            ux0Var.p(this.L, this.M);
            s8d s8dVar2 = m8gVar.m;
            if (mkbVar != null && mkbVar.show_in_side_menu) {
                cw6.e0(this.L);
                if (!cw6.C0(cw6.i2 ? 1 : 0, this.M)) {
                    if (s8dVar2 == null) {
                        s8dVar2 = gg7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (s8dVar2 != null && s8dVar2.photo != null) {
                        le4.I(this.L);
                        if (!le4.M(s8dVar2.photo.photo_small, null, true, true).exists()) {
                            cw6.e0(this.L).o1(tq5.l(this.L, 1, s8dVar2), 0);
                        }
                    }
                }
            }
        }
        if (m8gVar.q != null) {
            s();
            return;
        }
        int i3 = m8gVar.g;
        int i4 = ws7.B1;
        switch (i3) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(this.L).n1(this.N);
                tLMethod.bot = gg7.w1(this.L).s1(this.M);
                tLMethod.platform = "android";
                tLMethod.compact = m8gVar.o;
                tLMethod.fullscreen = m8gVar.p;
                String str2 = m8gVar.f;
                if (str2 != null) {
                    tLMethod.url = str2;
                }
                if (this.P != 0) {
                    hba.B(this.L);
                    int i5 = this.P;
                    l5c l5cVar = new l5c();
                    l5cVar.reply_to_msg_id = i5;
                    tLMethod.reply_to = l5cVar;
                    if (this.Q != 0) {
                        l5cVar.monoforum_peer_id = gg7.w1(this.L).n1(this.Q);
                        tLMethod.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    l5c l5cVar2 = new l5c();
                    tLMethod.reply_to = l5cVar2;
                    l5cVar2.monoforum_peer_id = gg7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod, new yw0(this, (byte) 4));
                ws7.f(this.L).b(this, i4);
                return;
            case 1:
                ?? tLMethod2 = new TLMethod();
                if ((m8gVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.from_switch_webview = z2;
                tLMethod2.bot = gg7.w1(this.L).s1(this.M);
                tLMethod2.platform = "android";
                if ((m8gVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod2.from_side_menu = z3;
                tLMethod2.compact = m8gVar.o;
                tLMethod2.fullscreen = m8gVar.p;
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod2.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                if (!TextUtils.isEmpty(m8gVar.f)) {
                    tLMethod2.url = m8gVar.f;
                }
                if (!TextUtils.isEmpty(m8gVar.l)) {
                    tLMethod2.start_param = m8gVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod2, new yw0(this, (byte) 3));
                return;
            case 2:
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = gg7.w1(this.L).s1(this.M);
                tLMethod3.peer = gg7.w1(this.L).n1(this.M);
                tLMethod3.platform = "android";
                tLMethod3.compact = m8gVar.o;
                tLMethod3.fullscreen = m8gVar.p;
                tLMethod3.url = m8gVar.f;
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod3.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod3, new yw0(this, (byte) 2));
                ws7.f(this.L).b(this, i4);
                return;
            case 3:
                ?? tLMethod4 = new TLMethod();
                ?? tLObject4 = new TLObject();
                jlb jlbVar = m8gVar.j;
                tLObject4.id = jlbVar.id;
                tLObject4.access_hash = jlbVar.access_hash;
                tLMethod4.app = tLObject4;
                tLMethod4.write_allowed = m8gVar.k;
                tLMethod4.platform = "android";
                if (eVar instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar;
                    if (wu1Var.h() != null) {
                        q1 = gg7.q1(wu1Var.h());
                    } else {
                        q1 = gg7.o1(wu1Var.e);
                    }
                } else {
                    q1 = gg7.q1(m8gVar.m);
                }
                tLMethod4.peer = q1;
                tLMethod4.compact = m8gVar.o;
                tLMethod4.fullscreen = m8gVar.p;
                if (!TextUtils.isEmpty(m8gVar.l)) {
                    tLMethod4.start_param = m8gVar.l;
                }
                if (u != null) {
                    ?? tLObject5 = new TLObject();
                    tLMethod4.theme_params = tLObject5;
                    tLObject5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod4, new yw0(this, (byte) 5), 66);
                return;
            case 4:
                ?? tLMethod5 = new TLMethod();
                tLMethod5.bot = gg7.w1(this.L).s1(m8gVar.c);
                tLMethod5.platform = "android";
                if (eVar instanceof wu1) {
                    wu1 wu1Var2 = (wu1) eVar;
                    if (wu1Var2.h() != null) {
                        n1 = gg7.q1(wu1Var2.h());
                    } else {
                        n1 = gg7.o1(wu1Var2.e);
                    }
                } else {
                    n1 = gg7.w1(this.L).n1(m8gVar.b);
                }
                tLMethod5.peer = n1;
                tLMethod5.compact = m8gVar.o;
                tLMethod5.fullscreen = m8gVar.p;
                if (!TextUtils.isEmpty(m8gVar.l)) {
                    tLMethod5.start_param = m8gVar.l;
                }
                if (u != null) {
                    ?? tLObject6 = new TLObject();
                    tLMethod5.theme_params = tLObject6;
                    tLObject6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod5, new yw0(this, (byte) 0), 66);
                return;
            case 5:
                ?? tLMethod6 = new TLMethod();
                tLMethod6.platform = "android";
                tLMethod6.query_id = m8gVar.d;
                if (u != null) {
                    ?? tLObject7 = new TLObject();
                    tLMethod6.theme_params = tLObject7;
                    tLObject7.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod6, new mc((byte) 0), new d(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    ux0Var.q(this.L, m8gVar.f, false);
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
        ave.a(0.35f, -0.1f, i);
        final xw0 xw0Var = new xw0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        wue wueVar = this.J;
        xw0Var.n((SparseIntArray) xw0Var.b, i2, wueVar);
        this.Z = z;
        if (en2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        xw0Var.n((SparseIntArray) xw0Var.c, i4, wueVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t43.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = en2.f(floatValue, i3, i);
                    cy0 cy0Var = cy0.this;
                    cy0Var.V = f;
                    cy0Var.h();
                    by0 by0Var = cy0Var.f;
                    by0Var.invalidate();
                    zx0 zx0Var = cy0Var.b0;
                    zx0Var.setBackgroundColor(cy0Var.V);
                    xw0 xw0Var2 = xw0Var;
                    xw0Var2.j(zx0Var, floatValue);
                    cy0Var.a = xw0Var2.b(ave.rj);
                    by0Var.invalidate();
                }
            });
            duration.addListener(new sx0(this, i3, i, xw0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            by0 by0Var = this.f;
            by0Var.invalidate();
            int i5 = this.V;
            zx0 zx0Var = this.b0;
            zx0Var.setBackgroundColor(i5);
            xw0Var.j(zx0Var, 1.0f);
            this.a = xw0Var.b(ave.rj);
            by0Var.invalidate();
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
            pm.h2(n());
        } else {
            pm.P3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
