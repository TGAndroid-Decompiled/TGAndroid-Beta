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
public final class ay0 extends Dialog implements ut7, hz0 {
    public static final HashSet b1 = new HashSet();
    public static final qta c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public at0 D0;
    public final sx0 E;
    public boolean E0;
    public final yx0 F;
    public bz0 F0;
    public final nvb G;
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
    public zvb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public sy5 P0;
    public final Paint Q;
    public oq0 Q0;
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
    public final xx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public uw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public t7 b0;
    public float c;
    public ar0 c0;
    public jxa d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final zx0 f;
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
    public final wx0 n0;
    public final br0 o0;
    public z31 p0;
    public nq0 q0;
    public int r;
    public final FrameLayout r0;
    public final cz0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final v58 u0;
    public final zw0 v0;
    public final yy0 w;
    public int w0;
    public final rx0 x;
    public t7d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        qta qtaVar = new qta(new un0((byte) 8), new un0((byte) 9));
        qtaVar.c = 100.0f;
        c1 = qtaVar;
        d1 = 0;
    }

    public ay0(Context context, nvb nvbVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        cz0 cz0Var;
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
        this.v0 = new zw0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = nvbVar;
        int x0 = svb.x0(null, svb.xj, false);
        this.b = x0;
        this.a = x0;
        rx0 rx0Var = new rx0((byte) 0, context, this);
        this.x = rx0Var;
        rx0Var.setAllowFullSizeSwipe(true);
        rx0Var.setShouldWaitWebViewScroll(true);
        int i = svb.d6;
        sx0 sx0Var = new sx0(this, context, nvbVar, svb.w0(i, nvbVar), (byte) 0);
        this.E = sx0Var;
        sx0Var.setOnVerifiedAge(this.M0);
        sx0Var.setDelegate(new vx0(this, context, nvbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ul.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = svb.w0(i, nvbVar);
        int w0 = svb.w0(svb.a7, nvbVar);
        this.T = w0;
        ul.q3(this, w0, false, null);
        zx0 zx0Var = new zx0(this, context);
        this.f = zx0Var;
        zx0Var.setDelegate(new bx0(this, (byte) 0));
        FrameLayout.LayoutParams e = n0f.e(-1, -1, 49);
        this.y = e;
        zx0Var.addView(rx0Var, e);
        wx0 wx0Var = new wx0(this, getContext(), nvbVar);
        this.n0 = wx0Var;
        wx0Var.setOnButtonClickListener(new cx0(this, (byte) 0));
        wx0Var.setOnResizeListener(new zw0(this, (byte) 3));
        zx0Var.addView(wx0Var, n0f.e(-1, -2, 81));
        br0 br0Var = new br0(getContext());
        this.o0 = br0Var;
        br0Var.setAlpha(0.0f);
        br0Var.setVisibility(8);
        if (!qh7.s1(this.I).n4.Q1.f && fma.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = rx0Var.getRenderNode();
        } else {
            obj = null;
        }
        br0Var.setParentRenderNode(obj);
        zx0Var.addView(br0Var, n0f.e(-1, -1, 119));
        br0Var.setOnCloseClickListener(new zw0(this, (byte) 4));
        br0Var.setOnCollapseClickListener(new zw0(this, (byte) 5));
        br0Var.setOnMenuClickListener(new zw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = n0f.e(-1, 200, 55);
        this.s0 = e2;
        zx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231243).mutate();
        ?? aVar = new a(context, nvbVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231275);
        F();
        aVar.setActionBarMenuOnItemClick(new kx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = n0f.e(-1, -2, 49);
        this.Z = e3;
        zx0Var.addView((View) aVar, e3);
        ?? q32Var = new q32(context, nvbVar);
        this.F = q32Var;
        zx0Var.addView((View) q32Var, n0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        sx0Var.setWebViewProgressListener(new yw(this, (byte) 1));
        rx0Var.addView(sx0Var, n0f.c(-1.0f, -1));
        rx0Var.setScrollListener(new zw0(this, (byte) 7));
        rx0Var.setScrollEndListener(new zw0(this, (byte) 8));
        rx0Var.setDelegate(new ax0(this));
        rx0Var.setIsKeyboardVisible(new ax0(this));
        v58 v58Var = new v58(context);
        this.u0 = v58Var;
        zx0Var.addView(v58Var, n0f.c(-1.0f, -1));
        setContentView(zx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            cz0Var = launchActivity.O();
        } else {
            cz0Var = null;
        }
        this.s = cz0Var;
        if (cz0Var != null) {
            ys0 ys0Var = new ys0(zx0Var, (byte) 4);
            zw0 zw0Var = new zw0(this, (byte) 2);
            cz0Var.J.add(ys0Var);
            cz0Var.K.add(zw0Var);
            this.w = new yy0(cz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(i).b.bots;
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
        String a0 = fg6.a0(null, null, 2131752976, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = fg6.M0(2131752975, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(a0);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new uf(i, j, tL_attachMenuBot, runnable));
        er8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public static JSONObject u(nvb nvbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = svb.v(-16777216, svb.w0(svb.h5, nvbVar));
            nkc nkcVar = new nkc() {
                @Override
                public final Object a(Object obj) {
                    int v2 = svb.v(v, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(v2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", nkcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", nkcVar.a(Integer.valueOf(svb.w0(svb.d6, nvbVar))));
            int i = svb.a7;
            jSONObject.put("secondary_bg_color", nkcVar.a(Integer.valueOf(svb.w0(i, nvbVar))));
            jSONObject.put("text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.G6, nvbVar))));
            jSONObject.put("hint_color", nkcVar.a(Integer.valueOf(svb.w0(svb.H6, nvbVar))));
            jSONObject.put("link_color", nkcVar.a(Integer.valueOf(svb.w0(svb.J6, nvbVar))));
            jSONObject.put("button_color", nkcVar.a(Integer.valueOf(svb.w0(svb.Di, nvbVar))));
            jSONObject.put("button_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.Hi, nvbVar))));
            jSONObject.put("header_bg_color", nkcVar.a(Integer.valueOf(svb.w0(svb.s8, nvbVar))));
            jSONObject.put("accent_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.q6, nvbVar))));
            jSONObject.put("section_header_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.L6, nvbVar))));
            jSONObject.put("subtitle_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.z6, nvbVar))));
            jSONObject.put("destructive_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.p7, nvbVar))));
            jSONObject.put("section_separator_color", nkcVar.a(Integer.valueOf(svb.w0(svb.d7, nvbVar))));
            jSONObject.put("bottom_bar_bg_color", nkcVar.a(Integer.valueOf(svb.w0(i, nvbVar))));
            return jSONObject;
        } catch (Exception e) {
            if4.g(e, true);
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
            duration.setInterpolator(n63.f);
            this.U0.addUpdateListener(new xw0(this, color, i, (byte) 0));
            this.U0.addListener(new vn(this, i, (byte) 1));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        uw uwVar = this.Z0;
        if (uwVar != null) {
            if (ul.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            uwVar.b(z2, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            rx0 rx0Var = this.x;
            if (rx0Var != null) {
                rx0Var.setFullSize(p());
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
        if (z3 && !qh7.s1(this.I).n4.Q1.f && fma.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        br0 br0Var = this.o0;
        if (br0Var != null) {
            k00 k00Var = br0Var.b0;
            ul.r(k00Var);
            br0Var.N = z;
            if (!z2) {
                br0Var.O.f(z, true);
            }
            br0Var.invalidate();
            if (z) {
                ul.f3(k00Var, 2500L);
            }
            br0 br0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            br0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (ul.Q1() && !ul.E && !ul.P1()) {
                int i2 = ul.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -ul.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -ul.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + ul.m) - ul.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + ul.m;
            rx0 rx0Var = this.x;
            jxa jxaVar = rx0Var.w;
            if (jxaVar != null) {
                jxaVar.d();
            }
            jxa jxaVar2 = rx0Var.H;
            if (jxaVar2 != null) {
                jxaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            rx0 rx0Var2 = this.x;
            if (z) {
                rx0Var2.setTopActionBarOffsetY(-ul.M(24.0f));
            } else {
                rx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - ul.M(24.0f));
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
            this.x.setTranslationY(ul.T1(f4, f6, this.i0));
            this.x.setTranslationX(ul.T1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(ul.T1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new nx0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new ox0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(n63.h);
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
        xx0 xx0Var = this.Y;
        if (z) {
            i = 8;
        }
        xx0Var.setVisibility(i);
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
        wx0 wx0Var = this.n0;
        Paint paint = wx0Var.a;
        wx0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            wx0Var.d.a(i, true);
            this.T = i;
            i();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(n63.f);
            duration.addUpdateListener(new xw0(this, i2, i, (byte) 1));
            duration.addListener(new px0(this, i2, i, (byte) 0));
            duration.start();
        }
        ul.q3(this, this.T, false, null);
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
        ofFloat.addListener(new a8((byte) 8, this, z));
        this.T0.addUpdateListener(new yw0(this, (byte) 0));
        this.T0.setInterpolator(n63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = svb.G6;
            nvb nvbVar = this.G;
            int w0 = svb.w0(i, nvbVar);
            xx0 xx0Var = this.Y;
            xx0Var.setTitleColor(w0);
            xx0Var.L(svb.w0(i, nvbVar), false);
            xx0Var.K(svb.w0(svb.u8, nvbVar), false);
            xx0Var.M(svb.w0(svb.G8, nvbVar), false);
            xx0Var.N(svb.w0(svb.E8, nvbVar), false, false);
            xx0Var.N(svb.w0(svb.F8, nvbVar), true, false);
            xx0Var.O(svb.w0(svb.I5, nvbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        z31 z31Var;
        boolean z;
        pq0 c = pq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        oq0 oq0Var = c.f;
        boolean z2 = true;
        if (oq0Var == null) {
            z31 z31Var2 = this.p0;
            if (z31Var2 != null) {
                z31Var2.b();
                this.p0 = null;
            }
        } else if ((oq0Var.c() && !oq0Var.l) || oq0Var.k) {
            if (this.Q0 != oq0Var && (z31Var = this.p0) != null) {
                z31Var.b();
                this.p0 = null;
            }
            z31 z31Var3 = this.p0;
            if (z31Var3 == null || !z31Var3.m) {
                this.Q0 = oq0Var;
                nq0 nq0Var = new nq0(getContext(), this.G);
                this.q0 = nq0Var;
                z31 f = z31.f(this.r0, nq0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(oq0Var)) {
                this.p0 = null;
            }
            oq0Var.k = false;
            oq0Var.l = true;
        } else {
            nq0 nq0Var2 = this.q0;
            if (nq0Var2 != null) {
                this.Q0 = oq0Var;
                if (nq0Var2.g(oq0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            oq0 oq0Var2 = (oq0) entry.getKey();
            c8Var.setText(oq0Var2.c);
            if (!oq0Var2.c()) {
                c8Var.setSubtext(ul.j0(oq0Var2.g, false, false));
            } else {
                Pair b = oq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(ul.j0(((Long) obj).longValue(), false, false) + " / " + ul.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(ul.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (oq0Var2.c()) {
                c8Var.setRightIcon(2131232104);
                c8Var.b.setPadding(0, 0, ul.M(32.0f), 0);
            } else if (oq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new t(this, oq0Var2, (byte) 25));
        }
        ar0 ar0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((oq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (ar0Var.e != z) {
            ar0Var.e = z;
            ar0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((oq0) obj3).c()) {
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
        nq0 nq0Var = this.q0;
        if (nq0Var == null) {
            return;
        }
        if (this.f0) {
            nq0Var.setArrow(ul.W1(this.h0, ul.M(24.0f), ul.M(26.0f)));
        } else if (this.c > 0.5f) {
            nq0Var.setArrow(ul.M(24.0f));
        } else {
            nq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        br0 br0Var = this.o0;
        Rect rect = this.n;
        br0Var.setInsets(rect);
        boolean z = this.f0;
        sx0 sx0Var = this.E;
        zx0 zx0Var = this.f;
        wx0 wx0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (wx0Var != null && wx0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (wx0Var != null && wx0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = ul.M(46.0f);
            sx0Var.N(rect2, false);
            sx0Var.M(M, false);
            zx0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            sx0Var.N(new Rect(0, 0, 0, 0), false);
            sx0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            cz0 cz0Var = this.s;
            if (cz0Var != null) {
                i = cz0Var.I;
            } else {
                i = 0;
            }
            zx0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = ul.M(24.0f);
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
        rx0 rx0Var = this.x;
        if (!z3) {
            rx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                rx0Var.setTopActionBarOffsetY(-ul.M(24.0f));
            } else {
                rx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + ul.m) - ul.M(24.0f));
            }
            rx0Var.setSwipeOffsetAnimationDisallowed(false);
            rx0Var.c();
            rx0Var.invalidate();
            rx0Var.requestLayout();
        }
        if (rx0Var != null) {
            rx0Var.setFullSize(p());
        }
        wx0Var.requestLayout();
        zx0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        br0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (ul.Q1() || qo2.h(svb.x0(null, svb.d6, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        zx0 zx0Var = this.f;
        int systemUiVisibility = zx0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        zx0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        qw0 webView;
        sx0 sx0Var = this.E;
        if (sx0Var == null || (webView = sx0Var.getWebView()) == null) {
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
            zx0 zx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                wx0 wx0Var = this.n0;
                if ((wx0Var == null || wx0Var.getTotalHeight() <= 0) && !zx0Var.U) {
                    zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final bz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        bz0 bz0Var = new bz0();
        bz0Var.q = this.S;
        bz0Var.p = this.w0;
        bz0Var.n = this.W;
        bz0Var.o = this.X;
        bz0Var.r = this.R.getColor();
        bz0Var.a = this.x0;
        boolean z4 = false;
        sx0 sx0Var = this.E;
        if (sx0Var != null && sx0Var.O) {
            z = true;
        } else {
            z = false;
        }
        bz0Var.t = z;
        bz0Var.D = svb.I.o();
        qw0 qw0Var = null;
        if (sx0Var != null) {
            str = sx0Var.getUrlLoaded();
        } else {
            str = null;
        }
        bz0Var.x = str;
        if (sx0Var != null && sx0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bz0Var.e = z2;
        if (sx0Var != null) {
            str2 = sx0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        bz0Var.f = str2;
        rx0 rx0Var = this.x;
        if ((rx0Var == null || rx0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        bz0Var.j = z3;
        bz0Var.z = this.f0;
        bz0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        bz0Var.B = booleanValue;
        if (rx0Var != null) {
            f = rx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        bz0Var.k = f;
        bz0Var.C = this.C0;
        bz0Var.u = this.y0;
        bz0Var.y = this.t0;
        bz0Var.v = this.d0;
        if (rx0Var == null || rx0Var.N) {
            z4 = true;
        }
        bz0Var.l = z4;
        bz0Var.w = this.n0.e;
        bz0Var.s = this.T;
        at0 at0Var = this.D0;
        if (at0Var != null) {
            at0Var.b();
        }
        bz0Var.K = this.D0;
        if (sx0Var != null) {
            qw0Var = sx0Var.getWebView();
        }
        if (qw0Var != null) {
            sx0Var.J();
            bz0Var.b = qw0Var;
            bz0Var.d = sx0Var.getBotProxy();
            bz0Var.g = qw0Var.getWidth();
            bz0Var.h = qw0Var.getHeight();
            qw0Var.onPause();
        }
        boolean z5 = this.X0;
        bz0Var.G = z5;
        if (z5) {
            bz0Var.H = this.Y0;
        }
        bz0Var.L = this.E0;
        this.F0 = bz0Var;
        return bz0Var;
    }

    @Override
    public final iz0 mo18d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == yt7.s4) {
            this.f.invalidate();
            this.E.n.b(svb.w0(svb.d6, this.G), 153);
            F();
            J();
        } else if (i == yt7.N3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return qo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = svb.I.o();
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
        zx0 zx0Var = this.f;
        if (zx0Var != null) {
            zx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            uw uwVar = new uw(getContext());
            this.Z0 = uwVar;
            this.x.addView(uwVar, n0f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new ex0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            ul.V3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(wy0 wy0Var) {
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
        ul.r(this.v0);
        yt7.f(this.I).n(this, yt7.B1);
        yt7.f(this.I).n(this, yt7.N3);
        yt7.e().n(this, yt7.s4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            jxa jxaVar = this.d;
            if (jxaVar != null) {
                jxaVar.m.i = 0.0d;
                jxaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            wx0 wx0Var = this.n0;
            if (wx0Var != null) {
                wx0Var.animate().translationY(wx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(n63.h).start();
            }
            this.E.f();
            rx0 rx0Var = this.x;
            int height = rx0Var.getHeight();
            if (wx0Var != null) {
                i = wx0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = ul.M(200.0f);
            } else {
                i2 = 0;
            }
            rx0Var.e(J + i2, true, new zw0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        if (ownerActivity == null) {
            return ul.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        t7d t7dVar = this.x0;
        if (t7dVar != null && t7dVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            jxa jxaVar = new jxa(this, c1);
            kxa kxaVar = new kxa();
            kxaVar.b(1200.0f);
            kxaVar.a(1.0f);
            jxaVar.m = kxaVar;
            this.d = jxaVar;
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
        wx0 wx0Var;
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
            pg.c(attributes, 1);
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        zx0 zx0Var = this.f;
        zx0Var.setFitsSystemWindows(true);
        zx0Var.setSystemUiVisibility(1792);
        zx0Var.setOnApplyWindowInsetsListener(new hx0(this, (byte) 0));
        if (this.f0 && ((wx0Var = this.n0) == null || wx0Var.getTotalHeight() <= 0)) {
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() | 2);
        } else {
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (qo2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            ul.k3(this, z);
        }
        yt7.e().b(this, yt7.s4);
        yt7.f(this.I).b(this, yt7.N3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        jxa jxaVar = this.d;
        if (jxaVar != null) {
            jxaVar.d();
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
        int i;
        WindowInsets windowInsets2;
        wad wadVar = zad.h(view, windowInsets).a;
        uu5 f = wadVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        uu5 f2 = wadVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = ul.X(getContext());
            if (X != null && X.getWindow() != null) {
                windowInsets2 = X.getWindow().getDecorView().getRootWindowInsets();
            } else {
                windowInsets2 = null;
            }
            if (windowInsets2 != null) {
                rect.set(Math.max(rect.left, windowInsets2.getStableInsetLeft()), Math.max(rect.top, windowInsets2.getStableInsetTop()), Math.max(rect.right, windowInsets2.getStableInsetRight()), Math.max(rect.bottom, windowInsets2.getStableInsetBottom()));
            }
        }
        if (i2 <= 29) {
            int i3 = rect.top;
            Context context = getContext();
            Typeface typeface = ul.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = wadVar.f(8).d;
        if (i4 > rect.bottom && i4 > ul.M(20.0f)) {
            this.r = i4;
        } else {
            this.r = 0;
        }
        I();
        if (i2 >= 30) {
            return i8d.a();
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
            if4.g(e, true);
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
                yw6 d0 = yw6.d0(this.I);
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
                    tL_topPeer.rating = Math.exp(i / d0.getMessagesController().U2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new sd6((byte) 5));
                    if (d0.m1.size() > 20) {
                        xg4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new qv6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(yt7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            ul.f3(this.v0, max);
            rx0 rx0Var = this.x;
            if (rx0Var != null) {
                rx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        E(true);
        zx0 zx0Var = this.f;
        zx0Var.setAlpha(0.0f);
        zx0Var.addOnLayoutChangeListener(new mx0(this, (byte) 0));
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
            ul.f2(n());
        } else {
            ul.M3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User X1 = qh7.s1(this.I).X1(Long.valueOf(this.J));
            if (X1 != null) {
                str = nx2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = str;
            wdVar.U = fg6.M0(2131752891, null);
            alertDialog$Builder.j(fg6.M0(2131752890, null), new ax0(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.show();
            ((TextView) wdVar.f(-1)).setTextColor(svb.w0(svb.q7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay0.w():void");
    }

    public final void x(e eVar, t7d t7dVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        xx0 xx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.x0 = t7dVar;
        int i = t7dVar.a;
        this.I = i;
        this.K = t7dVar.b;
        this.J = t7dVar.c;
        this.M = t7dVar.h;
        this.N = t7dVar.i;
        String str = t7dVar.e;
        this.O = str;
        if (t7dVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = qh7.s1(i).X1(Long.valueOf(this.J));
            charSequence = ijc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ul.M(20.0f));
            charSequence = yx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        xx0 xx0Var2 = this.Y;
        xx0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = qh7.s1(this.I).Y1(this.J);
        }
        nvb nvbVar = this.G;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232825).mutate();
            qwb.x(xx0Var2.getTitleTextView(), this.N0, svb.Di, nvbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            xx0Var2.getTitleTextView().setDrawablePadding(ul.M(2.0f));
            xx0Var2.getTitleTextView().i(new tk5(this, (byte) 2));
        }
        br0 br0Var = this.o0;
        if (br0Var != null) {
            if (z) {
                r = t7dVar.e;
            } else {
                r = ijc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            br0Var.U = new hsb(r, 13.0f, ul.o());
            if (!z6) {
                br0Var.V = null;
                br0Var.W = null;
            } else {
                br0Var.V = br0Var.getContext().getResources().getDrawable(2131232823).mutate();
                br0Var.W = br0Var.getContext().getResources().getDrawable(2131232824).mutate();
            }
        } else {
            b = 2;
        }
        s6 x = xx0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = x;
                xx0Var = xx0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                x = s6Var;
                xx0Var2 = xx0Var;
            } else {
                s6Var = x;
                xx0Var = xx0Var2;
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
                qh7.s1(this.I).f3(X1, 0, true, new cx0(this, (byte) 1));
            }
            if (t7dVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230874);
        } else {
            s6Var2 = s6Var;
        }
        ar0 ar0Var = new ar0(getContext());
        this.c0 = ar0Var;
        t7 d = s6Var2.d(0, ar0Var);
        this.b0 = d;
        d.setOnClickListener(new ex0(this, (byte) 1));
        xx0Var.setActionBarMenuOnItemClick(new kx0(this, (byte) 0));
        JSONObject u = u(nvbVar, false);
        sx0 sx0Var = this.E;
        sx0Var.setBotUser(X1);
        if (!z) {
            sx0Var.p(this.I, this.J);
            TLRPC.User user2 = t7dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                yw6.d0(this.I);
                if (!yw6.B0(yw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = qh7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        df4.H(this.I);
                        if (!df4.L(user2.photo.photo_small, null, true, true).exists()) {
                            yw6.d0(this.I).n1(sr5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (t7dVar.q != null) {
            s();
            return;
        }
        int i3 = t7dVar.g;
        int i4 = yt7.B1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = qh7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = t7dVar.o;
                tL_messages_requestWebView.fullscreen = t7dVar.p;
                String str2 = t7dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    vea.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = qh7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = qh7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new ww0(this, (byte) 4));
                yt7.f(this.I).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((t7dVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((t7dVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = t7dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = t7dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(t7dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = t7dVar.f;
                }
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = t7dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new ww0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = qh7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = t7dVar.o;
                tL_messages_requestWebView2.fullscreen = t7dVar.p;
                tL_messages_requestWebView2.url = t7dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new ww0(this, b));
                yt7.f(this.I).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = t7dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = t7dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    if (gw1Var.i() != null) {
                        n1 = qh7.n1(gw1Var.i());
                    } else {
                        n1 = qh7.l1(gw1Var.e);
                    }
                } else {
                    n1 = qh7.n1(t7dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = t7dVar.o;
                tL_messages_requestAppWebView.fullscreen = t7dVar.p;
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestAppWebView.start_param = t7dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new ww0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = qh7.s1(this.I).o1(t7dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar;
                    if (gw1Var2.i() != null) {
                        j1 = qh7.n1(gw1Var2.i());
                    } else {
                        j1 = qh7.l1(gw1Var2.e);
                    }
                } else {
                    j1 = qh7.s1(this.I).j1(t7dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = t7dVar.o;
                tL_messages_requestMainWebView.fullscreen = t7dVar.p;
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestMainWebView.start_param = t7dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new ww0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = t7dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new sc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    sx0Var.q(this.I, t7dVar.f, false);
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
        svb.a(0.35f, -0.1f, i);
        final vw0 vw0Var = new vw0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = vw0Var.a;
        nvb nvbVar = this.G;
        vw0Var.c(sparseIntArray, i2, nvbVar);
        this.W = z;
        if (qo2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        vw0Var.c(vw0Var.b, i4, nvbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(n63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = qo2.f(floatValue, i3, i);
                    ay0 ay0Var = ay0.this;
                    ay0Var.S = f;
                    ay0Var.i();
                    zx0 zx0Var = ay0Var.f;
                    zx0Var.invalidate();
                    xx0 xx0Var = ay0Var.Y;
                    xx0Var.setBackgroundColor(ay0Var.S);
                    vw0 vw0Var2 = vw0Var;
                    vw0Var2.b(xx0Var, floatValue);
                    ay0Var.a = vw0Var2.a(svb.xj);
                    zx0Var.invalidate();
                }
            });
            duration.addListener(new qx0(this, i3, i, vw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            zx0 zx0Var = this.f;
            zx0Var.invalidate();
            int i5 = this.S;
            xx0 xx0Var = this.Y;
            xx0Var.setBackgroundColor(i5);
            vw0Var.b(xx0Var, 1.0f);
            this.a = vw0Var.a(svb.xj);
            zx0Var.invalidate();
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
            ul.f2(n());
        } else {
            ul.M3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
