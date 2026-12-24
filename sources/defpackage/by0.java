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
public final class by0 extends Dialog implements tw7, iz0 {
    public static final HashSet b1 = new HashSet();
    public static final uxa c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public bt0 D0;
    public final tx0 E;
    public boolean E0;
    public final zx0 F;
    public cz0 F0;
    public final k0c G;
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
    public w0c M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public g16 P0;
    public final Paint Q;
    public sq0 Q0;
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
    public final yx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public zw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public t7 b0;
    public float c;
    public er0 c0;
    public l1b d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ay0 f;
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
    public final xx0 n0;
    public final fr0 o0;
    public b41 p0;
    public rq0 q0;
    public int r;
    public final FrameLayout r0;
    public final dz0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final n98 u0;
    public final ax0 v0;
    public final zy0 w;
    public int w0;
    public final sx0 x;
    public sdd x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        uxa uxaVar = new uxa(new yn0((byte) 8), new yn0((byte) 9));
        uxaVar.c = 100.0f;
        c1 = uxaVar;
        d1 = 0;
    }

    public by0(Context context, k0c k0cVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        dz0 dz0Var;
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
        this.v0 = new ax0(this, (byte) 1);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = k0cVar;
        int v0 = p0c.v0(null, p0c.rj, false);
        this.b = v0;
        this.a = v0;
        sx0 sx0Var = new sx0((byte) 0, context, this);
        this.x = sx0Var;
        sx0Var.setAllowFullSizeSwipe(true);
        sx0Var.setShouldWaitWebViewScroll(true);
        int i = p0c.X5;
        tx0 tx0Var = new tx0(this, context, k0cVar, p0c.u0(i, k0cVar), (byte) 0);
        this.E = tx0Var;
        tx0Var.setOnVerifiedAge(this.M0);
        tx0Var.setDelegate(new wx0(this, context, k0cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.S = p0c.u0(i, k0cVar);
        int u0 = p0c.u0(p0c.U6, k0cVar);
        this.T = u0;
        bm.s3(this, u0, false, null);
        ay0 ay0Var = new ay0(this, context);
        this.f = ay0Var;
        ay0Var.setDelegate(new cx0(this, (byte) 0));
        FrameLayout.LayoutParams e = o6f.e(-1, -1, 49);
        this.y = e;
        ay0Var.addView(sx0Var, e);
        xx0 xx0Var = new xx0(this, getContext(), k0cVar);
        this.n0 = xx0Var;
        xx0Var.setOnButtonClickListener(new dx0(this, (byte) 0));
        xx0Var.setOnResizeListener(new ax0(this, (byte) 3));
        ay0Var.addView(xx0Var, o6f.e(-1, -2, 81));
        fr0 fr0Var = new fr0(getContext());
        this.o0 = fr0Var;
        fr0Var.setAlpha(0.0f);
        fr0Var.setVisibility(8);
        if (!pk7.u1(this.I).n4.U1.f && hqa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z) {
            obj = sx0Var.getRenderNode();
        } else {
            obj = null;
        }
        fr0Var.setParentRenderNode(obj);
        ay0Var.addView(fr0Var, o6f.e(-1, -1, 119));
        fr0Var.setOnCloseClickListener(new ax0(this, (byte) 4));
        fr0Var.setOnCollapseClickListener(new ax0(this, (byte) 5));
        fr0Var.setOnMenuClickListener(new ax0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = o6f.e(-1, 200, 55);
        this.s0 = e2;
        ay0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(2131231245).mutate();
        ?? aVar = new a(context, k0cVar);
        this.Y = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231277);
        F();
        aVar.setActionBarMenuOnItemClick(new lx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = o6f.e(-1, -2, 49);
        this.Z = e3;
        ay0Var.addView((View) aVar, e3);
        ?? j32Var = new j32(context, k0cVar);
        this.F = j32Var;
        ay0Var.addView((View) j32Var, o6f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        tx0Var.setWebViewProgressListener(new dx(this, (byte) 1));
        sx0Var.addView(tx0Var, o6f.c(-1.0f, -1));
        sx0Var.setScrollListener(new ax0(this, (byte) 7));
        sx0Var.setScrollEndListener(new ax0(this, (byte) 8));
        sx0Var.setDelegate(new bx0(this));
        sx0Var.setIsKeyboardVisible(new bx0(this));
        n98 n98Var = new n98(context);
        this.u0 = n98Var;
        ay0Var.addView(n98Var, o6f.c(-1.0f, -1));
        setContentView(ay0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            dz0Var = launchActivity.P();
        } else {
            dz0Var = null;
        }
        this.s = dz0Var;
        if (dz0Var != null) {
            ys0 ys0Var = new ys0(ay0Var, (byte) 5);
            ax0 ax0Var = new ax0(this, (byte) 2);
            dz0Var.J.add(ys0Var);
            dz0Var.K.add(ax0Var);
            this.w = new zy0(dz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(i).b.bots;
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
        String a0 = wi6.a0(null, null, 2131752977, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = wi6.M0(2131752976, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(a0);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new ag(i, j, tL_attachMenuBot, runnable));
        vu8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public static JSONObject u(k0c k0cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = p0c.s(-16777216, p0c.u0(p0c.b5, k0cVar));
            dqc dqcVar = new dqc() {
                @Override
                public final Object a(Object obj) {
                    int s2 = p0c.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", dqcVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.X5, k0cVar))));
            int i = p0c.U6;
            jSONObject.put("secondary_bg_color", dqcVar.a(Integer.valueOf(p0c.u0(i, k0cVar))));
            jSONObject.put("text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.A6, k0cVar))));
            jSONObject.put("hint_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.B6, k0cVar))));
            jSONObject.put("link_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.D6, k0cVar))));
            jSONObject.put("button_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.xi, k0cVar))));
            jSONObject.put("button_text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.Bi, k0cVar))));
            jSONObject.put("header_bg_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.m8, k0cVar))));
            jSONObject.put("accent_text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.k6, k0cVar))));
            jSONObject.put("section_header_text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.F6, k0cVar))));
            jSONObject.put("subtitle_text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.t6, k0cVar))));
            jSONObject.put("destructive_text_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.j7, k0cVar))));
            jSONObject.put("section_separator_color", dqcVar.a(Integer.valueOf(p0c.u0(p0c.X6, k0cVar))));
            jSONObject.put("bottom_bar_bg_color", dqcVar.a(Integer.valueOf(p0c.u0(i, k0cVar))));
            return jSONObject;
        } catch (Exception e) {
            zf4.g(e, true);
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
            duration.setInterpolator(a73.f);
            this.U0.addUpdateListener(new yw0(this, color, i, (byte) 0));
            this.U0.addListener(new eo(this, i, (byte) 1));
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
            sx0 sx0Var = this.x;
            if (sx0Var != null) {
                sx0Var.setFullSize(p());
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
        if (z3 && !pk7.u1(this.I).n4.U1.f && hqa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g0 = z4;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        fr0 fr0Var = this.o0;
        if (fr0Var != null) {
            vz vzVar = fr0Var.b0;
            bm.r(vzVar);
            fr0Var.N = z;
            if (!z2) {
                fr0Var.O.g(z, true);
            }
            fr0Var.invalidate();
            if (z) {
                bm.h3(vzVar, 2500L);
            }
            fr0 fr0Var2 = this.o0;
            if (this.g0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            fr0Var2.setParentRenderNode(obj);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (z2) {
            I();
            L();
            H();
            if (bm.S1() && !bm.E && !bm.R1()) {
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
            sx0 sx0Var = this.x;
            l1b l1bVar = sx0Var.w;
            if (l1bVar != null) {
                l1bVar.d();
            }
            l1b l1bVar2 = sx0Var.H;
            if (l1bVar2 != null) {
                l1bVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.Y.setVisibility(0);
            sx0 sx0Var2 = this.x;
            if (z) {
                sx0Var2.setTopActionBarOffsetY(-bm.M(24.0f));
            } else {
                sx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - bm.M(24.0f));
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
            this.x.setTranslationY(bm.V1(f4, f6, this.i0));
            this.x.setTranslationX(bm.V1(f3, 0.0f, this.i0));
            this.n0.setTranslationX(bm.V1(f2, 0.0f, this.i0));
            this.o0.setAlpha(this.h0);
            this.f.invalidate();
            this.E.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.E.l(false, false);
            this.j0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.W0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new ox0(this, z, f4, f6, f7, f2));
            this.W0.addListener(new px0(this, z, currentActionBarHeight2, f7));
            this.W0.setDuration(280L);
            this.W0.setInterpolator(a73.h);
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
        yx0 yx0Var = this.Y;
        if (z) {
            i = 8;
        }
        yx0Var.setVisibility(i);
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
        xx0 xx0Var = this.n0;
        Paint paint = xx0Var.a;
        xx0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            xx0Var.d.a(i, true);
            this.T = i;
            i();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(a73.f);
            duration.addUpdateListener(new yw0(this, i2, i, (byte) 1));
            duration.addListener(new qx0(this, i2, i, (byte) 0));
            duration.start();
        }
        bm.s3(this, this.T, false, null);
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
        ofFloat.addListener(new a8((byte) 7, this, z));
        this.T0.addUpdateListener(new zw0(this, (byte) 0));
        this.T0.setInterpolator(a73.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = p0c.A6;
            k0c k0cVar = this.G;
            int u0 = p0c.u0(i, k0cVar);
            yx0 yx0Var = this.Y;
            yx0Var.setTitleColor(u0);
            yx0Var.K(p0c.u0(i, k0cVar), false);
            yx0Var.J(p0c.u0(p0c.o8, k0cVar), false);
            yx0Var.L(p0c.u0(p0c.A8, k0cVar), false);
            yx0Var.M(p0c.u0(p0c.y8, k0cVar), false, false);
            yx0Var.M(p0c.u0(p0c.z8, k0cVar), true, false);
            yx0Var.N(p0c.u0(p0c.C5, k0cVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        b41 b41Var;
        boolean z;
        tq0 c = tq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        sq0 sq0Var = c.f;
        boolean z2 = true;
        if (sq0Var == null) {
            b41 b41Var2 = this.p0;
            if (b41Var2 != null) {
                b41Var2.b();
                this.p0 = null;
            }
        } else if ((sq0Var.c() && !sq0Var.l) || sq0Var.k) {
            if (this.Q0 != sq0Var && (b41Var = this.p0) != null) {
                b41Var.b();
                this.p0 = null;
            }
            b41 b41Var3 = this.p0;
            if (b41Var3 == null || !b41Var3.m) {
                this.Q0 = sq0Var;
                rq0 rq0Var = new rq0(getContext(), this.G);
                this.q0 = rq0Var;
                b41 f = b41.f(this.r0, rq0Var, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(sq0Var)) {
                this.p0 = null;
            }
            sq0Var.k = false;
            sq0Var.l = true;
        } else {
            rq0 rq0Var2 = this.q0;
            if (rq0Var2 != null) {
                this.Q0 = sq0Var;
                if (rq0Var2.g(sq0Var)) {
                    this.p0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            sq0 sq0Var2 = (sq0) entry.getKey();
            c8Var.setText(sq0Var2.c);
            if (!sq0Var2.c()) {
                c8Var.setSubtext(bm.j0(sq0Var2.g, false, false));
            } else {
                Pair b = sq0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false) + " / " + bm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (sq0Var2.c()) {
                c8Var.setRightIcon(2131232110);
                c8Var.b.setPadding(0, 0, bm.M(32.0f), 0);
            } else if (sq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new t(this, sq0Var2, (byte) 25));
        }
        er0 er0Var = this.c0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((sq0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (er0Var.e != z) {
            er0Var.e = z;
            er0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((sq0) obj3).c()) {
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
        rq0 rq0Var = this.q0;
        if (rq0Var == null) {
            return;
        }
        if (this.f0) {
            rq0Var.setArrow(bm.Y1(this.h0, bm.M(24.0f), bm.M(26.0f)));
        } else if (this.c > 0.5f) {
            rq0Var.setArrow(bm.M(24.0f));
        } else {
            rq0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        fr0 fr0Var = this.o0;
        Rect rect = this.n;
        fr0Var.setInsets(rect);
        boolean z = this.f0;
        tx0 tx0Var = this.E;
        ay0 ay0Var = this.f;
        xx0 xx0Var = this.n0;
        int i7 = 0;
        if (z) {
            if (xx0Var != null && xx0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (xx0Var != null && xx0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = bm.M(46.0f);
            tx0Var.N(rect2, false);
            tx0Var.M(M, false);
            ay0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            tx0Var.N(new Rect(0, 0, 0, 0), false);
            tx0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            dz0 dz0Var = this.s;
            if (dz0Var != null) {
                i = dz0Var.I;
            } else {
                i = 0;
            }
            ay0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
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
        sx0 sx0Var = this.x;
        if (!z3) {
            sx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                sx0Var.setTopActionBarOffsetY(-bm.M(24.0f));
            } else {
                sx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + bm.m) - bm.M(24.0f));
            }
            sx0Var.setSwipeOffsetAnimationDisallowed(false);
            sx0Var.c();
            sx0Var.invalidate();
            sx0Var.requestLayout();
        }
        if (sx0Var != null) {
            sx0Var.setFullSize(p());
        }
        xx0Var.requestLayout();
        ay0Var.requestLayout();
        if (!this.f0) {
            i7 = 8;
        }
        fr0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.W) {
            z = !this.U;
        } else {
            z = (bm.S1() || fp2.h(p0c.v0(null, p0c.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        ay0 ay0Var = this.f;
        int systemUiVisibility = ay0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        ay0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        qw0 webView;
        tx0 tx0Var = this.E;
        if (tx0Var == null || (webView = tx0Var.getWebView()) == null) {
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
            ay0 ay0Var = this.f;
            if (z) {
                attributes.flags |= i;
                xx0 xx0Var = this.n0;
                if ((xx0Var == null || xx0Var.getTotalHeight() <= 0) && !ay0Var.V) {
                    ay0Var.setSystemUiVisibility(ay0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ay0Var.setSystemUiVisibility(ay0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            zf4.g(e, true);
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
        cz0Var.q = this.S;
        cz0Var.p = this.w0;
        cz0Var.n = this.W;
        cz0Var.o = this.X;
        cz0Var.r = this.R.getColor();
        cz0Var.a = this.x0;
        boolean z4 = false;
        tx0 tx0Var = this.E;
        if (tx0Var != null && tx0Var.O) {
            z = true;
        } else {
            z = false;
        }
        cz0Var.t = z;
        cz0Var.D = p0c.I.o();
        qw0 qw0Var = null;
        if (tx0Var != null) {
            str = tx0Var.getUrlLoaded();
        } else {
            str = null;
        }
        cz0Var.x = str;
        if (tx0Var != null && tx0Var.u0) {
            z2 = true;
        } else {
            z2 = false;
        }
        cz0Var.e = z2;
        if (tx0Var != null) {
            str2 = tx0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        cz0Var.f = str2;
        sx0 sx0Var = this.x;
        if ((sx0Var == null || sx0Var.getSwipeOffsetY() >= 0.0f) && !this.z0 && !p() && !this.f0) {
            z3 = false;
        } else {
            z3 = true;
        }
        cz0Var.j = z3;
        cz0Var.z = this.f0;
        cz0Var.A = this.g0;
        Boolean bool = this.B0;
        if (bool == null) {
            booleanValue = this.A0;
        } else {
            booleanValue = bool.booleanValue();
        }
        cz0Var.B = booleanValue;
        if (sx0Var != null) {
            f = sx0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        cz0Var.k = f;
        cz0Var.C = this.C0;
        cz0Var.u = this.y0;
        cz0Var.y = this.t0;
        cz0Var.v = this.d0;
        if (sx0Var == null || sx0Var.N) {
            z4 = true;
        }
        cz0Var.l = z4;
        cz0Var.w = this.n0.e;
        cz0Var.s = this.T;
        bt0 bt0Var = this.D0;
        if (bt0Var != null) {
            bt0Var.b();
        }
        cz0Var.K = this.D0;
        if (tx0Var != null) {
            qw0Var = tx0Var.getWebView();
        }
        if (qw0Var != null) {
            tx0Var.J();
            cz0Var.b = qw0Var;
            cz0Var.d = tx0Var.getBotProxy();
            cz0Var.g = qw0Var.getWidth();
            cz0Var.h = qw0Var.getHeight();
            qw0Var.onPause();
        }
        boolean z5 = this.X0;
        cz0Var.G = z5;
        if (z5) {
            cz0Var.H = this.Y0;
        }
        cz0Var.L = this.E0;
        this.F0 = cz0Var;
        return cz0Var;
    }

    @Override
    public final jz0 mo21d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == xw7.v4) {
            this.f.invalidate();
            this.E.n.b(p0c.u0(p0c.X5, this.G), 153);
            F();
            J();
        } else if (i == xw7.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return fp2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = p0c.I.o();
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
        if (!this.R0 && (launchActivity = LaunchActivity.L1) != null) {
            launchActivity.I(true, true, true);
        }
        ay0 ay0Var = this.f;
        if (ay0Var != null) {
            ay0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            zw zwVar = new zw(getContext());
            this.Z0 = zwVar;
            this.x.addView(zwVar, o6f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new fx0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            bm.X3(this.Z0, this.X0, 1.0f, true, false);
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
        if (this.e0) {
            return;
        }
        if (this.M0 != null) {
            z = false;
        }
        this.e0 = true;
        E(false);
        bm.r(this.v0);
        xw7.f(this.I).n(this, xw7.B1);
        xw7.f(this.I).n(this, xw7.Q3);
        xw7.e().n(this, xw7.v4);
        if (z && ((launchActivity = LaunchActivity.L1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            l1b l1bVar = this.d;
            if (l1bVar != null) {
                l1bVar.m.i = 0.0d;
                l1bVar.h();
            }
            LaunchActivity.L1.x0.b(this);
        } else {
            xx0 xx0Var = this.n0;
            if (xx0Var != null) {
                xx0Var.animate().translationY(xx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(a73.h).start();
            }
            this.E.f();
            sx0 sx0Var = this.x;
            int height = sx0Var.getHeight();
            if (xx0Var != null) {
                i = xx0Var.getTotalHeight();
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
            sx0Var.e(J + i2, true, new ax0(this, (byte) 0));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.L1;
        }
        if (ownerActivity == null) {
            return bm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        sdd sddVar = this.x0;
        if (sddVar != null && sddVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            l1b l1bVar = new l1b(this, c1);
            m1b m1bVar = new m1b();
            m1bVar.b(1200.0f);
            m1bVar.a(1.0f);
            l1bVar.m = m1bVar;
            this.d = l1bVar;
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
        xx0 xx0Var;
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
            vg.d(attributes, 1);
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ay0 ay0Var = this.f;
        ay0Var.setFitsSystemWindows(true);
        ay0Var.setSystemUiVisibility(1792);
        ay0Var.setOnApplyWindowInsetsListener(new ix0(this, (byte) 0));
        if (this.f0 && ((xx0Var = this.n0) == null || xx0Var.getTotalHeight() <= 0)) {
            ay0Var.setSystemUiVisibility(ay0Var.getSystemUiVisibility() | 2);
        } else {
            ay0Var.setSystemUiVisibility(ay0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (fp2.h(this.T) < 0.7210000157356262d) {
                z = false;
            }
            bm.m3(this, z);
        }
        xw7.e().b(this, xw7.v4);
        xw7.f(this.I).b(this, xw7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        l1b l1bVar = this.d;
        if (l1bVar != null) {
            l1bVar.d();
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
        ygd ygdVar = bhd.h(view, windowInsets).a;
        hx5 f = ygdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        hx5 f2 = ygdVar.f(647);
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
        int i4 = ygdVar.f(8).d;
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
            zf4.g(e, true);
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
                uz6 e0 = uz6.e0(this.I);
                long j = this.x0.c;
                TLRPC.User Z1 = e0.getMessagesController().Z1(Long.valueOf(j));
                if (Z1 != null && Z1.bot) {
                    if (e0.getUserConfig().H != 0) {
                        i = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().H);
                    } else {
                        i = 60;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= e0.m1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) e0.m1.get(i2);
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
                        e0.m1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(i / e0.getMessagesController().U2) + tL_topPeer.rating;
                    Collections.sort(e0.m1, new ig6((byte) 6));
                    if (e0.m1.size() > 20) {
                        ho4.v(1, e0.m1);
                    }
                    e0.getMessagesStorage().a.b(new jy6(e0, j, 2, tL_topPeer.rating));
                    e0.getNotificationCenter().k(xw7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            bm.h3(this.v0, max);
            sx0 sx0Var = this.x;
            if (sx0Var != null) {
                sx0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        E(true);
        ay0 ay0Var = this.f;
        ay0Var.setAlpha(0.0f);
        ay0Var.addOnLayoutChangeListener(new nx0(this, (byte) 0));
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
            bm.h2(n());
        } else {
            bm.O3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.t0) {
            TLRPC.User Z1 = pk7.u1(this.I).Z1(Long.valueOf(this.J));
            if (Z1 != null) {
                str = yx2.m(0, Z1.first_name, Z1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = wi6.M0(2131752892, null);
            alertDialog$Builder.j(wi6.M0(2131752891, null), new bx0(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.show();
            ((TextView) deVar.d(-1)).setTextColor(p0c.u0(p0c.k7, this.G));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by0.w():void");
    }

    public final void x(e eVar, sdd sddVar) {
        boolean z;
        TLRPC.User Z1;
        CharSequence charSequence;
        TLRPC.UserFull a2;
        TLRPC.User user;
        s6 s6Var;
        yx0 yx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        boolean z2;
        boolean z3;
        TLRPC.InputPeer p1;
        TLRPC.InputPeer l1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.x0 = sddVar;
        int i = sddVar.a;
        this.I = i;
        this.K = sddVar.b;
        this.J = sddVar.c;
        this.M = sddVar.h;
        this.N = sddVar.i;
        String str = sddVar.e;
        this.O = str;
        if (sddVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Z1 = null;
            charSequence = str;
        } else {
            Z1 = pk7.u1(i).Z1(Long.valueOf(this.J));
            charSequence = moc.r(Z1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            charSequence = sy3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        yx0 yx0Var2 = this.Y;
        yx0Var2.setTitle(charSequence);
        if (z) {
            a2 = null;
        } else {
            a2 = pk7.u1(this.I).a2(this.J);
        }
        k0c k0cVar = this.G;
        if ((Z1 != null && Z1.verified) || (a2 != null && (user = a2.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(2131232832).mutate();
            r1c.x(yx0Var2.getTitleTextView(), this.N0, p0c.xi, k0cVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(255);
            yx0Var2.getTitleTextView().setDrawablePadding(bm.M(2.0f));
            yx0Var2.getTitleTextView().i(new hn5(this, (byte) 2));
        }
        fr0 fr0Var = this.o0;
        if (fr0Var != null) {
            if (z) {
                r = sddVar.e;
            } else {
                r = moc.r(Z1);
            }
            if (Z1 != null && Z1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            fr0Var.U = new dxb(r, 13.0f, bm.o());
            if (!z6) {
                fr0Var.V = null;
                fr0Var.W = null;
            } else {
                fr0Var.V = fr0Var.getContext().getResources().getDrawable(2131232830).mutate();
                fr0Var.W = fr0Var.getContext().getResources().getDrawable(2131232831).mutate();
            }
        }
        s6 w = yx0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = w;
                yx0Var = yx0Var2;
                if (tL_attachMenuBot.bot_id == this.J) {
                    break;
                }
                w = s6Var;
                yx0Var2 = yx0Var;
            } else {
                s6Var = w;
                yx0Var = yx0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.G0 && !z) {
            if (a2 != null) {
                TL_bots.BotInfo botInfo = a2.bot_info;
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
                pk7.u1(this.I).h3(Z1, 0, true, new dx0(this, (byte) 1));
            }
            if (sddVar.p) {
                C(z5, z4, this.g0);
            }
        }
        if (this.M0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230874);
        } else {
            s6Var2 = s6Var;
        }
        er0 er0Var = new er0(getContext());
        this.c0 = er0Var;
        t7 c = s6Var2.c(0, er0Var);
        this.b0 = c;
        c.setOnClickListener(new fx0(this, (byte) 1));
        yx0Var.setActionBarMenuOnItemClick(new lx0(this, (byte) 0));
        JSONObject u = u(k0cVar, false);
        tx0 tx0Var = this.E;
        tx0Var.setBotUser(Z1);
        if (!z) {
            tx0Var.p(this.I, this.J);
            TLRPC.User user2 = sddVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                uz6.e0(this.I);
                if (!uz6.C0(uz6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = pk7.u1(this.I).Z1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        uf4.I(this.I);
                        if (!uf4.M(user2.photo.photo_small, null, true, true).exists()) {
                            uz6.e0(this.I).o1(gu5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (sddVar.q != null) {
            s();
            return;
        }
        int i3 = sddVar.g;
        int i4 = xw7.B1;
        switch (i3) {
            case 0:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView.peer = pk7.u1(this.I).l1(this.K);
                tLMethod_messages_requestWebView.bot = pk7.u1(this.I).q1(this.J);
                tLMethod_messages_requestWebView.platform = "android";
                tLMethod_messages_requestWebView.compact = sddVar.o;
                tLMethod_messages_requestWebView.fullscreen = sddVar.p;
                String str2 = sddVar.f;
                if (str2 != null) {
                    tLMethod_messages_requestWebView.url = str2;
                }
                if (this.M != 0) {
                    pia.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = pk7.u1(this.I).l1(this.N);
                        tLMethod_messages_requestWebView.reply_to.flags |= 32;
                    }
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = pk7.u1(this.I).l1(this.N);
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tLMethod_messages_requestWebView, new xw0(this, (byte) 4));
                xw7.f(this.I).b(this, i4);
                return;
            case 1:
                TLMethod_messages_requestSimpleWebView tLMethod_messages_requestSimpleWebView = new TLMethod_messages_requestSimpleWebView();
                if ((sddVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_switch_webview = z2;
                tLMethod_messages_requestSimpleWebView.bot = pk7.u1(this.I).q1(this.J);
                tLMethod_messages_requestSimpleWebView.platform = "android";
                if ((sddVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod_messages_requestSimpleWebView.from_side_menu = z3;
                tLMethod_messages_requestSimpleWebView.compact = sddVar.o;
                tLMethod_messages_requestSimpleWebView.fullscreen = sddVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                }
                if (!TextUtils.isEmpty(sddVar.f)) {
                    tLMethod_messages_requestSimpleWebView.url = sddVar.f;
                }
                if (!TextUtils.isEmpty(sddVar.l)) {
                    tLMethod_messages_requestSimpleWebView.start_param = sddVar.l;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tLMethod_messages_requestSimpleWebView, new xw0(this, (byte) 3));
                return;
            case 2:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView2 = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView2.bot = pk7.u1(this.I).q1(this.J);
                tLMethod_messages_requestWebView2.peer = pk7.u1(this.I).l1(this.J);
                tLMethod_messages_requestWebView2.platform = "android";
                tLMethod_messages_requestWebView2.compact = sddVar.o;
                tLMethod_messages_requestWebView2.fullscreen = sddVar.p;
                tLMethod_messages_requestWebView2.url = sddVar.f;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tLMethod_messages_requestWebView2, new xw0(this, (byte) 2));
                xw7.f(this.I).b(this, i4);
                return;
            case 3:
                TLMethod_messages_requestAppWebView tLMethod_messages_requestAppWebView = new TLMethod_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = sddVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tLMethod_messages_requestAppWebView.app = tL_inputBotAppID;
                tLMethod_messages_requestAppWebView.write_allowed = sddVar.k;
                tLMethod_messages_requestAppWebView.platform = "android";
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    if (zv1Var.i() != null) {
                        p1 = pk7.p1(zv1Var.i());
                    } else {
                        p1 = pk7.n1(zv1Var.e);
                    }
                } else {
                    p1 = pk7.p1(sddVar.m);
                }
                tLMethod_messages_requestAppWebView.peer = p1;
                tLMethod_messages_requestAppWebView.compact = sddVar.o;
                tLMethod_messages_requestAppWebView.fullscreen = sddVar.p;
                if (!TextUtils.isEmpty(sddVar.l)) {
                    tLMethod_messages_requestAppWebView.start_param = sddVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tLMethod_messages_requestAppWebView, new xw0(this, (byte) 5), 66);
                return;
            case 4:
                TLMethod_messages_requestMainWebView tLMethod_messages_requestMainWebView = new TLMethod_messages_requestMainWebView();
                tLMethod_messages_requestMainWebView.bot = pk7.u1(this.I).q1(sddVar.c);
                tLMethod_messages_requestMainWebView.platform = "android";
                if (eVar instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar;
                    if (zv1Var2.i() != null) {
                        l1 = pk7.p1(zv1Var2.i());
                    } else {
                        l1 = pk7.n1(zv1Var2.e);
                    }
                } else {
                    l1 = pk7.u1(this.I).l1(sddVar.b);
                }
                tLMethod_messages_requestMainWebView.peer = l1;
                tLMethod_messages_requestMainWebView.compact = sddVar.o;
                tLMethod_messages_requestMainWebView.fullscreen = sddVar.p;
                if (!TextUtils.isEmpty(sddVar.l)) {
                    tLMethod_messages_requestMainWebView.start_param = sddVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tLMethod_messages_requestMainWebView, new xw0(this, (byte) 0), 66);
                return;
            case 5:
                TLMethod_messages_requestChatJoinWebView tLMethod_messages_requestChatJoinWebView = new TLMethod_messages_requestChatJoinWebView();
                tLMethod_messages_requestChatJoinWebView.platform = "android";
                tLMethod_messages_requestChatJoinWebView.query_id = sddVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tLMethod_messages_requestChatJoinWebView, new tc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.G0) {
                    tx0Var.q(this.I, sddVar.f, false);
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
        p0c.a(0.35f, -0.1f, i);
        final ww0 ww0Var = new ww0();
        int i4 = 0;
        if (this.W) {
            i2 = this.S;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = ww0Var.a;
        k0c k0cVar = this.G;
        ww0Var.c(sparseIntArray, i2, k0cVar);
        this.W = z;
        if (fp2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.U = z3;
        if (this.W) {
            i4 = i;
        }
        ww0Var.c(ww0Var.b, i4, k0cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(a73.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = fp2.f(floatValue, i3, i);
                    by0 by0Var = by0.this;
                    by0Var.S = f;
                    by0Var.i();
                    ay0 ay0Var = by0Var.f;
                    ay0Var.invalidate();
                    yx0 yx0Var = by0Var.Y;
                    yx0Var.setBackgroundColor(by0Var.S);
                    ww0 ww0Var2 = ww0Var;
                    ww0Var2.b(yx0Var, floatValue);
                    by0Var.a = ww0Var2.a(p0c.rj);
                    ay0Var.invalidate();
                }
            });
            duration.addListener(new rx0(this, i3, i, ww0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            ay0 ay0Var = this.f;
            ay0Var.invalidate();
            int i5 = this.S;
            yx0 yx0Var = this.Y;
            yx0Var.setBackgroundColor(i5);
            ww0Var.b(yx0Var, 1.0f);
            this.a = ww0Var.a(p0c.rj);
            ay0Var.invalidate();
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
            bm.h2(n());
        } else {
            bm.O3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
