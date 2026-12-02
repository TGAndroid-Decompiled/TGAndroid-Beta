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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ux0 extends Dialog implements as7, bz0 {
    public static final HashSet b1 = new HashSet();
    public static final rra c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public us0 D0;
    public final mx0 E;
    public boolean E0;
    public final sx0 F;
    public vy0 F0;
    public final stb G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public int I;
    public float I0;
    public long J;
    public boolean J0;
    public long K;
    public boolean K0;
    public long L;
    public int L0;
    public int M;
    public eub M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public cy5 P0;
    public final Paint Q;
    public iq0 Q0;
    public final Paint R;
    public boolean R0;
    public int S;
    public float S0;
    public int T;
    public ValueAnimator T0;
    public boolean U;
    public ValueAnimator U0;
    public final Paint V;
    public boolean V0;
    public boolean W;
    public ValueAnimator W0;
    public boolean X;
    public boolean X0;
    public final rx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public ow Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public uq0 c0;
    public nva d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final tx0 f;
    public boolean f0;
    public boolean g0;
    public final Rect h;
    public float h0;
    public float i0;
    public boolean j0;
    public int k0;
    public int l0;
    public Activity m0;
    public final Rect n;
    public final qx0 n0;
    public final vq0 o0;
    public t31 p0;
    public hq0 q0;
    public int r;
    public final FrameLayout r0;
    public final wy0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final e48 u0;
    public final tw0 v0;
    public final sy0 w;
    public int w0;
    public final lx0 x;
    public x5d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        rra rraVar = new rra(new on0((byte) 8), new on0((byte) 9));
        rraVar.c = 100.0f;
        c1 = rraVar;
        d1 = 0;
    }

    public ux0(Context context, stb stbVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        wy0 wy0Var;
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        this.r = 0;
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint();
        this.Q = paint2;
        this.R = new Paint(1);
        this.V = new Paint(1);
        this.v0 = new tw0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = stbVar;
        int w0 = xtb.w0(null, xtb.zj, false);
        this.b = w0;
        this.a = w0;
        lx0 lx0Var = new lx0((byte) 0, context, this);
        this.x = lx0Var;
        lx0Var.setAllowFullSizeSwipe(true);
        lx0Var.setShouldWaitWebViewScroll(true);
        int i = xtb.d6;
        mx0 mx0Var = new mx0(this, context, stbVar, xtb.v0(i, stbVar), (byte) 0);
        this.E = mx0Var;
        mx0Var.setOnVerifiedAge(this.M0);
        mx0Var.setDelegate(new px0(this, context, stbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ol.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = xtb.v0(i, stbVar);
        int v0 = xtb.v0(xtb.a7, stbVar);
        this.T = v0;
        ol.p3(this, v0, false, null);
        tx0 tx0Var = new tx0(this, context);
        this.f = tx0Var;
        tx0Var.setDelegate(new vw0(this, (byte) 0));
        FrameLayout.LayoutParams e = tye.e(-1, -1, 49);
        this.y = e;
        tx0Var.addView(lx0Var, e);
        qx0 qx0Var = new qx0(this, getContext(), stbVar);
        this.n0 = qx0Var;
        qx0Var.setOnButtonClickListener(new ww0(this, (byte) 0));
        qx0Var.setOnResizeListener(new tw0(this, (byte) 3));
        tx0Var.addView(qx0Var, tye.e(-1, -2, 81));
        vq0 vq0Var = new vq0(getContext());
        this.o0 = vq0Var;
        vq0Var.setAlpha(0.0f);
        vq0Var.setVisibility(8);
        if (!zg7.s1(this.I).l4.O1.f && mka.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = lx0Var.getRenderNode();
        } else {
            obj = null;
        }
        vq0Var.setParentRenderNode(obj);
        tx0Var.addView(vq0Var, tye.e(-1, -1, 119));
        vq0Var.setOnCloseClickListener(new tw0(this, (byte) 4));
        vq0Var.setOnCollapseClickListener(new tw0(this, (byte) 5));
        vq0Var.setOnMenuClickListener(new tw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = tye.e(-1, 200, 55);
        this.s0 = e2;
        tx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231243).mutate();
        ?? aVar = new a(context, stbVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231275);
        F();
        aVar.setActionBarMenuOnItemClick(new ex0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = tye.e(-1, -2, 49);
        this.Z = e3;
        tx0Var.addView((View) aVar, e3);
        ?? l32Var = new l32(context, stbVar);
        this.F = l32Var;
        tx0Var.addView((View) l32Var, tye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        mx0Var.setWebViewProgressListener(new sw(this, (byte) 1));
        lx0Var.addView(mx0Var, tye.c(-1.0f, -1));
        lx0Var.setScrollListener(new tw0(this, (byte) 7));
        lx0Var.setScrollEndListener(new tw0(this, (byte) 8));
        lx0Var.setDelegate(new uw0(this));
        lx0Var.setIsKeyboardVisible(new uw0(this));
        e48 e48Var = new e48(context);
        this.u0 = e48Var;
        tx0Var.addView(e48Var, tye.c(-1.0f, -1));
        setContentView(tx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            wy0Var = launchActivity.O();
        } else {
            wy0Var = null;
        }
        this.s = wy0Var;
        if (wy0Var != null) {
            ss0 ss0Var = new ss0(tx0Var, (byte) 4);
            tw0 tw0Var = new tw0(this, (byte) 2);
            wy0Var.J.add(ss0Var);
            wy0Var.K.add(tw0Var);
            this.w = new sy0(wy0Var);
        }
    }

    public static void f(ux0 ux0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot3 = tL_attachMenuBot2;
                if (tL_attachMenuBot3.bot_id == j) {
                    tL_attachMenuBot = tL_attachMenuBot3;
                    break;
                }
            } else {
                tL_attachMenuBot = null;
                break;
            }
        }
        if (tL_attachMenuBot == null) {
            return;
        }
        String a0 = pf6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = pf6.M0(2131752974, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(a0);
        alertDialog$Builder.j(pf6.M0(2131747545, null), new nf(i, j, tL_attachMenuBot, runnable));
        op8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(stb stbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = xtb.v(-16777216, xtb.v0(xtb.h5, stbVar));
            ric ricVar = new ric() {
                @Override
                public final Object a(Object obj) {
                    int v2 = xtb.v(v, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(v2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", ricVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.d6, stbVar))));
            int i = xtb.a7;
            jSONObject.put("secondary_bg_color", ricVar.a(Integer.valueOf(xtb.v0(i, stbVar))));
            jSONObject.put("text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.G6, stbVar))));
            jSONObject.put("hint_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.H6, stbVar))));
            jSONObject.put("link_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.J6, stbVar))));
            jSONObject.put("button_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.Fi, stbVar))));
            jSONObject.put("button_text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.Ji, stbVar))));
            jSONObject.put("header_bg_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.s8, stbVar))));
            jSONObject.put("accent_text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.q6, stbVar))));
            jSONObject.put("section_header_text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.L6, stbVar))));
            jSONObject.put("subtitle_text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.z6, stbVar))));
            jSONObject.put("destructive_text_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.p7, stbVar))));
            jSONObject.put("section_separator_color", ricVar.a(Integer.valueOf(xtb.v0(xtb.d7, stbVar))));
            jSONObject.put("bottom_bar_bg_color", ricVar.a(Integer.valueOf(xtb.v0(i, stbVar))));
            return jSONObject;
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.R;
        int color = paint.getColor();
        boolean z2 = true;
        this.X = true;
        ValueAnimator valueAnimator = this.U0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.U0 = duration;
            duration.setInterpolator(j63.f);
            this.U0.addUpdateListener(new rw0(this, color, i, (byte) 0));
            this.U0.addListener(new pn(this, i, (byte) 1));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        ow owVar = this.Z0;
        if (owVar != null) {
            if (ol.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            owVar.b(z2, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            lx0 lx0Var = this.x;
            if (lx0Var != null) {
                lx0Var.setFullSize(p());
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
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        int i = 0;
        if (z3 && !zg7.s1(this.I).l4.O1.f && mka.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vq0 vq0Var = this.o0;
        if (vq0Var != null) {
            e00 e00Var = vq0Var.b0;
            ol.r(e00Var);
            vq0Var.N = z;
            if (!z2) {
                vq0Var.O.f(z, true);
            }
            vq0Var.invalidate();
            if (z) {
                ol.e3(e00Var, 2500L);
            }
            vq0 vq0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            vq0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (ol.P1() && !ol.E && !ol.O1()) {
                int i2 = ol.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -ol.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -ol.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + ol.m) - ol.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + ol.m;
            lx0 lx0Var = this.x;
            nva nvaVar = lx0Var.w;
            if (nvaVar != null) {
                nvaVar.d();
            }
            nva nvaVar2 = lx0Var.H;
            if (nvaVar2 != null) {
                nvaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            lx0 lx0Var2 = this.x;
            if (z) {
                lx0Var2.setTopActionBarOffsetY(-ol.M(24.0f));
            } else {
                lx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - ol.M(24.0f));
            }
            this.x.c();
            this.x.invalidate();
            this.i0 = 0.0f;
            if (z) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            this.h0 = f5;
            this.Y.setAlpha(1.0f - f5);
            this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
            this.x.setTranslationY(ol.S1(f4, f6, this.i0));
            this.x.setTranslationX(ol.S1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(ol.S1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new hx0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new ix0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(j63.h);
            this.W0.start();
            return;
        }
        this.j0 = false;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.h0 = f;
        this.i0 = 0.0f;
        I();
        L();
        rx0 rx0Var = this.Y;
        if (z) {
            i = 8;
        }
        rx0Var.setVisibility(i);
        this.Y.setAlpha(1.0f - this.h0);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.n0.setTranslationX(0.0f);
        this.o0.setAlpha(this.h0);
        this.E.setViewPortHeightOffset(0.0f);
        this.E.l(true, true);
        H();
    }

    public final void D(int i, boolean z) {
        this.J0 = false;
        int i2 = this.T;
        qx0 qx0Var = this.n0;
        Paint paint = qx0Var.a;
        qx0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            qx0Var.d.a(i, true);
            this.T = i;
            i();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new rw0(this, i2, i, (byte) 1));
            duration.addListener(new jx0(this, i2, i, (byte) 0));
            duration.start();
        }
        ol.p3(this, this.T, false, null);
    }

    public final void E(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.S0;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (Math.abs(f2 - f) < 0.01f) {
            return;
        }
        float f4 = this.S0;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.T0 = ofFloat;
        ofFloat.addListener(new y7((byte) 8, this, z));
        this.T0.addUpdateListener(new sw0(this, (byte) 0));
        this.T0.setInterpolator(j63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = xtb.G6;
            stb stbVar = this.G;
            int v0 = xtb.v0(i, stbVar);
            rx0 rx0Var = this.Y;
            rx0Var.setTitleColor(v0);
            rx0Var.L(xtb.v0(i, stbVar), false);
            rx0Var.K(xtb.v0(xtb.u8, stbVar), false);
            rx0Var.M(xtb.v0(xtb.G8, stbVar), false);
            rx0Var.N(xtb.v0(xtb.E8, stbVar), false, false);
            rx0Var.N(xtb.v0(xtb.F8, stbVar), true, false);
            rx0Var.O(xtb.v0(xtb.I5, stbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        t31 t31Var;
        boolean z;
        jq0 c = jq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        iq0 iq0Var = c.f;
        boolean z2 = true;
        if (iq0Var == null) {
            t31 t31Var2 = this.p0;
            if (t31Var2 != null) {
                t31Var2.b();
                this.p0 = null;
            }
        } else if ((iq0Var.c() && !iq0Var.l) || iq0Var.k) {
            if (this.Q0 != iq0Var && (t31Var = this.p0) != null) {
                t31Var.b();
                this.p0 = null;
            }
            t31 t31Var3 = this.p0;
            if (t31Var3 == null || !t31Var3.m) {
                this.Q0 = iq0Var;
                hq0 hq0Var = new hq0(getContext(), this.G);
                this.q0 = hq0Var;
                t31 f = t31.f(this.r0, hq0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(iq0Var)) {
                this.p0 = null;
            }
            iq0Var.k = false;
            iq0Var.l = true;
        } else {
            hq0 hq0Var2 = this.q0;
            if (hq0Var2 != null) {
                this.Q0 = iq0Var;
                if (hq0Var2.g(iq0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            iq0 iq0Var2 = (iq0) entry.getKey();
            a8Var.setText(iq0Var2.c);
            if (!iq0Var2.c()) {
                a8Var.setSubtext(ol.j0(iq0Var2.g, false, false));
            } else {
                Pair b = iq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    a8Var.setSubtext(ol.j0(((Long) obj).longValue(), false, false) + " / " + ol.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(ol.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (iq0Var2.c()) {
                a8Var.setRightIcon(2131232104);
                a8Var.b.setPadding(0, 0, ol.M(32.0f), 0);
            } else if (iq0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, iq0Var2, (byte) 25));
        }
        uq0 uq0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((iq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (uq0Var.e != z) {
            uq0Var.e = z;
            uq0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((iq0) obj3).c()) {
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        hq0 hq0Var = this.q0;
        if (hq0Var == null) {
            return;
        }
        if (this.f0) {
            hq0Var.setArrow(ol.V1(this.h0, ol.M(24.0f), ol.M(26.0f)));
        } else if (this.c > 0.5f) {
            hq0Var.setArrow(ol.M(24.0f));
        } else {
            hq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        vq0 vq0Var = this.o0;
        Rect rect = this.n;
        vq0Var.setInsets(rect);
        boolean z = this.f0;
        mx0 mx0Var = this.E;
        tx0 tx0Var = this.f;
        qx0 qx0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (qx0Var != null && qx0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (qx0Var != null && qx0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = ol.M(46.0f);
            mx0Var.N(rect2, false);
            mx0Var.M(M, false);
            tx0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            mx0Var.N(new Rect(0, 0, 0, 0), false);
            mx0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            wy0 wy0Var = this.s;
            if (wy0Var != null) {
                i = wy0Var.I;
            } else {
                i = 0;
            }
            tx0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = ol.M(24.0f);
        boolean z2 = this.f0;
        if (!z2) {
            i2 = 0;
        } else {
            i2 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams = this.Z;
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = 0;
        if (!z2) {
            i3 = 0;
        } else {
            i3 = rect.left;
        }
        FrameLayout.LayoutParams layoutParams2 = this.s0;
        layoutParams2.leftMargin = i3;
        if (!z2) {
            i4 = 0;
        } else {
            i4 = rect.right;
        }
        layoutParams2.rightMargin = i4;
        boolean z3 = this.j0;
        lx0 lx0Var = this.x;
        if (!z3) {
            lx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                lx0Var.setTopActionBarOffsetY(-ol.M(24.0f));
            } else {
                lx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + ol.m) - ol.M(24.0f));
            }
            lx0Var.setSwipeOffsetAnimationDisallowed(false);
            lx0Var.c();
            lx0Var.invalidate();
            lx0Var.requestLayout();
        }
        if (lx0Var != null) {
            lx0Var.setFullSize(p());
        }
        qx0Var.requestLayout();
        tx0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        vq0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (ol.P1() || lo2.h(xtb.w0(null, xtb.d6, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        tx0 tx0Var = this.f;
        int systemUiVisibility = tx0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        tx0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        kw0 webView;
        mx0 mx0Var = this.E;
        if (mx0Var == null || (webView = mx0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.R.getColor());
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
            boolean z = this.f0;
            tx0 tx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                qx0 qx0Var = this.n0;
                if ((qx0Var == null || qx0Var.getTotalHeight() <= 0) && !tx0Var.r0) {
                    tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final vy0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        vy0 vy0Var = new vy0();
        vy0Var.q = this.S;
        vy0Var.p = this.w0;
        vy0Var.n = this.W;
        vy0Var.o = this.X;
        vy0Var.r = this.R.getColor();
        vy0Var.a = this.x0;
        boolean z4 = false;
        mx0 mx0Var = this.E;
        if (mx0Var != null && mx0Var.O) {
            z = true;
        } else {
            z = false;
        }
        vy0Var.t = z;
        vy0Var.D = xtb.I.o();
        kw0 kw0Var = null;
        if (mx0Var != null) {
            str = mx0Var.getUrlLoaded();
        } else {
            str = null;
        }
        vy0Var.x = str;
        if (mx0Var != null && mx0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vy0Var.e = z2;
        if (mx0Var != null) {
            str2 = mx0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        vy0Var.f = str2;
        lx0 lx0Var = this.x;
        if ((lx0Var == null || lx0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        vy0Var.j = z3;
        vy0Var.z = this.f0;
        vy0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        vy0Var.B = booleanValue;
        if (lx0Var != null) {
            f = lx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        vy0Var.k = f;
        vy0Var.C = this.C0;
        vy0Var.u = this.y0;
        vy0Var.y = this.t0;
        vy0Var.v = this.d0;
        if (lx0Var == null || lx0Var.N) {
            z4 = true;
        }
        vy0Var.l = z4;
        vy0Var.w = this.n0.e;
        vy0Var.s = this.T;
        us0 us0Var = this.D0;
        if (us0Var != null) {
            us0Var.b();
        }
        vy0Var.K = this.D0;
        if (mx0Var != null) {
            kw0Var = mx0Var.getWebView();
        }
        if (kw0Var != null) {
            mx0Var.J();
            vy0Var.b = kw0Var;
            vy0Var.d = mx0Var.getBotProxy();
            vy0Var.g = kw0Var.getWidth();
            vy0Var.h = kw0Var.getHeight();
            kw0Var.onPause();
        }
        boolean z5 = this.X0;
        vy0Var.G = z5;
        if (z5) {
            vy0Var.H = this.Y0;
        }
        vy0Var.L = this.E0;
        this.F0 = vy0Var;
        return vy0Var;
    }

    @Override
    public final cz0 mo9d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == es7.q4) {
            this.f.invalidate();
            this.E.n.b(xtb.v0(xtb.d6, this.G), 153);
            F();
            J();
        } else if (i == es7.L3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return lo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = xtb.I.o();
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

    @Override
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        tx0 tx0Var = this.f;
        if (tx0Var != null) {
            tx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            ow owVar = new ow(getContext());
            this.Z0 = owVar;
            this.x.addView(owVar, tye.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new yw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            ol.U3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(qy0 qy0Var) {
        return false;
    }

    public final void m(boolean z) {
        int i;
        int i2;
        LaunchActivity launchActivity;
        if (this.e0) {
            return;
        }
        if (this.M0 != null) {
            z = false;
        }
        this.e0 = true;
        E(false);
        ol.r(this.v0);
        es7.f(this.I).n(this, es7.z1);
        es7.f(this.I).n(this, es7.L3);
        es7.e().n(this, es7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            nva nvaVar = this.d;
            if (nvaVar != null) {
                nvaVar.m.i = 0.0d;
                nvaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            qx0 qx0Var = this.n0;
            if (qx0Var != null) {
                qx0Var.animate().translationY(qx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(j63.h).start();
            }
            this.E.f();
            lx0 lx0Var = this.x;
            int height = lx0Var.getHeight();
            if (qx0Var != null) {
                i = qx0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int R = this.f.R() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = ol.M(200.0f);
            } else {
                i2 = 0;
            }
            lx0Var.e(R + i2, true, new tw0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        if (ownerActivity == null) {
            return ol.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        x5d x5dVar = this.x0;
        if (x5dVar != null && x5dVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            nva nvaVar = new nva(this, c1);
            ova ovaVar = new ova();
            ovaVar.b(1200.0f);
            ovaVar.a(1.0f);
            nvaVar.m = ovaVar;
            this.d = nvaVar;
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.u0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (this.E.A()) {
        } else {
            m(true);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        qx0 qx0Var;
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
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        tx0 tx0Var = this.f;
        tx0Var.setFitsSystemWindows(true);
        tx0Var.setSystemUiVisibility(1792);
        tx0Var.setOnApplyWindowInsetsListener(new bx0(this, (byte) 0));
        if (this.f0 && ((qx0Var = this.n0) == null || qx0Var.getTotalHeight() <= 0)) {
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() | 2);
        } else {
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (lo2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            ol.j3(this, z);
        }
        es7.e().b(this, es7.q4);
        es7.f(this.I).b(this, es7.L3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        nva nvaVar = this.d;
        if (nvaVar != null) {
            nvaVar.d();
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
            ((LaunchActivity) context).A0.add(this.u0);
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
            ((LaunchActivity) context).A0.remove(this.u0);
        }
    }

    public final boolean p() {
        if (!this.f0) {
            Boolean bool = this.B0;
            if (bool == null) {
                if (!this.A0) {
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
        if (!this.R0) {
            super.dismiss();
            this.R0 = true;
        }
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        int i;
        WindowInsets windowInsets3;
        b9d b9dVar = e9d.h(view, windowInsets).a;
        fu5 f = b9dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        fu5 f2 = b9dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = ol.X(getContext());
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
            Typeface typeface = ol.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = b9dVar.f(8).d;
        if (i4 > rect.bottom && i4 > ol.M(20.0f)) {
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
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        if (this.x0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.x0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.B0 = null;
            TLObject tLObject = this.x0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.L = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.B0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.G0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.g0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.G0) {
                hw6 d0 = hw6.d0(this.I);
                long j = this.x0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    if (d0.getUserConfig().H != 0) {
                        i = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().H);
                    } else {
                        i = 60;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= d0.m1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.m1.get(i2);
                        if (tL_topPeer2.peer.user_id == j) {
                            tL_topPeer = tL_topPeer2;
                            break;
                        }
                        i2++;
                    }
                    if (tL_topPeer == null) {
                        tL_topPeer = new TLRPC.TL_topPeer();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_topPeer.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        d0.m1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(i / d0.getMessagesController().S2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new dd6((byte) 5));
                    if (d0.m1.size() > 20) {
                        jg4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new zu6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(es7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            ol.e3(this.v0, max);
            lx0 lx0Var = this.x;
            if (lx0Var != null) {
                lx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        E(true);
        tx0 tx0Var = this.f;
        tx0Var.setAlpha(0.0f);
        tx0Var.addOnLayoutChangeListener(new gx0(this, (byte) 0));
        super.show();
        this.R0 = false;
        b1.add(this);
    }

    public final void t(boolean z) {
        if (this.E0 == z) {
            return;
        }
        this.E0 = z;
        if (this.a1) {
            int i = d1;
            if (z) {
                d1 = i + 1;
            } else {
                d1 = i - 1;
            }
        }
        if (d1 > 0) {
            ol.e2(n());
        } else {
            ol.L3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User X1 = zg7.s1(this.I).X1(Long.valueOf(this.J));
            if (X1 != null) {
                str = ix2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = str;
            pdVar.U = pf6.M0(2131752890, null);
            alertDialog$Builder.j(pf6.M0(2131752889, null), new uw0(this));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            pdVar.show();
            ((TextView) pdVar.c(-1)).setTextColor(xtb.v0(xtb.q7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux0.w():void");
    }

    public final void x(e eVar, x5d x5dVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        rx0 rx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.x0 = x5dVar;
        int i = x5dVar.a;
        this.I = i;
        this.K = x5dVar.b;
        this.J = x5dVar.c;
        this.M = x5dVar.h;
        this.N = x5dVar.i;
        String str = x5dVar.e;
        this.O = str;
        if (x5dVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = zg7.s1(i).X1(Long.valueOf(this.J));
            charSequence = mhc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ol.M(20.0f));
            charSequence = sx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        rx0 rx0Var2 = this.Y;
        rx0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = zg7.s1(this.I).Y1(this.J);
        }
        stb stbVar = this.G;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232821).mutate();
            vub.x(rx0Var2.getTitleTextView(), this.N0, xtb.Fi, stbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            rx0Var2.getTitleTextView().setDrawablePadding(ol.M(2.0f));
            rx0Var2.getTitleTextView().i(new ek5(this, (byte) 2));
        }
        vq0 vq0Var = this.o0;
        if (vq0Var != null) {
            if (z) {
                r = x5dVar.e;
            } else {
                r = mhc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            vq0Var.U = new nqb(r, 13.0f, ol.o());
            if (!z6) {
                vq0Var.V = null;
                vq0Var.W = null;
            } else {
                vq0Var.V = vq0Var.getContext().getResources().getDrawable(2131232819).mutate();
                vq0Var.W = vq0Var.getContext().getResources().getDrawable(2131232820).mutate();
            }
        } else {
            b = 2;
        }
        r6 w = rx0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                r6Var = w;
                rx0Var = rx0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                w = r6Var;
                rx0Var2 = rx0Var;
            } else {
                r6Var = w;
                rx0Var = rx0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.G0 && !z) {
            if (Y1 != null) {
                TL_bots.BotInfo botInfo = Y1.bot_info;
                if (botInfo != null && (botappsettings = botInfo.app_settings) != null) {
                    z4 = false;
                    g(botappsettings, false);
                } else {
                    z4 = false;
                }
                z5 = true;
            } else {
                z4 = false;
                z5 = true;
                zg7.s1(this.I).e3(X1, 0, true, new ww0(this, (byte) 1));
            }
            if (x5dVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(2131296494, 2131230874);
        } else {
            r6Var2 = r6Var;
        }
        uq0 uq0Var = new uq0(getContext());
        this.c0 = uq0Var;
        r7 d = r6Var2.d(0, uq0Var);
        this.b0 = d;
        d.setOnClickListener(new yw0(this, (byte) 1));
        rx0Var.setActionBarMenuOnItemClick(new ex0(this, (byte) 0));
        JSONObject u = u(stbVar, false);
        mx0 mx0Var = this.E;
        mx0Var.setBotUser(X1);
        if (!z) {
            mx0Var.p(this.I, this.J);
            TLRPC.User user2 = x5dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                hw6.d0(this.I);
                if (!hw6.B0(hw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = zg7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        qe4.H(this.I);
                        if (!qe4.L(user2.photo.photo_small, null, true, true).exists()) {
                            hw6.d0(this.I).n1(dr5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (x5dVar.q != null) {
            s();
            return;
        }
        int i3 = x5dVar.g;
        int i4 = es7.z1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = zg7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = zg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = x5dVar.o;
                tL_messages_requestWebView.fullscreen = x5dVar.p;
                String str2 = x5dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    dda.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = zg7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = zg7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new qw0(this, (byte) 4));
                es7.f(this.I).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((x5dVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = zg7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((x5dVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = x5dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = x5dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(x5dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = x5dVar.f;
                }
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = x5dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new qw0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = zg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = zg7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = x5dVar.o;
                tL_messages_requestWebView2.fullscreen = x5dVar.p;
                tL_messages_requestWebView2.url = x5dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new qw0(this, b));
                es7.f(this.I).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = x5dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = x5dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    if (bw1Var.i() != null) {
                        n1 = zg7.n1(bw1Var.i());
                    } else {
                        n1 = zg7.l1(bw1Var.e);
                    }
                } else {
                    n1 = zg7.n1(x5dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = x5dVar.o;
                tL_messages_requestAppWebView.fullscreen = x5dVar.p;
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestAppWebView.start_param = x5dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new qw0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = zg7.s1(this.I).o1(x5dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar;
                    if (bw1Var2.i() != null) {
                        j1 = zg7.n1(bw1Var2.i());
                    } else {
                        j1 = zg7.l1(bw1Var2.e);
                    }
                } else {
                    j1 = zg7.s1(this.I).j1(x5dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = x5dVar.o;
                tL_messages_requestMainWebView.fullscreen = x5dVar.p;
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestMainWebView.start_param = x5dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new qw0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = x5dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new pc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    mx0Var.q(this.I, x5dVar.f, false);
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
        final int i3 = this.S;
        xtb.a(0.35f, -0.1f, i);
        final pw0 pw0Var = new pw0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = pw0Var.a;
        stb stbVar = this.G;
        pw0Var.c(sparseIntArray, i2, stbVar);
        this.W = z;
        if (lo2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        pw0Var.c(pw0Var.b, i4, stbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = lo2.f(floatValue, i3, i);
                    ux0 ux0Var = ux0.this;
                    ux0Var.S = f;
                    ux0Var.i();
                    tx0 tx0Var = ux0Var.f;
                    tx0Var.invalidate();
                    rx0 rx0Var = ux0Var.Y;
                    rx0Var.setBackgroundColor(ux0Var.S);
                    pw0 pw0Var2 = pw0Var;
                    pw0Var2.b(rx0Var, floatValue);
                    ux0Var.a = pw0Var2.a(xtb.zj);
                    tx0Var.invalidate();
                }
            });
            duration.addListener(new kx0(this, i3, i, pw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            tx0 tx0Var = this.f;
            tx0Var.invalidate();
            int i5 = this.S;
            rx0 rx0Var = this.Y;
            rx0Var.setBackgroundColor(i5);
            pw0Var.b(rx0Var, 1.0f);
            this.a = pw0Var.a(xtb.zj);
            tx0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.a1 == z) {
            return;
        }
        this.a1 = z;
        boolean z2 = this.E0;
        if (z) {
            if (z2) {
                d1++;
            }
        } else if (z2) {
            d1--;
        }
        if (d1 > 0) {
            ol.e2(n());
        } else {
            ol.L3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
