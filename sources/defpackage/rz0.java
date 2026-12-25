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
public final class rz0 extends Dialog implements r28, z01 {
    public static final HashSet e1 = new HashSet();
    public static final n4b f1;
    public static int g1;
    public amd A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public su0 G0;
    public final jz0 H;
    public boolean H0;
    public final pz0 I;
    public t01 I0;
    public final z6c J;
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
    public k7c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public d76 S0;
    public final Paint T;
    public js0 T0;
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
    public final oz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public cy c1;
    public h8b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final qz0 f;
    public vs0 f0;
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
    public final nz0 q0;
    public int r;
    public final ws0 r0;
    public final u01 s;
    public u51 s0;
    public is0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final q01 w;
    public boolean w0;
    public final iz0 x;
    public final af8 x0;
    public final FrameLayout.LayoutParams y;
    public final qy0 y0;
    public int z0;

    static {
        n4b n4bVar = new n4b(new oo0((byte) 10), new oo0((byte) 11));
        n4bVar.c = 100.0f;
        f1 = n4bVar;
        g1 = 0;
    }

    public rz0(Context context, z6c z6cVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        u01 u01Var;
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
        this.y0 = new qy0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = z6cVar;
        int v0 = d7c.v0(null, d7c.rj, false);
        this.b = v0;
        this.a = v0;
        iz0 iz0Var = new iz0((byte) 0, context, this);
        this.x = iz0Var;
        iz0Var.setAllowFullSizeSwipe(true);
        iz0Var.setShouldWaitWebViewScroll(true);
        int i = d7c.X5;
        jz0 jz0Var = new jz0(this, context, z6cVar, d7c.u0(i, z6cVar), (byte) 0);
        this.H = jz0Var;
        jz0Var.setOnVerifiedAge(this.P0);
        jz0Var.setDelegate(new mz0(this, context, z6cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = d7c.u0(i, z6cVar);
        int u0 = d7c.u0(d7c.U6, z6cVar);
        this.W = u0;
        cn.s3(this, u0, false, null);
        qz0 qz0Var = new qz0(this, context);
        this.f = qz0Var;
        qz0Var.setDelegate(new sy0(this, (byte) 0));
        FrameLayout.LayoutParams e = eff.e(-1, -1, 49);
        this.y = e;
        qz0Var.addView(iz0Var, e);
        nz0 nz0Var = new nz0(this, getContext(), z6cVar);
        this.q0 = nz0Var;
        nz0Var.setOnButtonClickListener(new ty0(this, (byte) 0));
        nz0Var.setOnResizeListener(new qy0(this, (byte) 3));
        qz0Var.addView(nz0Var, eff.e(-1, -2, 81));
        ws0 ws0Var = new ws0(getContext());
        this.r0 = ws0Var;
        ws0Var.setAlpha(0.0f);
        ws0Var.setVisibility(8);
        if (!cq7.w1(this.L).r4.U1.f && xwa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = iz0Var.getRenderNode();
        } else {
            obj = null;
        }
        ws0Var.setParentRenderNode(obj);
        qz0Var.addView(ws0Var, eff.e(-1, -1, 119));
        ws0Var.setOnCloseClickListener(new qy0(this, (byte) 4));
        ws0Var.setOnCollapseClickListener(new qy0(this, (byte) 5));
        ws0Var.setOnMenuClickListener(new qy0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = eff.e(-1, 200, 55);
        this.v0 = e2;
        qz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, z6cVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new bz0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = eff.e(-1, -2, 49);
        this.c0 = e3;
        qz0Var.addView((View) aVar, e3);
        ?? m52Var = new m52(context, z6cVar);
        this.I = m52Var;
        qz0Var.addView((View) m52Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        jz0Var.setWebViewProgressListener(new gy(this, (byte) 1));
        iz0Var.addView(jz0Var, eff.c(-1.0f, -1));
        iz0Var.setScrollListener(new qy0(this, (byte) 7));
        iz0Var.setScrollEndListener(new qy0(this, (byte) 8));
        iz0Var.setDelegate(new ry0(this));
        iz0Var.setIsKeyboardVisible(new ry0(this));
        af8 af8Var = new af8(context);
        this.x0 = af8Var;
        qz0Var.addView(af8Var, eff.c(-1.0f, -1));
        setContentView(qz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            u01Var = launchActivity.P();
        } else {
            u01Var = null;
        }
        this.s = u01Var;
        if (u01Var != null) {
            pu0 pu0Var = new pu0(qz0Var, (byte) 6);
            qy0 qy0Var = new qy0(this, (byte) 2);
            u01Var.M.add(pu0Var);
            u01Var.N.add(qy0Var);
            this.w = new q01(u01Var);
        }
    }

    public static void f(rz0 rz0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(i).b.bots;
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
        String a0 = uo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = uo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new bh(i, j, tL_attachMenuBot, runnable));
        k09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(z6c z6cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = d7c.s(-16777216, d7c.u0(d7c.b5, z6cVar));
            dxc dxcVar = new dxc() {
                @Override
                public final Object a(Object obj) {
                    int s2 = d7c.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", dxcVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.X5, z6cVar))));
            int i = d7c.U6;
            jSONObject.put("secondary_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(i, z6cVar))));
            jSONObject.put("text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.A6, z6cVar))));
            jSONObject.put("hint_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.B6, z6cVar))));
            jSONObject.put("link_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.D6, z6cVar))));
            jSONObject.put("button_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.xi, z6cVar))));
            jSONObject.put("button_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.Bi, z6cVar))));
            jSONObject.put("header_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.m8, z6cVar))));
            jSONObject.put("accent_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.k6, z6cVar))));
            jSONObject.put("section_header_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.F6, z6cVar))));
            jSONObject.put("subtitle_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.t6, z6cVar))));
            jSONObject.put("destructive_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.j7, z6cVar))));
            jSONObject.put("section_separator_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.X6, z6cVar))));
            jSONObject.put("bottom_bar_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(i, z6cVar))));
            return jSONObject;
        } catch (Exception e) {
            rk4.g(e, true);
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
            duration.setInterpolator(k93.f);
            this.X0.addUpdateListener(new oy0(this, color, i, (byte) 0));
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
            iz0 iz0Var = this.x;
            if (iz0Var != null) {
                iz0Var.setFullSize(p());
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
        if (z3 && !cq7.w1(this.L).r4.U1.f && xwa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ws0 ws0Var = this.r0;
        if (ws0Var != null) {
            h00 h00Var = ws0Var.e0;
            cn.r(h00Var);
            ws0Var.Q = z;
            if (!z2) {
                ws0Var.R.g(z, true);
            }
            ws0Var.invalidate();
            if (z) {
                cn.h3(h00Var, 2500L);
            }
            ws0 ws0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            ws0Var2.setParentRenderNode(obj);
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
            iz0 iz0Var = this.x;
            h8b h8bVar = iz0Var.w;
            if (h8bVar != null) {
                h8bVar.d();
            }
            h8b h8bVar2 = iz0Var.K;
            if (h8bVar2 != null) {
                h8bVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            iz0 iz0Var2 = this.x;
            if (z) {
                iz0Var2.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                iz0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cn.M(24.0f));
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
            ofFloat.addUpdateListener(new ez0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new fz0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(k93.h);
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
        oz0 oz0Var = this.b0;
        if (z) {
            i = 8;
        }
        oz0Var.setVisibility(i);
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
        nz0 nz0Var = this.q0;
        Paint paint = nz0Var.a;
        nz0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            nz0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new oy0(this, i2, i, (byte) 1));
            duration.addListener(new gz0(this, i2, i, (byte) 0));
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
        this.W0.addUpdateListener(new py0(this, (byte) 0));
        this.W0.setInterpolator(k93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = d7c.A6;
            z6c z6cVar = this.J;
            int u0 = d7c.u0(i, z6cVar);
            oz0 oz0Var = this.b0;
            oz0Var.setTitleColor(u0);
            oz0Var.M(d7c.u0(i, z6cVar), false);
            oz0Var.L(d7c.u0(d7c.o8, z6cVar), false);
            oz0Var.N(d7c.u0(d7c.A8, z6cVar), false);
            oz0Var.O(d7c.u0(d7c.y8, z6cVar), false, false);
            oz0Var.O(d7c.u0(d7c.z8, z6cVar), true, false);
            oz0Var.P(d7c.u0(d7c.C5, z6cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        u51 u51Var;
        boolean z;
        ks0 c = ks0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        js0 js0Var = c.f;
        boolean z2 = true;
        if (js0Var == null) {
            u51 u51Var2 = this.s0;
            if (u51Var2 != null) {
                u51Var2.b();
                this.s0 = null;
            }
        } else if ((js0Var.c() && !js0Var.l) || js0Var.k) {
            if (this.T0 != js0Var && (u51Var = this.s0) != null) {
                u51Var.b();
                this.s0 = null;
            }
            u51 u51Var3 = this.s0;
            if (u51Var3 == null || !u51Var3.m) {
                this.T0 = js0Var;
                is0 is0Var = new is0(getContext(), this.J);
                this.t0 = is0Var;
                u51 f = u51.f(this.u0, is0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(js0Var)) {
                this.s0 = null;
            }
            js0Var.k = false;
            js0Var.l = true;
        } else {
            is0 is0Var2 = this.t0;
            if (is0Var2 != null) {
                this.T0 = js0Var;
                if (is0Var2.g(js0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            js0 js0Var2 = (js0) entry.getKey();
            c8Var.setText(js0Var2.c);
            if (!js0Var2.c()) {
                c8Var.setSubtext(cn.j0(js0Var2.g, false, false));
            } else {
                Pair b = js0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false) + " / " + cn.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (js0Var2.c()) {
                c8Var.setRightIcon(2131232111);
                c8Var.b.setPadding(0, 0, cn.M(32.0f), 0);
            } else if (js0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, js0Var2, (byte) 25));
        }
        vs0 vs0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((js0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (vs0Var.e != z) {
            vs0Var.e = z;
            vs0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((js0) obj3).c()) {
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
        is0 is0Var = this.t0;
        if (is0Var == null) {
            return;
        }
        if (this.i0) {
            is0Var.setArrow(cn.Y1(this.k0, cn.M(24.0f), cn.M(26.0f)));
        } else if (this.c > 0.5f) {
            is0Var.setArrow(cn.M(24.0f));
        } else {
            is0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ws0 ws0Var = this.r0;
        Rect rect = this.n;
        ws0Var.setInsets(rect);
        boolean z = this.i0;
        jz0 jz0Var = this.H;
        qz0 qz0Var = this.f;
        nz0 nz0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (nz0Var != null && nz0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (nz0Var != null && nz0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = cn.M(46.0f);
            jz0Var.N(rect2, false);
            jz0Var.M(M, false);
            qz0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            jz0Var.N(new Rect(0, 0, 0, 0), false);
            jz0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            u01 u01Var = this.s;
            if (u01Var != null) {
                i = u01Var.L;
            } else {
                i = 0;
            }
            qz0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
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
        iz0 iz0Var = this.x;
        if (!z3) {
            iz0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                iz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                iz0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f));
            }
            iz0Var.setSwipeOffsetAnimationDisallowed(false);
            iz0Var.c();
            iz0Var.invalidate();
            iz0Var.requestLayout();
        }
        if (iz0Var != null) {
            iz0Var.setFullSize(p());
        }
        nz0Var.requestLayout();
        qz0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        ws0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (cn.S1() || mr2.h(d7c.v0(null, d7c.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        qz0 qz0Var = this.f;
        int systemUiVisibility = qz0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        qz0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        gy0 webView;
        jz0 jz0Var = this.H;
        if (jz0Var == null || (webView = jz0Var.getWebView()) == null) {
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
            qz0 qz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                nz0 nz0Var = this.q0;
                if ((nz0Var == null || nz0Var.getTotalHeight() <= 0) && !qz0Var.b0) {
                    qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final t01 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        t01 t01Var = new t01();
        t01Var.q = this.V;
        t01Var.p = this.z0;
        t01Var.n = this.Z;
        t01Var.o = this.a0;
        t01Var.r = this.U.getColor();
        t01Var.a = this.A0;
        boolean z4 = false;
        jz0 jz0Var = this.H;
        if (jz0Var != null && jz0Var.R) {
            z = true;
        } else {
            z = false;
        }
        t01Var.t = z;
        t01Var.D = d7c.I.o();
        gy0 gy0Var = null;
        if (jz0Var != null) {
            str = jz0Var.getUrlLoaded();
        } else {
            str = null;
        }
        t01Var.x = str;
        if (jz0Var != null && jz0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        t01Var.e = z2;
        if (jz0Var != null) {
            str2 = jz0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        t01Var.f = str2;
        iz0 iz0Var = this.x;
        if ((iz0Var == null || iz0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        t01Var.j = z3;
        t01Var.z = this.i0;
        t01Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        t01Var.B = booleanValue;
        if (iz0Var != null) {
            f = iz0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        t01Var.k = f;
        t01Var.C = this.F0;
        t01Var.u = this.B0;
        t01Var.y = this.w0;
        t01Var.v = this.g0;
        if (iz0Var == null || iz0Var.Q) {
            z4 = true;
        }
        t01Var.l = z4;
        t01Var.w = this.q0.e;
        t01Var.s = this.W;
        su0 su0Var = this.G0;
        if (su0Var != null) {
            su0Var.b();
        }
        t01Var.K = this.G0;
        if (jz0Var != null) {
            gy0Var = jz0Var.getWebView();
        }
        if (gy0Var != null) {
            jz0Var.J();
            t01Var.b = gy0Var;
            t01Var.d = jz0Var.getBotProxy();
            t01Var.g = gy0Var.getWidth();
            t01Var.h = gy0Var.getHeight();
            gy0Var.onPause();
        }
        boolean z5 = this.a1;
        t01Var.G = z5;
        if (z5) {
            t01Var.H = this.b1;
        }
        t01Var.L = this.H0;
        this.I0 = t01Var;
        return t01Var;
    }

    @Override
    public final a11 d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == v28.w4) {
            this.f.invalidate();
            this.H.n.b(d7c.u0(d7c.X5, this.J), 153);
            F();
            J();
        } else if (i == v28.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return mr2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = d7c.I.o();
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
        qz0 qz0Var = this.f;
        if (qz0Var != null) {
            qz0Var.invalidate();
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
            this.x.addView(cyVar, eff.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new vy0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cn.X3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(n01 n01Var) {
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
        v28.f(this.L).n(this, v28.B1);
        v28.f(this.L).n(this, v28.Q3);
        v28.e().n(this, v28.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            h8b h8bVar = this.d;
            if (h8bVar != null) {
                h8bVar.m.i = 0.0d;
                h8bVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            nz0 nz0Var = this.q0;
            if (nz0Var != null) {
                nz0Var.animate().translationY(nz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(k93.h).start();
            }
            this.H.f();
            iz0 iz0Var = this.x;
            int height = iz0Var.getHeight();
            if (nz0Var != null) {
                i = nz0Var.getTotalHeight();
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
            iz0Var.e(J + i2, true, new qy0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        if (ownerActivity == null) {
            return cn.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        amd amdVar = this.A0;
        if (amdVar != null && amdVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            h8b h8bVar = new h8b(this, f1);
            i8b i8bVar = new i8b();
            i8bVar.b(1200.0f);
            i8bVar.a(1.0f);
            h8bVar.m = i8bVar;
            this.d = h8bVar;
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
        nz0 nz0Var;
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
        qz0 qz0Var = this.f;
        qz0Var.setFitsSystemWindows(true);
        qz0Var.setSystemUiVisibility(1792);
        qz0Var.setOnApplyWindowInsetsListener(new yy0(this, (byte) 0));
        if (this.i0 && ((nz0Var = this.q0) == null || nz0Var.getTotalHeight() <= 0)) {
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() | 2);
        } else {
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (mr2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            cn.m3(this, z);
        }
        v28.e().b(this, v28.w4);
        v28.f(this.L).b(this, v28.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        h8b h8bVar = this.d;
        if (h8bVar != null) {
            h8bVar.d();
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
        fpd fpdVar = ipd.h(view, windowInsets).a;
        x26 f = fpdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        x26 f2 = fpdVar.f(647);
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
        int i4 = fpdVar.f(8).d;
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
            rk4.g(e, true);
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
                i57 e0 = i57.e0(this.L);
                long j = this.A0.c;
                TLRPC.User b2 = e0.getMessagesController().b2(Long.valueOf(j));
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
                    Collections.sort(e0.p1, new gm6((byte) 6));
                    if (e0.p1.size() > 20) {
                        pl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new x37(e0, j, 2, tL_topPeer.rating));
                    e0.getNotificationCenter().k(v28.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cn.h3(this.y0, max);
            iz0 iz0Var = this.x;
            if (iz0Var != null) {
                iz0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!cn.O1(getContext())) {
            return;
        }
        E(true);
        qz0 qz0Var = this.f;
        qz0Var.setAlpha(0.0f);
        qz0Var.addOnLayoutChangeListener(new dz0(this, (byte) 0));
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
            TLRPC.User b2 = cq7.w1(this.L).b2(Long.valueOf(this.M));
            if (b2 != null) {
                str = h03.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = uo6.M0(2131752860, null);
            alertDialog$Builder.j(uo6.M0(2131752859, null), new ry0(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.show();
            ((TextView) efVar.d(-1)).setTextColor(d7c.u0(d7c.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.w():void");
    }

    public final void x(e eVar, amd amdVar) {
        boolean z;
        TLRPC.User b2;
        CharSequence charSequence;
        TLRPC.UserFull c2;
        TLRPC.User user;
        s6 s6Var;
        oz0 oz0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer r1;
        TLRPC.InputPeer n1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.A0 = amdVar;
        int i = amdVar.a;
        this.L = i;
        this.N = amdVar.b;
        this.M = amdVar.c;
        this.P = amdVar.h;
        this.Q = amdVar.i;
        String str = amdVar.e;
        this.R = str;
        if (amdVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = cq7.w1(i).b2(Long.valueOf(this.M));
            charSequence = lvc.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            charSequence = s24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        oz0 oz0Var2 = this.b0;
        oz0Var2.setTitle(charSequence);
        if (z) {
            c2 = null;
        } else {
            c2 = cq7.w1(this.L).c2(this.M);
        }
        z6c z6cVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (user = c2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            f8c.x(oz0Var2.getTitleTextView(), this.Q0, d7c.xi, z6cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            oz0Var2.getTitleTextView().setDrawablePadding(cn.M(2.0f));
            oz0Var2.getTitleTextView().i(new rs5(this, (byte) 2));
        }
        ws0 ws0Var = this.r0;
        if (ws0Var != null) {
            if (z) {
                r = amdVar.e;
            } else {
                r = lvc.r(b2);
            }
            if (b2 != null && b2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            ws0Var.a0 = new t3c(r, 13.0f, cn.o());
            if (!z6) {
                ws0Var.b0 = null;
                ws0Var.c0 = null;
            } else {
                ws0Var.b0 = ws0Var.getContext().getResources().getDrawable(2131232831).mutate();
                ws0Var.c0 = ws0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        s6 z7 = oz0Var2.z();
        z7.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = z7;
                oz0Var = oz0Var2;
                if (tL_attachMenuBot.bot_id == this.M) {
                    break;
                }
                z7 = s6Var;
                oz0Var2 = oz0Var;
            } else {
                s6Var = z7;
                oz0Var = oz0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.J0 && !z) {
            if (c2 != null) {
                TL_bots.BotInfo botInfo = c2.bot_info;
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
                cq7.w1(this.L).k3(b2, 0, true, new ty0(this, (byte) 1));
            }
            if (amdVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230875);
        } else {
            s6Var2 = s6Var;
        }
        vs0 vs0Var = new vs0(getContext());
        this.f0 = vs0Var;
        t7 c = s6Var2.c(0, vs0Var);
        this.e0 = c;
        c.setOnClickListener(new vy0(this, (byte) 1));
        oz0Var.setActionBarMenuOnItemClick(new bz0(this, (byte) 0));
        JSONObject u = u(z6cVar, false);
        jz0 jz0Var = this.H;
        jz0Var.setBotUser(b2);
        if (!z) {
            jz0Var.p(this.L, this.M);
            TLRPC.User user2 = amdVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                i57.e0(this.L);
                if (!i57.C0(i57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = cq7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        mk4.I(this.L);
                        if (!mk4.M(user2.photo.photo_small, null, true, true).exists()) {
                            i57.e0(this.L).o1(tz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (amdVar.q != null) {
            s();
            return;
        }
        int i3 = amdVar.g;
        int i4 = v28.B1;
        switch (i3) {
            case 0:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView.peer = cq7.w1(this.L).n1(this.N);
                tLMethod_messages_requestWebView.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestWebView.platform = "android";
                tLMethod_messages_requestWebView.compact = amdVar.o;
                tLMethod_messages_requestWebView.fullscreen = amdVar.p;
                String str2 = amdVar.f;
                if (str2 != null) {
                    tLMethod_messages_requestWebView.url = str2;
                }
                if (this.P != 0) {
                    epa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = cq7.w1(this.L).n1(this.Q);
                        tLMethod_messages_requestWebView.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = cq7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView, new ny0(this, (byte) 4));
                v28.f(this.L).b(this, i4);
                return;
            case 1:
                TLMethod_messages_requestSimpleWebView tLMethod_messages_requestSimpleWebView = new TLMethod_messages_requestSimpleWebView();
                if ((amdVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_switch_webview = z2;
                tLMethod_messages_requestSimpleWebView.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestSimpleWebView.platform = "android";
                if ((amdVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_side_menu = z3;
                tLMethod_messages_requestSimpleWebView.compact = amdVar.o;
                tLMethod_messages_requestSimpleWebView.fullscreen = amdVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                }
                if (!TextUtils.isEmpty(amdVar.f)) {
                    tLMethod_messages_requestSimpleWebView.url = amdVar.f;
                }
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestSimpleWebView.start_param = amdVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestSimpleWebView, new ny0(this, (byte) 3));
                return;
            case 2:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView2 = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView2.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestWebView2.peer = cq7.w1(this.L).n1(this.M);
                tLMethod_messages_requestWebView2.platform = "android";
                tLMethod_messages_requestWebView2.compact = amdVar.o;
                tLMethod_messages_requestWebView2.fullscreen = amdVar.p;
                tLMethod_messages_requestWebView2.url = amdVar.f;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView2, new ny0(this, (byte) 2));
                v28.f(this.L).b(this, i4);
                return;
            case 3:
                TLMethod_messages_requestAppWebView tLMethod_messages_requestAppWebView = new TLMethod_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = amdVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tLMethod_messages_requestAppWebView.app = tL_inputBotAppID;
                tLMethod_messages_requestAppWebView.write_allowed = amdVar.k;
                tLMethod_messages_requestAppWebView.platform = "android";
                if (eVar instanceof wx1) {
                    wx1 wx1Var = (wx1) eVar;
                    if (wx1Var.j() != null) {
                        r1 = cq7.r1(wx1Var.j());
                    } else {
                        r1 = cq7.p1(wx1Var.e);
                    }
                } else {
                    r1 = cq7.r1(amdVar.m);
                }
                tLMethod_messages_requestAppWebView.peer = r1;
                tLMethod_messages_requestAppWebView.compact = amdVar.o;
                tLMethod_messages_requestAppWebView.fullscreen = amdVar.p;
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestAppWebView.start_param = amdVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestAppWebView, new ny0(this, (byte) 5), 66);
                return;
            case 4:
                TLMethod_messages_requestMainWebView tLMethod_messages_requestMainWebView = new TLMethod_messages_requestMainWebView();
                tLMethod_messages_requestMainWebView.bot = cq7.w1(this.L).s1(amdVar.c);
                tLMethod_messages_requestMainWebView.platform = "android";
                if (eVar instanceof wx1) {
                    wx1 wx1Var2 = (wx1) eVar;
                    if (wx1Var2.j() != null) {
                        n1 = cq7.r1(wx1Var2.j());
                    } else {
                        n1 = cq7.p1(wx1Var2.e);
                    }
                } else {
                    n1 = cq7.w1(this.L).n1(amdVar.b);
                }
                tLMethod_messages_requestMainWebView.peer = n1;
                tLMethod_messages_requestMainWebView.compact = amdVar.o;
                tLMethod_messages_requestMainWebView.fullscreen = amdVar.p;
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestMainWebView.start_param = amdVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestMainWebView, new ny0(this, (byte) 0), 66);
                return;
            case 5:
                TLMethod_messages_requestChatJoinWebView tLMethod_messages_requestChatJoinWebView = new TLMethod_messages_requestChatJoinWebView();
                tLMethod_messages_requestChatJoinWebView.platform = "android";
                tLMethod_messages_requestChatJoinWebView.query_id = amdVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod_messages_requestChatJoinWebView, new oc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    jz0Var.q(this.L, amdVar.f, false);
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
        d7c.a(0.35f, -0.1f, i);
        final my0 my0Var = new my0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = my0Var.a;
        z6c z6cVar = this.J;
        my0Var.c(sparseIntArray, i2, z6cVar);
        this.Z = z;
        if (mr2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        my0Var.c(my0Var.b, i4, z6cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = mr2.f(floatValue, i3, i);
                    rz0 rz0Var = rz0.this;
                    rz0Var.V = f;
                    rz0Var.h();
                    qz0 qz0Var = rz0Var.f;
                    qz0Var.invalidate();
                    oz0 oz0Var = rz0Var.b0;
                    oz0Var.setBackgroundColor(rz0Var.V);
                    my0 my0Var2 = my0Var;
                    my0Var2.b(oz0Var, floatValue);
                    rz0Var.a = my0Var2.a(d7c.rj);
                    qz0Var.invalidate();
                }
            });
            duration.addListener(new hz0(this, i3, i, my0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            qz0 qz0Var = this.f;
            qz0Var.invalidate();
            int i5 = this.V;
            oz0 oz0Var = this.b0;
            oz0Var.setBackgroundColor(i5);
            my0Var.b(oz0Var, 1.0f);
            this.a = my0Var.a(d7c.rj);
            qz0Var.invalidate();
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
