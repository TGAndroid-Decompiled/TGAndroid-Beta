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
import org.telegram.tlgen.TLMethod_messages_requestAppWebView;
import org.telegram.tlgen.TLMethod_messages_requestChatJoinWebView;
import org.telegram.tlgen.TLMethod_messages_requestMainWebView;
import org.telegram.tlgen.TLMethod_messages_requestSimpleWebView;
import org.telegram.tlgen.TLMethod_messages_requestWebView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sz0 extends Dialog implements f38, a11 {
    public static final HashSet e1 = new HashSet();
    public static final m5b f1;
    public static int g1;
    public ind A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public tu0 G0;
    public final kz0 H;
    public boolean H0;
    public final qz0 I;
    public u01 I0;
    public final h8c J;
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
    public s8c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public g76 S0;
    public final Paint T;
    public ks0 T0;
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
    public final pz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public cy c1;
    public g9b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final rz0 f;
    public ws0 f0;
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
    public final oz0 q0;
    public int r;
    public final xs0 r0;
    public final v01 s;
    public w51 s0;
    public js0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final r01 w;
    public boolean w0;
    public final jz0 x;
    public final ag8 x0;
    public final FrameLayout.LayoutParams y;
    public final ry0 y0;
    public int z0;

    static {
        m5b m5bVar = new m5b(new po0((byte) 10), new po0((byte) 11));
        m5bVar.c = 100.0f;
        f1 = m5bVar;
        g1 = 0;
    }

    public sz0(Context context, h8c h8cVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        v01 v01Var;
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
        this.y0 = new ry0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = h8cVar;
        int v0 = l8c.v0(null, l8c.rj, false);
        this.b = v0;
        this.a = v0;
        jz0 jz0Var = new jz0((byte) 0, context, this);
        this.x = jz0Var;
        jz0Var.setAllowFullSizeSwipe(true);
        jz0Var.setShouldWaitWebViewScroll(true);
        int i = l8c.X5;
        kz0 kz0Var = new kz0(this, context, h8cVar, l8c.u0(i, h8cVar), (byte) 0);
        this.H = kz0Var;
        kz0Var.setOnVerifiedAge(this.P0);
        kz0Var.setDelegate(new nz0(this, context, h8cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = l8c.u0(i, h8cVar);
        int u0 = l8c.u0(l8c.U6, h8cVar);
        this.W = u0;
        cn.s3(this, u0, false, null);
        rz0 rz0Var = new rz0(this, context);
        this.f = rz0Var;
        rz0Var.setDelegate(new ty0(this, (byte) 0));
        FrameLayout.LayoutParams e = mgf.e(-1, -1, 49);
        this.y = e;
        rz0Var.addView(jz0Var, e);
        oz0 oz0Var = new oz0(this, getContext(), h8cVar);
        this.q0 = oz0Var;
        oz0Var.setOnButtonClickListener(new uy0(this, (byte) 0));
        oz0Var.setOnResizeListener(new ry0(this, (byte) 3));
        rz0Var.addView(oz0Var, mgf.e(-1, -2, 81));
        xs0 xs0Var = new xs0(getContext());
        this.r0 = xs0Var;
        xs0Var.setAlpha(0.0f);
        xs0Var.setVisibility(8);
        if (!pq7.v1(this.L).r4.U1.f && yxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = jz0Var.getRenderNode();
        } else {
            obj = null;
        }
        xs0Var.setParentRenderNode(obj);
        rz0Var.addView(xs0Var, mgf.e(-1, -1, 119));
        xs0Var.setOnCloseClickListener(new ry0(this, (byte) 4));
        xs0Var.setOnCollapseClickListener(new ry0(this, (byte) 5));
        xs0Var.setOnMenuClickListener(new ry0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = mgf.e(-1, 200, 55);
        this.v0 = e2;
        rz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, h8cVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new cz0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = mgf.e(-1, -2, 49);
        this.c0 = e3;
        rz0Var.addView((View) aVar, e3);
        ?? o52Var = new o52(context, h8cVar);
        this.I = o52Var;
        rz0Var.addView((View) o52Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        kz0Var.setWebViewProgressListener(new gy(this, (byte) 1));
        jz0Var.addView(kz0Var, mgf.c(-1.0f, -1));
        jz0Var.setScrollListener(new ry0(this, (byte) 7));
        jz0Var.setScrollEndListener(new ry0(this, (byte) 8));
        jz0Var.setDelegate(new sy0(this));
        jz0Var.setIsKeyboardVisible(new sy0(this));
        ag8 ag8Var = new ag8(context);
        this.x0 = ag8Var;
        rz0Var.addView(ag8Var, mgf.c(-1.0f, -1));
        setContentView(rz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            v01Var = launchActivity.P();
        } else {
            v01Var = null;
        }
        this.s = v01Var;
        if (v01Var != null) {
            qu0 qu0Var = new qu0(rz0Var, (byte) 6);
            ry0 ry0Var = new ry0(this, (byte) 2);
            v01Var.M.add(qu0Var);
            v01Var.N.add(ry0Var);
            this.w = new r01(v01Var);
        }
    }

    public static void f(sz0 sz0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(i).b.bots;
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
        String a0 = xo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = xo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new bh(i, j, tL_attachMenuBot, runnable));
        j19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(h8c h8cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = l8c.s(-16777216, l8c.u0(l8c.b5, h8cVar));
            lyc lycVar = new lyc() {
                @Override
                public final Object a(Object obj) {
                    int s2 = l8c.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", lycVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.X5, h8cVar))));
            int i = l8c.U6;
            jSONObject.put("secondary_bg_color", lycVar.a(Integer.valueOf(l8c.u0(i, h8cVar))));
            jSONObject.put("text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.A6, h8cVar))));
            jSONObject.put("hint_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.B6, h8cVar))));
            jSONObject.put("link_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.D6, h8cVar))));
            jSONObject.put("button_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.xi, h8cVar))));
            jSONObject.put("button_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.Bi, h8cVar))));
            jSONObject.put("header_bg_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.m8, h8cVar))));
            jSONObject.put("accent_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.k6, h8cVar))));
            jSONObject.put("section_header_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.F6, h8cVar))));
            jSONObject.put("subtitle_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.t6, h8cVar))));
            jSONObject.put("destructive_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.j7, h8cVar))));
            jSONObject.put("section_separator_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.X6, h8cVar))));
            jSONObject.put("bottom_bar_bg_color", lycVar.a(Integer.valueOf(l8c.u0(i, h8cVar))));
            return jSONObject;
        } catch (Exception e) {
            tk4.g(e, true);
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
            duration.setInterpolator(m93.f);
            this.X0.addUpdateListener(new py0(this, color, i, (byte) 0));
            this.X0.addListener(new fp(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        cy cyVar = this.c1;
        if (cyVar != null) {
            if (cn.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            cyVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            jz0 jz0Var = this.x;
            if (jz0Var != null) {
                jz0Var.setFullSize(p());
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
        if (z3 && !pq7.v1(this.L).r4.U1.f && yxa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        xs0 xs0Var = this.r0;
        if (xs0Var != null) {
            h00 h00Var = xs0Var.e0;
            cn.r(h00Var);
            xs0Var.Q = z;
            if (!z2) {
                xs0Var.R.g(z, true);
            }
            xs0Var.invalidate();
            if (z) {
                cn.h3(h00Var, 2500L);
            }
            xs0 xs0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            xs0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (cn.S1() && !cn.E && !cn.R1()) {
                int i2 = cn.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -cn.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -cn.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + cn.m;
            jz0 jz0Var = this.x;
            g9b g9bVar = jz0Var.w;
            if (g9bVar != null) {
                g9bVar.d();
            }
            g9b g9bVar2 = jz0Var.K;
            if (g9bVar2 != null) {
                g9bVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            jz0 jz0Var2 = this.x;
            if (z) {
                jz0Var2.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                jz0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cn.M(24.0f));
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
            this.x.setTranslationY(cn.V1(f4, f6, this.l0));
            this.x.setTranslationX(cn.V1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(cn.V1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new fz0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new gz0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(m93.h);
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
        pz0 pz0Var = this.b0;
        if (z) {
            i = 8;
        }
        pz0Var.setVisibility(i);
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
        oz0 oz0Var = this.q0;
        Paint paint = oz0Var.a;
        oz0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            oz0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(m93.f);
            duration.addUpdateListener(new py0(this, i2, i, (byte) 1));
            duration.addListener(new hz0(this, i2, i, (byte) 0));
            duration.start();
        }
        cn.s3(this, this.W, false, null);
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
        ofFloat.addListener(new a8((byte) 7, this, z));
        this.W0.addUpdateListener(new qy0(this, (byte) 0));
        this.W0.setInterpolator(m93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = l8c.A6;
            h8c h8cVar = this.J;
            int u0 = l8c.u0(i, h8cVar);
            pz0 pz0Var = this.b0;
            pz0Var.setTitleColor(u0);
            pz0Var.L(l8c.u0(i, h8cVar), false);
            pz0Var.K(l8c.u0(l8c.o8, h8cVar), false);
            pz0Var.M(l8c.u0(l8c.A8, h8cVar), false);
            pz0Var.N(l8c.u0(l8c.y8, h8cVar), false, false);
            pz0Var.N(l8c.u0(l8c.z8, h8cVar), true, false);
            pz0Var.O(l8c.u0(l8c.C5, h8cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        w51 w51Var;
        boolean z;
        ls0 c = ls0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        ks0 ks0Var = c.f;
        boolean z2 = true;
        if (ks0Var == null) {
            w51 w51Var2 = this.s0;
            if (w51Var2 != null) {
                w51Var2.b();
                this.s0 = null;
            }
        } else if ((ks0Var.c() && !ks0Var.l) || ks0Var.k) {
            if (this.T0 != ks0Var && (w51Var = this.s0) != null) {
                w51Var.b();
                this.s0 = null;
            }
            w51 w51Var3 = this.s0;
            if (w51Var3 == null || !w51Var3.m) {
                this.T0 = ks0Var;
                js0 js0Var = new js0(getContext(), this.J);
                this.t0 = js0Var;
                w51 f = w51.f(this.u0, js0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(ks0Var)) {
                this.s0 = null;
            }
            ks0Var.k = false;
            ks0Var.l = true;
        } else {
            js0 js0Var2 = this.t0;
            if (js0Var2 != null) {
                this.T0 = ks0Var;
                if (js0Var2.g(ks0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            ks0 ks0Var2 = (ks0) entry.getKey();
            c8Var.setText(ks0Var2.c);
            if (!ks0Var2.c()) {
                c8Var.setSubtext(cn.j0(ks0Var2.g, false, false));
            } else {
                Pair b = ks0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false) + " / " + cn.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (ks0Var2.c()) {
                c8Var.setRightIcon(2131232111);
                c8Var.b.setPadding(0, 0, cn.M(32.0f), 0);
            } else if (ks0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, ks0Var2, (byte) 25));
        }
        ws0 ws0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((ks0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (ws0Var.e != z) {
            ws0Var.e = z;
            ws0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((ks0) obj3).c()) {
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
        js0 js0Var = this.t0;
        if (js0Var == null) {
            return;
        }
        if (this.i0) {
            js0Var.setArrow(cn.Y1(this.k0, cn.M(24.0f), cn.M(26.0f)));
        } else if (this.c > 0.5f) {
            js0Var.setArrow(cn.M(24.0f));
        } else {
            js0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        xs0 xs0Var = this.r0;
        Rect rect = this.n;
        xs0Var.setInsets(rect);
        boolean z = this.i0;
        kz0 kz0Var = this.H;
        rz0 rz0Var = this.f;
        oz0 oz0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (oz0Var != null && oz0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (oz0Var != null && oz0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = cn.M(46.0f);
            kz0Var.N(rect2, false);
            kz0Var.M(M, false);
            rz0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            kz0Var.N(new Rect(0, 0, 0, 0), false);
            kz0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            v01 v01Var = this.s;
            if (v01Var != null) {
                i = v01Var.L;
            } else {
                i = 0;
            }
            rz0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = cn.M(24.0f);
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
        jz0 jz0Var = this.x;
        if (!z3) {
            jz0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                jz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                jz0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f));
            }
            jz0Var.setSwipeOffsetAnimationDisallowed(false);
            jz0Var.c();
            jz0Var.invalidate();
            jz0Var.requestLayout();
        }
        if (jz0Var != null) {
            jz0Var.setFullSize(p());
        }
        oz0Var.requestLayout();
        rz0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        xs0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (cn.S1() || or2.h(l8c.v0(null, l8c.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        rz0 rz0Var = this.f;
        int systemUiVisibility = rz0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        rz0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        hy0 webView;
        kz0 kz0Var = this.H;
        if (kz0Var == null || (webView = kz0Var.getWebView()) == null) {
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
            rz0 rz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                oz0 oz0Var = this.q0;
                if ((oz0Var == null || oz0Var.getTotalHeight() <= 0) && !rz0Var.b0) {
                    rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final u01 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        u01 u01Var = new u01();
        u01Var.q = this.V;
        u01Var.p = this.z0;
        u01Var.n = this.Z;
        u01Var.o = this.a0;
        u01Var.r = this.U.getColor();
        u01Var.a = this.A0;
        boolean z4 = false;
        kz0 kz0Var = this.H;
        if (kz0Var != null && kz0Var.R) {
            z = true;
        } else {
            z = false;
        }
        u01Var.t = z;
        u01Var.D = l8c.I.o();
        hy0 hy0Var = null;
        if (kz0Var != null) {
            str = kz0Var.getUrlLoaded();
        } else {
            str = null;
        }
        u01Var.x = str;
        if (kz0Var != null && kz0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        u01Var.e = z2;
        if (kz0Var != null) {
            str2 = kz0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        u01Var.f = str2;
        jz0 jz0Var = this.x;
        if ((jz0Var == null || jz0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        u01Var.j = z3;
        u01Var.z = this.i0;
        u01Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        u01Var.B = booleanValue;
        if (jz0Var != null) {
            f = jz0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        u01Var.k = f;
        u01Var.C = this.F0;
        u01Var.u = this.B0;
        u01Var.y = this.w0;
        u01Var.v = this.g0;
        if (jz0Var == null || jz0Var.Q) {
            z4 = true;
        }
        u01Var.l = z4;
        u01Var.w = this.q0.e;
        u01Var.s = this.W;
        tu0 tu0Var = this.G0;
        if (tu0Var != null) {
            tu0Var.b();
        }
        u01Var.K = this.G0;
        if (kz0Var != null) {
            hy0Var = kz0Var.getWebView();
        }
        if (hy0Var != null) {
            kz0Var.J();
            u01Var.b = hy0Var;
            u01Var.d = kz0Var.getBotProxy();
            u01Var.g = hy0Var.getWidth();
            u01Var.h = hy0Var.getHeight();
            hy0Var.onPause();
        }
        boolean z5 = this.a1;
        u01Var.G = z5;
        if (z5) {
            u01Var.H = this.b1;
        }
        u01Var.L = this.H0;
        this.I0 = u01Var;
        return u01Var;
    }

    @Override
    public final b11 mo23d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == j38.w4) {
            this.f.invalidate();
            this.H.n.b(l8c.u0(l8c.X5, this.J), 153);
            F();
            J();
        } else if (i == j38.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return or2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = l8c.I.o();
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
        if (!this.U0 && (launchActivity = LaunchActivity.O1) != null) {
            launchActivity.H(true, true, true);
        }
        rz0 rz0Var = this.f;
        if (rz0Var != null) {
            rz0Var.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            cy cyVar = new cy(getContext());
            this.c1 = cyVar;
            this.x.addView(cyVar, mgf.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new wy0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cn.X3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(o01 o01Var) {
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
        cn.r(this.y0);
        j38.f(this.L).n(this, j38.B1);
        j38.f(this.L).n(this, j38.Q3);
        j38.e().n(this, j38.w4);
        if (z && ((launchActivity = LaunchActivity.O1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            g9b g9bVar = this.d;
            if (g9bVar != null) {
                g9bVar.m.i = 0.0d;
                g9bVar.h();
            }
            LaunchActivity.O1.A0.b(this);
        } else {
            oz0 oz0Var = this.q0;
            if (oz0Var != null) {
                oz0Var.animate().translationY(oz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(m93.h).start();
            }
            this.H.f();
            jz0 jz0Var = this.x;
            int height = jz0Var.getHeight();
            if (oz0Var != null) {
                i = oz0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = cn.M(200.0f);
            } else {
                i2 = 0;
            }
            jz0Var.e(J + i2, true, new ry0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.O1;
        }
        if (ownerActivity == null) {
            return cn.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        ind indVar = this.A0;
        if (indVar != null && indVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            g9b g9bVar = new g9b(this, f1);
            h9b h9bVar = new h9b();
            h9bVar.b(1200.0f);
            h9bVar.a(1.0f);
            g9bVar.m = h9bVar;
            this.d = g9bVar;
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
        oz0 oz0Var;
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
        rz0 rz0Var = this.f;
        rz0Var.setFitsSystemWindows(true);
        rz0Var.setSystemUiVisibility(1792);
        rz0Var.setOnApplyWindowInsetsListener(new zy0(this, (byte) 0));
        if (this.i0 && ((oz0Var = this.q0) == null || oz0Var.getTotalHeight() <= 0)) {
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() | 2);
        } else {
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (or2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            cn.m3(this, z);
        }
        j38.e().b(this, j38.w4);
        j38.f(this.L).b(this, j38.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        g9b g9bVar = this.d;
        if (g9bVar != null) {
            g9bVar.d();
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
        oqd oqdVar = rqd.h(view, windowInsets).a;
        b36 f = oqdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        b36 f2 = oqdVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = cn.X(getContext());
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
            Typeface typeface = cn.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = oqdVar.f(8).d;
        if (i4 > rect.bottom && i4 > cn.M(20.0f)) {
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
            tk4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.E0 = null;
            TLObject tLObject = this.A0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.O = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.E0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.j0);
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
                x57 e0 = x57.e0(this.L);
                long j = this.A0.c;
                TLRPC.User a2 = e0.getMessagesController().a2(Long.valueOf(j));
                if (a2 != null && a2.bot) {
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
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) e0.p1.get(i2);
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
                        e0.p1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(i / e0.getMessagesController().X2) + tL_topPeer.rating;
                    Collections.sort(e0.p1, new jm6((byte) 6));
                    if (e0.p1.size() > 20) {
                        rl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new l47(e0, j, 2, tL_topPeer.rating));
                    e0.getNotificationCenter().k(j38.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cn.h3(this.y0, max);
            jz0 jz0Var = this.x;
            if (jz0Var != null) {
                jz0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        E(true);
        rz0 rz0Var = this.f;
        rz0Var.setAlpha(0.0f);
        rz0Var.addOnLayoutChangeListener(new ez0(this, (byte) 0));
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
            cn.h2(n());
        } else {
            cn.O3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            TLRPC.User a2 = pq7.v1(this.L).a2(Long.valueOf(this.M));
            if (a2 != null) {
                str = j03.m(0, a2.first_name, a2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = xo6.M0(2131752860, null);
            alertDialog$Builder.j(xo6.M0(2131752859, null), new sy0(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.show();
            ((TextView) efVar.d(-1)).setTextColor(l8c.u0(l8c.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.w():void");
    }

    public final void x(e eVar, ind indVar) {
        boolean z;
        TLRPC.User a2;
        CharSequence charSequence;
        TLRPC.UserFull b2;
        TLRPC.User user;
        s6 s6Var;
        pz0 pz0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer q1;
        TLRPC.InputPeer m1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.A0 = indVar;
        int i = indVar.a;
        this.L = i;
        this.N = indVar.b;
        this.M = indVar.c;
        this.P = indVar.h;
        this.Q = indVar.i;
        String str = indVar.e;
        this.R = str;
        if (indVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a2 = null;
            charSequence = str;
        } else {
            a2 = pq7.v1(i).a2(Long.valueOf(this.M));
            charSequence = uwc.r(a2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            charSequence = u24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        pz0 pz0Var2 = this.b0;
        pz0Var2.setTitle(charSequence);
        if (z) {
            b2 = null;
        } else {
            b2 = pq7.v1(this.L).b2(this.M);
        }
        h8c h8cVar = this.J;
        if ((a2 != null && a2.verified) || (b2 != null && (user = b2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            n9c.x(pz0Var2.getTitleTextView(), this.Q0, l8c.xi, h8cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            pz0Var2.getTitleTextView().setDrawablePadding(cn.M(2.0f));
            pz0Var2.getTitleTextView().i(new vs5(this, (byte) 2));
        }
        xs0 xs0Var = this.r0;
        if (xs0Var != null) {
            if (z) {
                r = indVar.e;
            } else {
                r = uwc.r(a2);
            }
            if (a2 != null && a2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            xs0Var.a0 = new z4c(r, 13.0f, cn.o());
            if (!z6) {
                xs0Var.b0 = null;
                xs0Var.c0 = null;
            } else {
                xs0Var.b0 = xs0Var.getContext().getResources().getDrawable(2131232831).mutate();
                xs0Var.c0 = xs0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        s6 y = pz0Var2.y();
        y.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = y;
                pz0Var = pz0Var2;
                if (tL_attachMenuBot.bot_id == this.M) {
                    break;
                }
                y = s6Var;
                pz0Var2 = pz0Var;
            } else {
                s6Var = y;
                pz0Var = pz0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.J0 && !z) {
            if (b2 != null) {
                TL_bots.BotInfo botInfo = b2.bot_info;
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
                pq7.v1(this.L).j3(a2, 0, true, new uy0(this, (byte) 1));
            }
            if (indVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230875);
        } else {
            s6Var2 = s6Var;
        }
        ws0 ws0Var = new ws0(getContext());
        this.f0 = ws0Var;
        t7 c = s6Var2.c(0, ws0Var);
        this.e0 = c;
        c.setOnClickListener(new wy0(this, (byte) 1));
        pz0Var.setActionBarMenuOnItemClick(new cz0(this, (byte) 0));
        JSONObject u = u(h8cVar, false);
        kz0 kz0Var = this.H;
        kz0Var.setBotUser(a2);
        if (!z) {
            kz0Var.p(this.L, this.M);
            TLRPC.User user2 = indVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                x57.e0(this.L);
                if (!x57.C0(x57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = pq7.v1(this.L).a2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        ok4.I(this.L);
                        if (!ok4.M(user2.photo.photo_small, null, true, true).exists()) {
                            x57.e0(this.L).o1(xz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (indVar.q != null) {
            s();
            return;
        }
        int i3 = indVar.g;
        int i4 = j38.B1;
        switch (i3) {
            case 0:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView.peer = pq7.v1(this.L).m1(this.N);
                tLMethod_messages_requestWebView.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestWebView.platform = "android";
                tLMethod_messages_requestWebView.compact = indVar.o;
                tLMethod_messages_requestWebView.fullscreen = indVar.p;
                String str2 = indVar.f;
                if (str2 != null) {
                    tLMethod_messages_requestWebView.url = str2;
                }
                if (this.P != 0) {
                    eqa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = pq7.v1(this.L).m1(this.Q);
                        tLMethod_messages_requestWebView.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = pq7.v1(this.L).m1(this.Q);
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView, new oy0(this, (byte) 4));
                j38.f(this.L).b(this, i4);
                return;
            case 1:
                TLMethod_messages_requestSimpleWebView tLMethod_messages_requestSimpleWebView = new TLMethod_messages_requestSimpleWebView();
                if ((indVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_switch_webview = z2;
                tLMethod_messages_requestSimpleWebView.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestSimpleWebView.platform = "android";
                if ((indVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_side_menu = z3;
                tLMethod_messages_requestSimpleWebView.compact = indVar.o;
                tLMethod_messages_requestSimpleWebView.fullscreen = indVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                }
                if (!TextUtils.isEmpty(indVar.f)) {
                    tLMethod_messages_requestSimpleWebView.url = indVar.f;
                }
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestSimpleWebView.start_param = indVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestSimpleWebView, new oy0(this, (byte) 3));
                return;
            case 2:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView2 = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView2.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestWebView2.peer = pq7.v1(this.L).m1(this.M);
                tLMethod_messages_requestWebView2.platform = "android";
                tLMethod_messages_requestWebView2.compact = indVar.o;
                tLMethod_messages_requestWebView2.fullscreen = indVar.p;
                tLMethod_messages_requestWebView2.url = indVar.f;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView2, new oy0(this, (byte) 2));
                j38.f(this.L).b(this, i4);
                return;
            case 3:
                TLMethod_messages_requestAppWebView tLMethod_messages_requestAppWebView = new TLMethod_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = indVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tLMethod_messages_requestAppWebView.app = tL_inputBotAppID;
                tLMethod_messages_requestAppWebView.write_allowed = indVar.k;
                tLMethod_messages_requestAppWebView.platform = "android";
                if (eVar instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar;
                    if (yx1Var.j() != null) {
                        q1 = pq7.q1(yx1Var.j());
                    } else {
                        q1 = pq7.o1(yx1Var.e);
                    }
                } else {
                    q1 = pq7.q1(indVar.m);
                }
                tLMethod_messages_requestAppWebView.peer = q1;
                tLMethod_messages_requestAppWebView.compact = indVar.o;
                tLMethod_messages_requestAppWebView.fullscreen = indVar.p;
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestAppWebView.start_param = indVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestAppWebView, new oy0(this, (byte) 5), 66);
                return;
            case 4:
                TLMethod_messages_requestMainWebView tLMethod_messages_requestMainWebView = new TLMethod_messages_requestMainWebView();
                tLMethod_messages_requestMainWebView.bot = pq7.v1(this.L).r1(indVar.c);
                tLMethod_messages_requestMainWebView.platform = "android";
                if (eVar instanceof yx1) {
                    yx1 yx1Var2 = (yx1) eVar;
                    if (yx1Var2.j() != null) {
                        m1 = pq7.q1(yx1Var2.j());
                    } else {
                        m1 = pq7.o1(yx1Var2.e);
                    }
                } else {
                    m1 = pq7.v1(this.L).m1(indVar.b);
                }
                tLMethod_messages_requestMainWebView.peer = m1;
                tLMethod_messages_requestMainWebView.compact = indVar.o;
                tLMethod_messages_requestMainWebView.fullscreen = indVar.p;
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestMainWebView.start_param = indVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestMainWebView, new oy0(this, (byte) 0), 66);
                return;
            case 5:
                TLMethod_messages_requestChatJoinWebView tLMethod_messages_requestChatJoinWebView = new TLMethod_messages_requestChatJoinWebView();
                tLMethod_messages_requestChatJoinWebView.platform = "android";
                tLMethod_messages_requestChatJoinWebView.query_id = indVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod_messages_requestChatJoinWebView, new oc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    kz0Var.q(this.L, indVar.f, false);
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
        l8c.a(0.35f, -0.1f, i);
        final ny0 ny0Var = new ny0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = ny0Var.a;
        h8c h8cVar = this.J;
        ny0Var.c(sparseIntArray, i2, h8cVar);
        this.Z = z;
        if (or2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        ny0Var.c(ny0Var.b, i4, h8cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(m93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = or2.f(floatValue, i3, i);
                    sz0 sz0Var = sz0.this;
                    sz0Var.V = f;
                    sz0Var.h();
                    rz0 rz0Var = sz0Var.f;
                    rz0Var.invalidate();
                    pz0 pz0Var = sz0Var.b0;
                    pz0Var.setBackgroundColor(sz0Var.V);
                    ny0 ny0Var2 = ny0Var;
                    ny0Var2.b(pz0Var, floatValue);
                    sz0Var.a = ny0Var2.a(l8c.rj);
                    rz0Var.invalidate();
                }
            });
            duration.addListener(new iz0(this, i3, i, ny0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            rz0 rz0Var = this.f;
            rz0Var.invalidate();
            int i5 = this.V;
            pz0 pz0Var = this.b0;
            pz0Var.setBackgroundColor(i5);
            ny0Var.b(pz0Var, 1.0f);
            this.a = ny0Var.a(l8c.rj);
            rz0Var.invalidate();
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
            cn.h2(n());
        } else {
            cn.O3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
