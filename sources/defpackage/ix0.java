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
public final class ix0 extends Dialog implements jr7, py0 {
    public static final HashSet b1 = new HashSet();
    public static final ara c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public is0 D0;
    public final ax0 E;
    public boolean E0;
    public final gx0 F;
    public jy0 F0;
    public final ysb G;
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
    public jtb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public ix5 P0;
    public final Paint Q;
    public wp0 Q0;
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
    public final fx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public bw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public iq0 c0;
    public tua d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final hx0 f;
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
    public final ex0 n0;
    public final jq0 o0;
    public h31 p0;
    public vp0 q0;
    public int r;
    public final FrameLayout r0;
    public final ky0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final o38 u0;
    public final hw0 v0;
    public final gy0 w;
    public int w0;
    public final zw0 x;
    public x4d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        ara araVar = new ara(new cn0((byte) 8), new cn0((byte) 9));
        araVar.c = 100.0f;
        c1 = araVar;
        d1 = 0;
    }

    public ix0(Context context, ysb ysbVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        ky0 ky0Var;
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
        this.v0 = new hw0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = ysbVar;
        int w0 = ctb.w0(null, ctb.zj, false);
        this.b = w0;
        this.a = w0;
        zw0 zw0Var = new zw0((byte) 0, context, this);
        this.x = zw0Var;
        zw0Var.setAllowFullSizeSwipe(true);
        zw0Var.setShouldWaitWebViewScroll(true);
        int i = ctb.d6;
        ax0 ax0Var = new ax0(this, context, ysbVar, ctb.v0(i, ysbVar), (byte) 0);
        this.E = ax0Var;
        ax0Var.setOnVerifiedAge(this.M0);
        ax0Var.setDelegate(new dx0(this, context, ysbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = ctb.v0(i, ysbVar);
        int v0 = ctb.v0(ctb.a7, ysbVar);
        this.T = v0;
        gl.p3(this, v0, false, null);
        hx0 hx0Var = new hx0(this, context);
        this.f = hx0Var;
        hx0Var.setDelegate(new jw0(this, (byte) 0));
        FrameLayout.LayoutParams e = uxe.e(-1, -1, 49);
        this.y = e;
        hx0Var.addView(zw0Var, e);
        ex0 ex0Var = new ex0(this, getContext(), ysbVar);
        this.n0 = ex0Var;
        ex0Var.setOnButtonClickListener(new kw0(this, (byte) 0));
        ex0Var.setOnResizeListener(new hw0(this, (byte) 3));
        hx0Var.addView(ex0Var, uxe.e(-1, -2, 81));
        jq0 jq0Var = new jq0(getContext());
        this.o0 = jq0Var;
        jq0Var.setAlpha(0.0f);
        jq0Var.setVisibility(8);
        if (!fg7.s1(this.I).l4.O1.f && vja.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = zw0Var.getRenderNode();
        } else {
            obj = null;
        }
        jq0Var.setParentRenderNode(obj);
        hx0Var.addView(jq0Var, uxe.e(-1, -1, 119));
        jq0Var.setOnCloseClickListener(new hw0(this, (byte) 4));
        jq0Var.setOnCollapseClickListener(new hw0(this, (byte) 5));
        jq0Var.setOnMenuClickListener(new hw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = uxe.e(-1, 200, 55);
        this.s0 = e2;
        hx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231243).mutate();
        ?? aVar = new a(context, ysbVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231275);
        F();
        aVar.setActionBarMenuOnItemClick(new sw0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = uxe.e(-1, -2, 49);
        this.Z = e3;
        hx0Var.addView((View) aVar, e3);
        ?? y22Var = new y22(context, ysbVar);
        this.F = y22Var;
        hx0Var.addView((View) y22Var, uxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ax0Var.setWebViewProgressListener(new fw(this, (byte) 1));
        zw0Var.addView(ax0Var, uxe.c(-1.0f, -1));
        zw0Var.setScrollListener(new hw0(this, (byte) 7));
        zw0Var.setScrollEndListener(new hw0(this, (byte) 8));
        zw0Var.setDelegate(new iw0(this));
        zw0Var.setIsKeyboardVisible(new iw0(this));
        o38 o38Var = new o38(context);
        this.u0 = o38Var;
        hx0Var.addView(o38Var, uxe.c(-1.0f, -1));
        setContentView(hx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            ky0Var = launchActivity.O();
        } else {
            ky0Var = null;
        }
        this.s = ky0Var;
        if (ky0Var != null) {
            gs0 gs0Var = new gs0(hx0Var, (byte) 4);
            hw0 hw0Var = new hw0(this, (byte) 2);
            ky0Var.J.add(gs0Var);
            ky0Var.K.add(hw0Var);
            this.w = new gy0(ky0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ov6.d0(i).b.bots;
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
        String a0 = ve6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = ve6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(ve6.M0(2131747550, null), new ef(i, j, tL_attachMenuBot, runnable));
        yo8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(ysb ysbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = ctb.v(-16777216, ctb.v0(ctb.h5, ysbVar));
            thc thcVar = new thc() {
                @Override
                public final Object a(Object obj) {
                    int v2 = ctb.v(v, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(v2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", thcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.d6, ysbVar))));
            int i = ctb.a7;
            jSONObject.put("secondary_bg_color", thcVar.a(Integer.valueOf(ctb.v0(i, ysbVar))));
            jSONObject.put("text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.G6, ysbVar))));
            jSONObject.put("hint_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.H6, ysbVar))));
            jSONObject.put("link_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.J6, ysbVar))));
            jSONObject.put("button_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.Fi, ysbVar))));
            jSONObject.put("button_text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.Ji, ysbVar))));
            jSONObject.put("header_bg_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.s8, ysbVar))));
            jSONObject.put("accent_text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.q6, ysbVar))));
            jSONObject.put("section_header_text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.L6, ysbVar))));
            jSONObject.put("subtitle_text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.z6, ysbVar))));
            jSONObject.put("destructive_text_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.p7, ysbVar))));
            jSONObject.put("section_separator_color", thcVar.a(Integer.valueOf(ctb.v0(ctb.d7, ysbVar))));
            jSONObject.put("bottom_bar_bg_color", thcVar.a(Integer.valueOf(ctb.v0(i, ysbVar))));
            return jSONObject;
        } catch (Exception e) {
            ae4.g(e, true);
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
            duration.setInterpolator(q53.f);
            this.U0.addUpdateListener(new fw0(this, color, i, (byte) 0));
            this.U0.addListener(new cn(this, i, (byte) 1));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        bw bwVar = this.Z0;
        if (bwVar != null) {
            if (gl.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            bwVar.b(z2, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            zw0 zw0Var = this.x;
            if (zw0Var != null) {
                zw0Var.setFullSize(p());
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
        if (z3 && !fg7.s1(this.I).l4.O1.f && vja.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jq0 jq0Var = this.o0;
        if (jq0Var != null) {
            rz rzVar = jq0Var.b0;
            gl.r(rzVar);
            jq0Var.N = z;
            if (!z2) {
                jq0Var.O.f(z, true);
            }
            jq0Var.invalidate();
            if (z) {
                gl.e3(rzVar, 2500L);
            }
            jq0 jq0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            jq0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (gl.P1() && !gl.E && !gl.O1()) {
                int i2 = gl.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -gl.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -gl.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
            zw0 zw0Var = this.x;
            tua tuaVar = zw0Var.w;
            if (tuaVar != null) {
                tuaVar.d();
            }
            tua tuaVar2 = zw0Var.H;
            if (tuaVar2 != null) {
                tuaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            zw0 zw0Var2 = this.x;
            if (z) {
                zw0Var2.setTopActionBarOffsetY(-gl.M(24.0f));
            } else {
                zw0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - gl.M(24.0f));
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
            this.x.setTranslationY(gl.S1(f4, f6, this.i0));
            this.x.setTranslationX(gl.S1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(gl.S1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new vw0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new ww0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(q53.h);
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
        fx0 fx0Var = this.Y;
        if (z) {
            i = 8;
        }
        fx0Var.setVisibility(i);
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
        ex0 ex0Var = this.n0;
        Paint paint = ex0Var.a;
        ex0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            ex0Var.d.a(i, true);
            this.T = i;
            i();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new fw0(this, i2, i, (byte) 1));
            duration.addListener(new xw0(this, i2, i, (byte) 0));
            duration.start();
        }
        gl.p3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new gw0(this, (byte) 0));
        this.T0.setInterpolator(q53.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = ctb.G6;
            ysb ysbVar = this.G;
            int v0 = ctb.v0(i, ysbVar);
            fx0 fx0Var = this.Y;
            fx0Var.setTitleColor(v0);
            fx0Var.L(ctb.v0(i, ysbVar), false);
            fx0Var.K(ctb.v0(ctb.u8, ysbVar), false);
            fx0Var.M(ctb.v0(ctb.G8, ysbVar), false);
            fx0Var.N(ctb.v0(ctb.E8, ysbVar), false, false);
            fx0Var.N(ctb.v0(ctb.F8, ysbVar), true, false);
            fx0Var.O(ctb.v0(ctb.I5, ysbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        h31 h31Var;
        boolean z;
        xp0 c = xp0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        wp0 wp0Var = c.f;
        boolean z2 = true;
        if (wp0Var == null) {
            h31 h31Var2 = this.p0;
            if (h31Var2 != null) {
                h31Var2.b();
                this.p0 = null;
            }
        } else if ((wp0Var.c() && !wp0Var.l) || wp0Var.k) {
            if (this.Q0 != wp0Var && (h31Var = this.p0) != null) {
                h31Var.b();
                this.p0 = null;
            }
            h31 h31Var3 = this.p0;
            if (h31Var3 == null || !h31Var3.m) {
                this.Q0 = wp0Var;
                vp0 vp0Var = new vp0(getContext(), this.G);
                this.q0 = vp0Var;
                h31 f = h31.f(this.r0, vp0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(wp0Var)) {
                this.p0 = null;
            }
            wp0Var.k = false;
            wp0Var.l = true;
        } else {
            vp0 vp0Var2 = this.q0;
            if (vp0Var2 != null) {
                this.Q0 = wp0Var;
                if (vp0Var2.g(wp0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            wp0 wp0Var2 = (wp0) entry.getKey();
            a8Var.setText(wp0Var2.c);
            if (!wp0Var2.c()) {
                a8Var.setSubtext(gl.j0(wp0Var2.g, false, false));
            } else {
                Pair b = wp0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false) + " / " + gl.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (wp0Var2.c()) {
                a8Var.setRightIcon(2131232104);
                a8Var.b.setPadding(0, 0, gl.M(32.0f), 0);
            } else if (wp0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, wp0Var2, (byte) 25));
        }
        iq0 iq0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((wp0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (iq0Var.e != z) {
            iq0Var.e = z;
            iq0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((wp0) obj3).c()) {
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
        vp0 vp0Var = this.q0;
        if (vp0Var == null) {
            return;
        }
        if (this.f0) {
            vp0Var.setArrow(gl.V1(this.h0, gl.M(24.0f), gl.M(26.0f)));
        } else if (this.c > 0.5f) {
            vp0Var.setArrow(gl.M(24.0f));
        } else {
            vp0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        jq0 jq0Var = this.o0;
        Rect rect = this.n;
        jq0Var.setInsets(rect);
        boolean z = this.f0;
        ax0 ax0Var = this.E;
        hx0 hx0Var = this.f;
        ex0 ex0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (ex0Var != null && ex0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (ex0Var != null && ex0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = gl.M(46.0f);
            ax0Var.N(rect2, false);
            ax0Var.M(M, false);
            hx0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            ax0Var.N(new Rect(0, 0, 0, 0), false);
            ax0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            ky0 ky0Var = this.s;
            if (ky0Var != null) {
                i = ky0Var.I;
            } else {
                i = 0;
            }
            hx0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = gl.M(24.0f);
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
        zw0 zw0Var = this.x;
        if (!z3) {
            zw0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                zw0Var.setTopActionBarOffsetY(-gl.M(24.0f));
            } else {
                zw0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f));
            }
            zw0Var.setSwipeOffsetAnimationDisallowed(false);
            zw0Var.c();
            zw0Var.invalidate();
            zw0Var.requestLayout();
        }
        if (zw0Var != null) {
            zw0Var.setFullSize(p());
        }
        ex0Var.requestLayout();
        hx0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        jq0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (gl.P1() || yn2.h(ctb.w0(null, ctb.d6, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        hx0 hx0Var = this.f;
        int systemUiVisibility = hx0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        hx0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        yv0 webView;
        ax0 ax0Var = this.E;
        if (ax0Var == null || (webView = ax0Var.getWebView()) == null) {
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
            hx0 hx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                ex0 ex0Var = this.n0;
                if ((ex0Var == null || ex0Var.getTotalHeight() <= 0) && !hx0Var.n0) {
                    hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final jy0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        jy0 jy0Var = new jy0();
        jy0Var.q = this.S;
        jy0Var.p = this.w0;
        jy0Var.n = this.W;
        jy0Var.o = this.X;
        jy0Var.r = this.R.getColor();
        jy0Var.a = this.x0;
        boolean z4 = false;
        ax0 ax0Var = this.E;
        if (ax0Var != null && ax0Var.O) {
            z = true;
        } else {
            z = false;
        }
        jy0Var.t = z;
        jy0Var.D = ctb.I.o();
        yv0 yv0Var = null;
        if (ax0Var != null) {
            str = ax0Var.getUrlLoaded();
        } else {
            str = null;
        }
        jy0Var.x = str;
        if (ax0Var != null && ax0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jy0Var.e = z2;
        if (ax0Var != null) {
            str2 = ax0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        jy0Var.f = str2;
        zw0 zw0Var = this.x;
        if ((zw0Var == null || zw0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        jy0Var.j = z3;
        jy0Var.z = this.f0;
        jy0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        jy0Var.B = booleanValue;
        if (zw0Var != null) {
            f = zw0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        jy0Var.k = f;
        jy0Var.C = this.C0;
        jy0Var.u = this.y0;
        jy0Var.y = this.t0;
        jy0Var.v = this.d0;
        if (zw0Var == null || zw0Var.N) {
            z4 = true;
        }
        jy0Var.l = z4;
        jy0Var.w = this.n0.e;
        jy0Var.s = this.T;
        is0 is0Var = this.D0;
        if (is0Var != null) {
            is0Var.b();
        }
        jy0Var.K = this.D0;
        if (ax0Var != null) {
            yv0Var = ax0Var.getWebView();
        }
        if (yv0Var != null) {
            ax0Var.J();
            jy0Var.b = yv0Var;
            jy0Var.d = ax0Var.getBotProxy();
            jy0Var.g = yv0Var.getWidth();
            jy0Var.h = yv0Var.getHeight();
            yv0Var.onPause();
        }
        boolean z5 = this.X0;
        jy0Var.G = z5;
        if (z5) {
            jy0Var.H = this.Y0;
        }
        jy0Var.L = this.E0;
        this.F0 = jy0Var;
        return jy0Var;
    }

    @Override
    public final qy0 mo22d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == nr7.q4) {
            this.f.invalidate();
            this.E.n.b(ctb.v0(ctb.d6, this.G), 153);
            F();
            J();
        } else if (i == nr7.L3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return yn2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = ctb.I.o();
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
        hx0 hx0Var = this.f;
        if (hx0Var != null) {
            hx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            bw bwVar = new bw(getContext());
            this.Z0 = bwVar;
            this.x.addView(bwVar, uxe.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new mw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            gl.U3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(ey0 ey0Var) {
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
        gl.r(this.v0);
        nr7.f(this.I).n(this, nr7.z1);
        nr7.f(this.I).n(this, nr7.L3);
        nr7.e().n(this, nr7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            tua tuaVar = this.d;
            if (tuaVar != null) {
                tuaVar.m.i = 0.0d;
                tuaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            ex0 ex0Var = this.n0;
            if (ex0Var != null) {
                ex0Var.animate().translationY(ex0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(q53.h).start();
            }
            this.E.f();
            zw0 zw0Var = this.x;
            int height = zw0Var.getHeight();
            if (ex0Var != null) {
                i = ex0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int Q = this.f.Q() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = gl.M(200.0f);
            } else {
                i2 = 0;
            }
            zw0Var.e(Q + i2, true, new hw0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        if (ownerActivity == null) {
            return gl.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        x4d x4dVar = this.x0;
        if (x4dVar != null && x4dVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            tua tuaVar = new tua(this, c1);
            uua uuaVar = new uua();
            uuaVar.b(1200.0f);
            uuaVar.a(1.0f);
            tuaVar.m = uuaVar;
            this.d = tuaVar;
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
        ex0 ex0Var;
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
            ag.d(attributes, 1);
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        hx0 hx0Var = this.f;
        hx0Var.setFitsSystemWindows(true);
        hx0Var.setSystemUiVisibility(1792);
        hx0Var.setOnApplyWindowInsetsListener(new pw0(this, (byte) 0));
        if (this.f0 && ((ex0Var = this.n0) == null || ex0Var.getTotalHeight() <= 0)) {
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() | 2);
        } else {
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (yn2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            gl.j3(this, z);
        }
        nr7.e().b(this, nr7.q4);
        nr7.f(this.I).b(this, nr7.L3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        tua tuaVar = this.d;
        if (tuaVar != null) {
            tuaVar.d();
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
        b8d b8dVar = e8d.h(view, windowInsets).a;
        lt5 f = b8dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        lt5 f2 = b8dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = gl.X(getContext());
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
            Typeface typeface = gl.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = b8dVar.f(8).d;
        if (i4 > rect.bottom && i4 > gl.M(20.0f)) {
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
            ae4.g(e, true);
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
                ov6 d0 = ov6.d0(this.I);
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
                    Collections.sort(d0.m1, new jc6((byte) 5));
                    if (d0.m1.size() > 20) {
                        of4.w(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new gu6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(nr7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            gl.e3(this.v0, max);
            zw0 zw0Var = this.x;
            if (zw0Var != null) {
                zw0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        E(true);
        hx0 hx0Var = this.f;
        hx0Var.setAlpha(0.0f);
        hx0Var.addOnLayoutChangeListener(new uw0(this, (byte) 0));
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User X1 = fg7.s1(this.I).X1(Long.valueOf(this.J));
            if (X1 != null) {
                str = pw2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = str;
            hdVar.U = ve6.M0(2131752890, null);
            alertDialog$Builder.j(ve6.M0(2131752889, null), new iw0(this));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            hdVar.show();
            ((TextView) hdVar.c(-1)).setTextColor(ctb.v0(ctb.q7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix0.w():void");
    }

    public final void x(e eVar, x4d x4dVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        fx0 fx0Var;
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
        this.x0 = x4dVar;
        int i = x4dVar.a;
        this.I = i;
        this.K = x4dVar.b;
        this.J = x4dVar.c;
        this.M = x4dVar.h;
        this.N = x4dVar.i;
        String str = x4dVar.e;
        this.O = str;
        if (x4dVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = fg7.s1(i).X1(Long.valueOf(this.J));
            charSequence = ogc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(20.0f));
            charSequence = zw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        fx0 fx0Var2 = this.Y;
        fx0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = fg7.s1(this.I).Y1(this.J);
        }
        ysb ysbVar = this.G;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232820).mutate();
            aub.x(fx0Var2.getTitleTextView(), this.N0, ctb.Fi, ysbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            fx0Var2.getTitleTextView().setDrawablePadding(gl.M(2.0f));
            fx0Var2.getTitleTextView().i(new kj5(this, (byte) 2));
        }
        jq0 jq0Var = this.o0;
        if (jq0Var != null) {
            if (z) {
                r = x4dVar.e;
            } else {
                r = ogc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            jq0Var.U = new spb(r, 13.0f, gl.o());
            if (!z6) {
                jq0Var.V = null;
                jq0Var.W = null;
            } else {
                jq0Var.V = jq0Var.getContext().getResources().getDrawable(2131232818).mutate();
                jq0Var.W = jq0Var.getContext().getResources().getDrawable(2131232819).mutate();
            }
        } else {
            b = 2;
        }
        r6 x = fx0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ov6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                r6Var = x;
                fx0Var = fx0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                x = r6Var;
                fx0Var2 = fx0Var;
            } else {
                r6Var = x;
                fx0Var = fx0Var2;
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
                fg7.s1(this.I).f3(X1, 0, true, new kw0(this, (byte) 1));
            }
            if (x4dVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(2131296494, 2131230874);
        } else {
            r6Var2 = r6Var;
        }
        iq0 iq0Var = new iq0(getContext());
        this.c0 = iq0Var;
        r7 d = r6Var2.d(0, iq0Var);
        this.b0 = d;
        d.setOnClickListener(new mw0(this, (byte) 1));
        fx0Var.setActionBarMenuOnItemClick(new sw0(this, (byte) 0));
        JSONObject u = u(ysbVar, false);
        ax0 ax0Var = this.E;
        ax0Var.setBotUser(X1);
        if (!z) {
            ax0Var.p(this.I, this.J);
            TLRPC.User user2 = x4dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                ov6.d0(this.I);
                if (!ov6.B0(ov6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = fg7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        vd4.H(this.I);
                        if (!vd4.L(user2.photo.photo_small, null, true, true).exists()) {
                            ov6.d0(this.I).n1(jq5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (x4dVar.q != null) {
            s();
            return;
        }
        int i3 = x4dVar.g;
        int i4 = nr7.z1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = fg7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = x4dVar.o;
                tL_messages_requestWebView.fullscreen = x4dVar.p;
                String str2 = x4dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    nca.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = fg7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = fg7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new ew0(this, (byte) 4));
                nr7.f(this.I).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((x4dVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((x4dVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = x4dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = x4dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(x4dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = x4dVar.f;
                }
                if (!TextUtils.isEmpty(x4dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = x4dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new ew0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = fg7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = x4dVar.o;
                tL_messages_requestWebView2.fullscreen = x4dVar.p;
                tL_messages_requestWebView2.url = x4dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new ew0(this, b));
                nr7.f(this.I).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = x4dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = x4dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar;
                    if (ov1Var.i() != null) {
                        n1 = fg7.n1(ov1Var.i());
                    } else {
                        n1 = fg7.l1(ov1Var.e);
                    }
                } else {
                    n1 = fg7.n1(x4dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = x4dVar.o;
                tL_messages_requestAppWebView.fullscreen = x4dVar.p;
                if (!TextUtils.isEmpty(x4dVar.l)) {
                    tL_messages_requestAppWebView.start_param = x4dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new ew0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = fg7.s1(this.I).o1(x4dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof ov1) {
                    ov1 ov1Var2 = (ov1) eVar;
                    if (ov1Var2.i() != null) {
                        j1 = fg7.n1(ov1Var2.i());
                    } else {
                        j1 = fg7.l1(ov1Var2.e);
                    }
                } else {
                    j1 = fg7.s1(this.I).j1(x4dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = x4dVar.o;
                tL_messages_requestMainWebView.fullscreen = x4dVar.p;
                if (!TextUtils.isEmpty(x4dVar.l)) {
                    tL_messages_requestMainWebView.start_param = x4dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new ew0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = x4dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new hc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    ax0Var.q(this.I, x4dVar.f, false);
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
        ctb.a(0.35f, -0.1f, i);
        final dw0 dw0Var = new dw0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = dw0Var.a;
        ysb ysbVar = this.G;
        dw0Var.c(sparseIntArray, i2, ysbVar);
        this.W = z;
        if (yn2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        dw0Var.c(dw0Var.b, i4, ysbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = yn2.f(floatValue, i3, i);
                    ix0 ix0Var = ix0.this;
                    ix0Var.S = f;
                    ix0Var.i();
                    hx0 hx0Var = ix0Var.f;
                    hx0Var.invalidate();
                    fx0 fx0Var = ix0Var.Y;
                    fx0Var.setBackgroundColor(ix0Var.S);
                    dw0 dw0Var2 = dw0Var;
                    dw0Var2.b(fx0Var, floatValue);
                    ix0Var.a = dw0Var2.a(ctb.zj);
                    hx0Var.invalidate();
                }
            });
            duration.addListener(new yw0(this, i3, i, dw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            hx0 hx0Var = this.f;
            hx0Var.invalidate();
            int i5 = this.S;
            fx0 fx0Var = this.Y;
            fx0Var.setBackgroundColor(i5);
            dw0Var.b(fx0Var, 1.0f);
            this.a = dw0Var.a(ctb.zj);
            hx0Var.invalidate();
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
