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
public final class fy0 extends Dialog implements zu7, mz0 {
    public static final HashSet b1 = new HashSet();
    public static final nua c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public ft0 D0;
    public final xx0 E;
    public boolean E0;
    public final dy0 F;
    public gz0 F0;
    public final iwb G;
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
    public uwb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public wz5 P0;
    public final Paint Q;
    public tq0 Q0;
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
    public final cy0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public zw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public t7 b0;
    public float c;
    public fr0 c0;
    public fya d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ey0 f;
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
    public final by0 n0;
    public final gr0 o0;
    public e41 p0;
    public sq0 q0;
    public int r;
    public final FrameLayout r0;
    public final hz0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final b78 u0;
    public final ex0 v0;
    public final dz0 w;
    public int w0;
    public final wx0 x;
    public n8d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        nua nuaVar = new nua(new zn0((byte) 8), new zn0((byte) 9));
        nuaVar.c = 100.0f;
        c1 = nuaVar;
        d1 = 0;
    }

    public fy0(Context context, iwb iwbVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        hz0 hz0Var;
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
        this.v0 = new ex0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = iwbVar;
        int x0 = nwb.x0(null, nwb.xj, false);
        this.b = x0;
        this.a = x0;
        wx0 wx0Var = new wx0((byte) 0, context, this);
        this.x = wx0Var;
        wx0Var.setAllowFullSizeSwipe(true);
        wx0Var.setShouldWaitWebViewScroll(true);
        int i = nwb.d6;
        xx0 xx0Var = new xx0(this, context, iwbVar, nwb.w0(i, iwbVar), (byte) 0);
        this.E = xx0Var;
        xx0Var.setOnVerifiedAge(this.M0);
        xx0Var.setDelegate(new ay0(this, context, iwbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = nwb.w0(i, iwbVar);
        int w0 = nwb.w0(nwb.a7, iwbVar);
        this.T = w0;
        bm.r3(this, w0, false, null);
        ey0 ey0Var = new ey0(this, context);
        this.f = ey0Var;
        ey0Var.setDelegate(new gx0(this, (byte) 0));
        FrameLayout.LayoutParams e = k1f.e(-1, -1, 49);
        this.y = e;
        ey0Var.addView(wx0Var, e);
        by0 by0Var = new by0(this, getContext(), iwbVar);
        this.n0 = by0Var;
        by0Var.setOnButtonClickListener(new hx0(this, (byte) 0));
        by0Var.setOnResizeListener(new ex0(this, (byte) 3));
        ey0Var.addView(by0Var, k1f.e(-1, -2, 81));
        gr0 gr0Var = new gr0(getContext());
        this.o0 = gr0Var;
        gr0Var.setAlpha(0.0f);
        gr0Var.setVisibility(8);
        if (!xi7.s1(this.I).n4.Q1.f && bna.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = wx0Var.getRenderNode();
        } else {
            obj = null;
        }
        gr0Var.setParentRenderNode(obj);
        ey0Var.addView(gr0Var, k1f.e(-1, -1, 119));
        gr0Var.setOnCloseClickListener(new ex0(this, (byte) 4));
        gr0Var.setOnCollapseClickListener(new ex0(this, (byte) 5));
        gr0Var.setOnMenuClickListener(new ex0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = k1f.e(-1, 200, 55);
        this.s0 = e2;
        ey0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231243).mutate();
        ?? aVar = new a(context, iwbVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231275);
        F();
        aVar.setActionBarMenuOnItemClick(new px0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = k1f.e(-1, -2, 49);
        this.Z = e3;
        ey0Var.addView((View) aVar, e3);
        ?? u32Var = new u32(context, iwbVar);
        this.F = u32Var;
        ey0Var.addView((View) u32Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        xx0Var.setWebViewProgressListener(new dx(this, (byte) 1));
        wx0Var.addView(xx0Var, k1f.c(-1.0f, -1));
        wx0Var.setScrollListener(new ex0(this, (byte) 7));
        wx0Var.setScrollEndListener(new ex0(this, (byte) 8));
        wx0Var.setDelegate(new fx0(this));
        wx0Var.setIsKeyboardVisible(new fx0(this));
        b78 b78Var = new b78(context);
        this.u0 = b78Var;
        ey0Var.addView(b78Var, k1f.c(-1.0f, -1));
        setContentView(ey0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            hz0Var = launchActivity.O();
        } else {
            hz0Var = null;
        }
        this.s = hz0Var;
        if (hz0Var != null) {
            ct0 ct0Var = new ct0(ey0Var, (byte) 6);
            ex0 ex0Var = new ex0(this, (byte) 2);
            hz0Var.J.add(ct0Var);
            hz0Var.K.add(ex0Var);
            this.w = new dz0(hz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(i).b.bots;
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
        String a0 = kh6.a0(null, null, 2131752976, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = kh6.M0(2131752975, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(a0);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ag(i, j, tL_attachMenuBot, runnable));
        js8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public static JSONObject u(iwb iwbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = nwb.v(-16777216, nwb.w0(nwb.h5, iwbVar));
            hlc hlcVar = new hlc() {
                @Override
                public final Object a(Object obj) {
                    int v2 = nwb.v(v, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(v2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", hlcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.d6, iwbVar))));
            int i = nwb.a7;
            jSONObject.put("secondary_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(i, iwbVar))));
            jSONObject.put("text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.G6, iwbVar))));
            jSONObject.put("hint_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.H6, iwbVar))));
            jSONObject.put("link_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.J6, iwbVar))));
            jSONObject.put("button_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.Di, iwbVar))));
            jSONObject.put("button_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.Hi, iwbVar))));
            jSONObject.put("header_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.s8, iwbVar))));
            jSONObject.put("accent_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.q6, iwbVar))));
            jSONObject.put("section_header_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.L6, iwbVar))));
            jSONObject.put("subtitle_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.z6, iwbVar))));
            jSONObject.put("destructive_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.p7, iwbVar))));
            jSONObject.put("section_separator_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.d7, iwbVar))));
            jSONObject.put("bottom_bar_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(i, iwbVar))));
            return jSONObject;
        } catch (Exception e) {
            mf4.g(e, true);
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
            duration.setInterpolator(t63.f);
            this.U0.addUpdateListener(new cx0(this, color, i, (byte) 0));
            this.U0.addListener(new co(this, i, (byte) 1));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        zw zwVar = this.Z0;
        if (zwVar != null) {
            if (bm.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            zwVar.b(z2, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            wx0 wx0Var = this.x;
            if (wx0Var != null) {
                wx0Var.setFullSize(p());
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
        if (z3 && !xi7.s1(this.I).n4.Q1.f && bna.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gr0 gr0Var = this.o0;
        if (gr0Var != null) {
            bz bzVar = gr0Var.b0;
            bm.r(bzVar);
            gr0Var.N = z;
            if (!z2) {
                gr0Var.O.f(z, true);
            }
            gr0Var.invalidate();
            if (z) {
                bm.g3(bzVar, 2500L);
            }
            gr0 gr0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            gr0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (bm.R1() && !bm.E && !bm.Q1()) {
                int i2 = bm.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -bm.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -bm.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + bm.m) - bm.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
            wx0 wx0Var = this.x;
            fya fyaVar = wx0Var.w;
            if (fyaVar != null) {
                fyaVar.d();
            }
            fya fyaVar2 = wx0Var.H;
            if (fyaVar2 != null) {
                fyaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            wx0 wx0Var2 = this.x;
            if (z) {
                wx0Var2.setTopActionBarOffsetY(-bm.M(24.0f));
            } else {
                wx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - bm.M(24.0f));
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
            this.x.setTranslationY(bm.U1(f4, f6, this.i0));
            this.x.setTranslationX(bm.U1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(bm.U1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new sx0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new tx0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(t63.h);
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
        cy0 cy0Var = this.Y;
        if (z) {
            i = 8;
        }
        cy0Var.setVisibility(i);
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
        by0 by0Var = this.n0;
        Paint paint = by0Var.a;
        by0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            by0Var.d.a(i, true);
            this.T = i;
            i();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new cx0(this, i2, i, (byte) 1));
            duration.addListener(new ux0(this, i2, i, (byte) 0));
            duration.start();
        }
        bm.r3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new dx0(this, (byte) 0));
        this.T0.setInterpolator(t63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = nwb.G6;
            iwb iwbVar = this.G;
            int w0 = nwb.w0(i, iwbVar);
            cy0 cy0Var = this.Y;
            cy0Var.setTitleColor(w0);
            cy0Var.L(nwb.w0(i, iwbVar), false);
            cy0Var.K(nwb.w0(nwb.u8, iwbVar), false);
            cy0Var.M(nwb.w0(nwb.G8, iwbVar), false);
            cy0Var.N(nwb.w0(nwb.E8, iwbVar), false, false);
            cy0Var.N(nwb.w0(nwb.F8, iwbVar), true, false);
            cy0Var.O(nwb.w0(nwb.I5, iwbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        e41 e41Var;
        boolean z;
        uq0 c = uq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        tq0 tq0Var = c.f;
        boolean z2 = true;
        if (tq0Var == null) {
            e41 e41Var2 = this.p0;
            if (e41Var2 != null) {
                e41Var2.b();
                this.p0 = null;
            }
        } else if ((tq0Var.c() && !tq0Var.l) || tq0Var.k) {
            if (this.Q0 != tq0Var && (e41Var = this.p0) != null) {
                e41Var.b();
                this.p0 = null;
            }
            e41 e41Var3 = this.p0;
            if (e41Var3 == null || !e41Var3.m) {
                this.Q0 = tq0Var;
                sq0 sq0Var = new sq0(getContext(), this.G);
                this.q0 = sq0Var;
                e41 f = e41.f(this.r0, sq0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(tq0Var)) {
                this.p0 = null;
            }
            tq0Var.k = false;
            tq0Var.l = true;
        } else {
            sq0 sq0Var2 = this.q0;
            if (sq0Var2 != null) {
                this.Q0 = tq0Var;
                if (sq0Var2.g(tq0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            tq0 tq0Var2 = (tq0) entry.getKey();
            c8Var.setText(tq0Var2.c);
            if (!tq0Var2.c()) {
                c8Var.setSubtext(bm.j0(tq0Var2.g, false, false));
            } else {
                Pair b = tq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false) + " / " + bm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (tq0Var2.c()) {
                c8Var.setRightIcon(2131232106);
                c8Var.b.setPadding(0, 0, bm.M(32.0f), 0);
            } else if (tq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new t(this, tq0Var2, (byte) 25));
        }
        fr0 fr0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((tq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (fr0Var.e != z) {
            fr0Var.e = z;
            fr0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((tq0) obj3).c()) {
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
        sq0 sq0Var = this.q0;
        if (sq0Var == null) {
            return;
        }
        if (this.f0) {
            sq0Var.setArrow(bm.X1(this.h0, bm.M(24.0f), bm.M(26.0f)));
        } else if (this.c > 0.5f) {
            sq0Var.setArrow(bm.M(24.0f));
        } else {
            sq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        gr0 gr0Var = this.o0;
        Rect rect = this.n;
        gr0Var.setInsets(rect);
        boolean z = this.f0;
        xx0 xx0Var = this.E;
        ey0 ey0Var = this.f;
        by0 by0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (by0Var != null && by0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (by0Var != null && by0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = bm.M(46.0f);
            xx0Var.N(rect2, false);
            xx0Var.M(M, false);
            ey0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            xx0Var.N(new Rect(0, 0, 0, 0), false);
            xx0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            hz0 hz0Var = this.s;
            if (hz0Var != null) {
                i = hz0Var.I;
            } else {
                i = 0;
            }
            ey0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = bm.M(24.0f);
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
        wx0 wx0Var = this.x;
        if (!z3) {
            wx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                wx0Var.setTopActionBarOffsetY(-bm.M(24.0f));
            } else {
                wx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + bm.m) - bm.M(24.0f));
            }
            wx0Var.setSwipeOffsetAnimationDisallowed(false);
            wx0Var.c();
            wx0Var.invalidate();
            wx0Var.requestLayout();
        }
        if (wx0Var != null) {
            wx0Var.setFullSize(p());
        }
        by0Var.requestLayout();
        ey0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        gr0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (bm.R1() || vo2.h(nwb.x0(null, nwb.d6, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        ey0 ey0Var = this.f;
        int systemUiVisibility = ey0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        ey0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        vw0 webView;
        xx0 xx0Var = this.E;
        if (xx0Var == null || (webView = xx0Var.getWebView()) == null) {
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
            ey0 ey0Var = this.f;
            if (z) {
                attributes.flags |= i;
                by0 by0Var = this.n0;
                if ((by0Var == null || by0Var.getTotalHeight() <= 0) && !ey0Var.U) {
                    ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final gz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        gz0 gz0Var = new gz0();
        gz0Var.q = this.S;
        gz0Var.p = this.w0;
        gz0Var.n = this.W;
        gz0Var.o = this.X;
        gz0Var.r = this.R.getColor();
        gz0Var.a = this.x0;
        boolean z4 = false;
        xx0 xx0Var = this.E;
        if (xx0Var != null && xx0Var.O) {
            z = true;
        } else {
            z = false;
        }
        gz0Var.t = z;
        gz0Var.D = nwb.I.o();
        vw0 vw0Var = null;
        if (xx0Var != null) {
            str = xx0Var.getUrlLoaded();
        } else {
            str = null;
        }
        gz0Var.x = str;
        if (xx0Var != null && xx0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        gz0Var.e = z2;
        if (xx0Var != null) {
            str2 = xx0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        gz0Var.f = str2;
        wx0 wx0Var = this.x;
        if ((wx0Var == null || wx0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        gz0Var.j = z3;
        gz0Var.z = this.f0;
        gz0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        gz0Var.B = booleanValue;
        if (wx0Var != null) {
            f = wx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        gz0Var.k = f;
        gz0Var.C = this.C0;
        gz0Var.u = this.y0;
        gz0Var.y = this.t0;
        gz0Var.v = this.d0;
        if (wx0Var == null || wx0Var.N) {
            z4 = true;
        }
        gz0Var.l = z4;
        gz0Var.w = this.n0.e;
        gz0Var.s = this.T;
        ft0 ft0Var = this.D0;
        if (ft0Var != null) {
            ft0Var.b();
        }
        gz0Var.K = this.D0;
        if (xx0Var != null) {
            vw0Var = xx0Var.getWebView();
        }
        if (vw0Var != null) {
            xx0Var.J();
            gz0Var.b = vw0Var;
            gz0Var.d = xx0Var.getBotProxy();
            gz0Var.g = vw0Var.getWidth();
            gz0Var.h = vw0Var.getHeight();
            vw0Var.onPause();
        }
        boolean z5 = this.X0;
        gz0Var.G = z5;
        if (z5) {
            gz0Var.H = this.Y0;
        }
        gz0Var.L = this.E0;
        this.F0 = gz0Var;
        return gz0Var;
    }

    @Override
    public final nz0 mo22d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == dv7.s4) {
            this.f.invalidate();
            this.E.n.b(nwb.w0(nwb.d6, this.G), 153);
            F();
            J();
        } else if (i == dv7.N3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return vo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = nwb.I.o();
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
        ey0 ey0Var = this.f;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            zw zwVar = new zw(getContext());
            this.Z0 = zwVar;
            this.x.addView(zwVar, k1f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new jx0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            bm.W3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(bz0 bz0Var) {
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
        bm.r(this.v0);
        dv7.f(this.I).n(this, dv7.B1);
        dv7.f(this.I).n(this, dv7.N3);
        dv7.e().n(this, dv7.s4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            fya fyaVar = this.d;
            if (fyaVar != null) {
                fyaVar.m.i = 0.0d;
                fyaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            by0 by0Var = this.n0;
            if (by0Var != null) {
                by0Var.animate().translationY(by0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(t63.h).start();
            }
            this.E.f();
            wx0 wx0Var = this.x;
            int height = wx0Var.getHeight();
            if (by0Var != null) {
                i = by0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = bm.M(200.0f);
            } else {
                i2 = 0;
            }
            wx0Var.e(J + i2, true, new ex0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        if (ownerActivity == null) {
            return bm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        n8d n8dVar = this.x0;
        if (n8dVar != null && n8dVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            fya fyaVar = new fya(this, c1);
            gya gyaVar = new gya();
            gyaVar.b(1200.0f);
            gyaVar.a(1.0f);
            fyaVar.m = gyaVar;
            this.d = fyaVar;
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
        by0 by0Var;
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
            vg.c(attributes, 1);
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ey0 ey0Var = this.f;
        ey0Var.setFitsSystemWindows(true);
        ey0Var.setSystemUiVisibility(1792);
        ey0Var.setOnApplyWindowInsetsListener(new mx0(this, (byte) 0));
        if (this.f0 && ((by0Var = this.n0) == null || by0Var.getTotalHeight() <= 0)) {
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() | 2);
        } else {
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (vo2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            bm.l3(this, z);
        }
        dv7.e().b(this, dv7.s4);
        dv7.f(this.I).b(this, dv7.N3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        fya fyaVar = this.d;
        if (fyaVar != null) {
            fyaVar.d();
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
        pbd pbdVar = sbd.h(view, windowInsets).a;
        yv5 f = pbdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        yv5 f2 = pbdVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = bm.X(getContext());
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
            Typeface typeface = bm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = pbdVar.f(8).d;
        if (i4 > rect.bottom && i4 > bm.M(20.0f)) {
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
            mf4.g(e, true);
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
                dy6 d0 = dy6.d0(this.I);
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
                    Collections.sort(d0.m1, new we6((byte) 6));
                    if (d0.m1.size() > 20) {
                        bh4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new vw6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(dv7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            bm.g3(this.v0, max);
            wx0 wx0Var = this.x;
            if (wx0Var != null) {
                wx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        E(true);
        ey0 ey0Var = this.f;
        ey0Var.setAlpha(0.0f);
        ey0Var.addOnLayoutChangeListener(new rx0(this, (byte) 0));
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
            bm.g2(n());
        } else {
            bm.N3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User X1 = xi7.s1(this.I).X1(Long.valueOf(this.J));
            if (X1 != null) {
                str = sx2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = kh6.M0(2131752891, null);
            alertDialog$Builder.j(kh6.M0(2131752890, null), new fx0(this));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            deVar.show();
            ((TextView) deVar.d(-1)).setTextColor(nwb.w0(nwb.q7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy0.w():void");
    }

    public final void x(e eVar, n8d n8dVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        cy0 cy0Var;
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
        this.x0 = n8dVar;
        int i = n8dVar.a;
        this.I = i;
        this.K = n8dVar.b;
        this.J = n8dVar.c;
        this.M = n8dVar.h;
        this.N = n8dVar.i;
        String str = n8dVar.e;
        this.O = str;
        if (n8dVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = xi7.s1(i).X1(Long.valueOf(this.J));
            charSequence = bkc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            charSequence = dy3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        cy0 cy0Var2 = this.Y;
        cy0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = xi7.s1(this.I).Y1(this.J);
        }
        iwb iwbVar = this.G;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232828).mutate();
            lxb.x(cy0Var2.getTitleTextView(), this.N0, nwb.Di, iwbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            cy0Var2.getTitleTextView().setDrawablePadding(bm.M(2.0f));
            cy0Var2.getTitleTextView().i(new xl5(this, (byte) 2));
        }
        gr0 gr0Var = this.o0;
        if (gr0Var != null) {
            if (z) {
                r = n8dVar.e;
            } else {
                r = bkc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            gr0Var.U = new dtb(r, 13.0f, bm.o());
            if (!z6) {
                gr0Var.V = null;
                gr0Var.W = null;
            } else {
                gr0Var.V = gr0Var.getContext().getResources().getDrawable(2131232826).mutate();
                gr0Var.W = gr0Var.getContext().getResources().getDrawable(2131232827).mutate();
            }
        } else {
            b = 2;
        }
        s6 x = cy0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = x;
                cy0Var = cy0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                x = s6Var;
                cy0Var2 = cy0Var;
            } else {
                s6Var = x;
                cy0Var = cy0Var2;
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
                xi7.s1(this.I).f3(X1, 0, true, new hx0(this, (byte) 1));
            }
            if (n8dVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230874);
        } else {
            s6Var2 = s6Var;
        }
        fr0 fr0Var = new fr0(getContext());
        this.c0 = fr0Var;
        t7 d = s6Var2.d(0, fr0Var);
        this.b0 = d;
        d.setOnClickListener(new jx0(this, (byte) 1));
        cy0Var.setActionBarMenuOnItemClick(new px0(this, (byte) 0));
        JSONObject u = u(iwbVar, false);
        xx0 xx0Var = this.E;
        xx0Var.setBotUser(X1);
        if (!z) {
            xx0Var.p(this.I, this.J);
            TLRPC.User user2 = n8dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                dy6.d0(this.I);
                if (!dy6.B0(dy6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = xi7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        hf4.H(this.I);
                        if (!hf4.L(user2.photo.photo_small, null, true, true).exists()) {
                            dy6.d0(this.I).n1(ws5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (n8dVar.q != null) {
            s();
            return;
        }
        int i3 = n8dVar.g;
        int i4 = dv7.B1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = xi7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = n8dVar.o;
                tL_messages_requestWebView.fullscreen = n8dVar.p;
                String str2 = n8dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    qfa.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = xi7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = xi7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new bx0(this, (byte) 4));
                dv7.f(this.I).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((n8dVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((n8dVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = n8dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = n8dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(n8dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = n8dVar.f;
                }
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = n8dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new bx0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = xi7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = n8dVar.o;
                tL_messages_requestWebView2.fullscreen = n8dVar.p;
                tL_messages_requestWebView2.url = n8dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new bx0(this, b));
                dv7.f(this.I).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = n8dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = n8dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof kw1) {
                    kw1 kw1Var = (kw1) eVar;
                    if (kw1Var.i() != null) {
                        n1 = xi7.n1(kw1Var.i());
                    } else {
                        n1 = xi7.l1(kw1Var.e);
                    }
                } else {
                    n1 = xi7.n1(n8dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = n8dVar.o;
                tL_messages_requestAppWebView.fullscreen = n8dVar.p;
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestAppWebView.start_param = n8dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new bx0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = xi7.s1(this.I).o1(n8dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof kw1) {
                    kw1 kw1Var2 = (kw1) eVar;
                    if (kw1Var2.i() != null) {
                        j1 = xi7.n1(kw1Var2.i());
                    } else {
                        j1 = xi7.l1(kw1Var2.e);
                    }
                } else {
                    j1 = xi7.s1(this.I).j1(n8dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = n8dVar.o;
                tL_messages_requestMainWebView.fullscreen = n8dVar.p;
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestMainWebView.start_param = n8dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new bx0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = n8dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new tc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    xx0Var.q(this.I, n8dVar.f, false);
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
        nwb.a(0.35f, -0.1f, i);
        final ax0 ax0Var = new ax0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = ax0Var.a;
        iwb iwbVar = this.G;
        ax0Var.c(sparseIntArray, i2, iwbVar);
        this.W = z;
        if (vo2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        ax0Var.c(ax0Var.b, i4, iwbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = vo2.f(floatValue, i3, i);
                    fy0 fy0Var = fy0.this;
                    fy0Var.S = f;
                    fy0Var.i();
                    ey0 ey0Var = fy0Var.f;
                    ey0Var.invalidate();
                    cy0 cy0Var = fy0Var.Y;
                    cy0Var.setBackgroundColor(fy0Var.S);
                    ax0 ax0Var2 = ax0Var;
                    ax0Var2.b(cy0Var, floatValue);
                    fy0Var.a = ax0Var2.a(nwb.xj);
                    ey0Var.invalidate();
                }
            });
            duration.addListener(new vx0(this, i3, i, ax0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            ey0 ey0Var = this.f;
            ey0Var.invalidate();
            int i5 = this.S;
            cy0 cy0Var = this.Y;
            cy0Var.setBackgroundColor(i5);
            ax0Var.b(cy0Var, 1.0f);
            this.a = ax0Var.a(nwb.xj);
            ey0Var.invalidate();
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
            bm.g2(n());
        } else {
            bm.N3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
