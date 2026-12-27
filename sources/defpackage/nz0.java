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
public final class nz0 extends Dialog implements a38, u01 {
    public static final HashSet e1 = new HashSet();
    public static final f5b f1;
    public static int g1;
    public o6f A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public ou0 G0;
    public final fz0 H;
    public boolean H0;
    public final lz0 I;
    public o01 I0;
    public final krd J;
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
    public vrd P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public y66 S0;
    public final Paint T;
    public fs0 T0;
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
    public final kz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public zx c1;
    public z8b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final mz0 f;
    public rs0 f0;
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
    public final jz0 q0;
    public int r;
    public final ss0 r0;
    public final p01 s;
    public q51 s0;
    public es0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final l01 w;
    public boolean w0;
    public final ez0 x;
    public final vf8 x0;
    public final FrameLayout.LayoutParams y;
    public final my0 y0;
    public int z0;

    static {
        f5b f5bVar = new f5b(new lo0((byte) 10), new lo0((byte) 11));
        f5bVar.c = 100.0f;
        f1 = f5bVar;
        g1 = 0;
    }

    public nz0(Context context, krd krdVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        p01 p01Var;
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
        this.y0 = new my0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = krdVar;
        int v0 = ord.v0(null, ord.rj, false);
        this.b = v0;
        this.a = v0;
        ez0 ez0Var = new ez0((byte) 0, context, this);
        this.x = ez0Var;
        ez0Var.setAllowFullSizeSwipe(true);
        ez0Var.setShouldWaitWebViewScroll(true);
        int i = ord.X5;
        fz0 fz0Var = new fz0(this, context, krdVar, ord.u0(i, krdVar), (byte) 0);
        this.H = fz0Var;
        fz0Var.setOnVerifiedAge(this.P0);
        fz0Var.setDelegate(new iz0(this, context, krdVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(an.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = ord.u0(i, krdVar);
        int u0 = ord.u0(ord.U6, krdVar);
        this.W = u0;
        an.t3(this, u0, false, null);
        mz0 mz0Var = new mz0(this, context);
        this.f = mz0Var;
        mz0Var.setDelegate(new oy0(this, (byte) 0));
        FrameLayout.LayoutParams e = tzg.e(-1, -1, 49);
        this.y = e;
        mz0Var.addView(ez0Var, e);
        jz0 jz0Var = new jz0(this, getContext(), krdVar);
        this.q0 = jz0Var;
        jz0Var.setOnButtonClickListener(new py0(this, (byte) 0));
        jz0Var.setOnResizeListener(new my0(this, (byte) 3));
        mz0Var.addView(jz0Var, tzg.e(-1, -2, 81));
        ss0 ss0Var = new ss0(getContext());
        this.r0 = ss0Var;
        ss0Var.setAlpha(0.0f);
        ss0Var.setVisibility(8);
        if (!kq7.w1(this.L).r4.W1.f && pxa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = ez0Var.getRenderNode();
        } else {
            obj = null;
        }
        ss0Var.setParentRenderNode(obj);
        mz0Var.addView(ss0Var, tzg.e(-1, -1, 119));
        ss0Var.setOnCloseClickListener(new my0(this, (byte) 4));
        ss0Var.setOnCollapseClickListener(new my0(this, (byte) 5));
        ss0Var.setOnMenuClickListener(new my0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = tzg.e(-1, 200, 55);
        this.v0 = e2;
        mz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, krdVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new xy0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = tzg.e(-1, -2, 49);
        this.c0 = e3;
        mz0Var.addView((View) aVar, e3);
        ?? h52Var = new h52(context, krdVar);
        this.I = h52Var;
        mz0Var.addView((View) h52Var, tzg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        fz0Var.setWebViewProgressListener(new ey(this, (byte) 1));
        ez0Var.addView(fz0Var, tzg.c(-1.0f, -1));
        ez0Var.setScrollListener(new my0(this, (byte) 7));
        ez0Var.setScrollEndListener(new my0(this, (byte) 8));
        ez0Var.setDelegate(new ny0(this));
        ez0Var.setIsKeyboardVisible(new ny0(this));
        vf8 vf8Var = new vf8(context);
        this.x0 = vf8Var;
        mz0Var.addView(vf8Var, tzg.c(-1.0f, -1));
        setContentView(mz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            p01Var = launchActivity.P();
        } else {
            p01Var = null;
        }
        this.s = p01Var;
        if (p01Var != null) {
            lu0 lu0Var = new lu0(mz0Var, (byte) 6);
            my0 my0Var = new my0(this, (byte) 2);
            p01Var.M.add(lu0Var);
            p01Var.N.add(my0Var);
            this.w = new l01(p01Var);
        }
    }

    public static void f(nz0 nz0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(i).b.bots;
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
        String a0 = qo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = qo6.M0(2131752944, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(a0);
        alertDialog$Builder.j(qo6.M0(2131747396, null), new ah(i, j, tL_attachMenuBot, runnable));
        g19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(krd krdVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = ord.s(-16777216, ord.u0(ord.b5, krdVar));
            rhe rheVar = new rhe() {
                @Override
                public final Object a(Object obj) {
                    int s2 = ord.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", rheVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", rheVar.a(Integer.valueOf(ord.u0(ord.X5, krdVar))));
            int i = ord.U6;
            jSONObject.put("secondary_bg_color", rheVar.a(Integer.valueOf(ord.u0(i, krdVar))));
            jSONObject.put("text_color", rheVar.a(Integer.valueOf(ord.u0(ord.A6, krdVar))));
            jSONObject.put("hint_color", rheVar.a(Integer.valueOf(ord.u0(ord.B6, krdVar))));
            jSONObject.put("link_color", rheVar.a(Integer.valueOf(ord.u0(ord.D6, krdVar))));
            jSONObject.put("button_color", rheVar.a(Integer.valueOf(ord.u0(ord.xi, krdVar))));
            jSONObject.put("button_text_color", rheVar.a(Integer.valueOf(ord.u0(ord.Bi, krdVar))));
            jSONObject.put("header_bg_color", rheVar.a(Integer.valueOf(ord.u0(ord.m8, krdVar))));
            jSONObject.put("accent_text_color", rheVar.a(Integer.valueOf(ord.u0(ord.k6, krdVar))));
            jSONObject.put("section_header_text_color", rheVar.a(Integer.valueOf(ord.u0(ord.F6, krdVar))));
            jSONObject.put("subtitle_text_color", rheVar.a(Integer.valueOf(ord.u0(ord.t6, krdVar))));
            jSONObject.put("destructive_text_color", rheVar.a(Integer.valueOf(ord.u0(ord.j7, krdVar))));
            jSONObject.put("section_separator_color", rheVar.a(Integer.valueOf(ord.u0(ord.X6, krdVar))));
            jSONObject.put("bottom_bar_bg_color", rheVar.a(Integer.valueOf(ord.u0(i, krdVar))));
            return jSONObject;
        } catch (Exception e) {
            mk4.g(e, true);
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
            duration.setInterpolator(d93.f);
            this.X0.addUpdateListener(new ky0(this, color, i, (byte) 0));
            this.X0.addListener(new dp(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        zx zxVar = this.c1;
        if (zxVar != null) {
            if (an.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            zxVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ez0 ez0Var = this.x;
            if (ez0Var != null) {
                ez0Var.setFullSize(p());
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
        if (z3 && !kq7.w1(this.L).r4.W1.f && pxa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ss0 ss0Var = this.r0;
        if (ss0Var != null) {
            f00 f00Var = ss0Var.e0;
            an.r(f00Var);
            ss0Var.Q = z;
            if (!z2) {
                ss0Var.R.g(z, true);
            }
            ss0Var.invalidate();
            if (z) {
                an.i3(f00Var, 2500L);
            }
            ss0 ss0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            ss0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (an.S1() && !an.E && !an.R1()) {
                int i2 = an.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -an.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -an.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + an.m) - an.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + an.m;
            ez0 ez0Var = this.x;
            z8b z8bVar = ez0Var.w;
            if (z8bVar != null) {
                z8bVar.d();
            }
            z8b z8bVar2 = ez0Var.K;
            if (z8bVar2 != null) {
                z8bVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            ez0 ez0Var2 = this.x;
            if (z) {
                ez0Var2.setTopActionBarOffsetY(-an.M(24.0f));
            } else {
                ez0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - an.M(24.0f));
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
            this.x.setTranslationY(an.V1(f4, f6, this.l0));
            this.x.setTranslationX(an.V1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(an.V1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new az0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new bz0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(d93.h);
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
        kz0 kz0Var = this.b0;
        if (z) {
            i = 8;
        }
        kz0Var.setVisibility(i);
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
        jz0 jz0Var = this.q0;
        Paint paint = jz0Var.a;
        jz0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            jz0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(d93.f);
            duration.addUpdateListener(new ky0(this, i2, i, (byte) 1));
            duration.addListener(new cz0(this, i2, i, (byte) 0));
            duration.start();
        }
        an.t3(this, this.W, false, null);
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
        this.W0.addUpdateListener(new ly0(this, (byte) 0));
        this.W0.setInterpolator(d93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = ord.A6;
            krd krdVar = this.J;
            int u0 = ord.u0(i, krdVar);
            kz0 kz0Var = this.b0;
            kz0Var.setTitleColor(u0);
            kz0Var.L(ord.u0(i, krdVar), false);
            kz0Var.K(ord.u0(ord.o8, krdVar), false);
            kz0Var.M(ord.u0(ord.A8, krdVar), false);
            kz0Var.N(ord.u0(ord.y8, krdVar), false, false);
            kz0Var.N(ord.u0(ord.z8, krdVar), true, false);
            kz0Var.O(ord.u0(ord.C5, krdVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        q51 q51Var;
        boolean z;
        gs0 c = gs0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        fs0 fs0Var = c.f;
        boolean z2 = true;
        if (fs0Var == null) {
            q51 q51Var2 = this.s0;
            if (q51Var2 != null) {
                q51Var2.b();
                this.s0 = null;
            }
        } else if ((fs0Var.c() && !fs0Var.l) || fs0Var.k) {
            if (this.T0 != fs0Var && (q51Var = this.s0) != null) {
                q51Var.b();
                this.s0 = null;
            }
            q51 q51Var3 = this.s0;
            if (q51Var3 == null || !q51Var3.m) {
                this.T0 = fs0Var;
                es0 es0Var = new es0(getContext(), this.J);
                this.t0 = es0Var;
                q51 f = q51.f(this.u0, es0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(fs0Var)) {
                this.s0 = null;
            }
            fs0Var.k = false;
            fs0Var.l = true;
        } else {
            es0 es0Var2 = this.t0;
            if (es0Var2 != null) {
                this.T0 = fs0Var;
                if (es0Var2.g(fs0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            fs0 fs0Var2 = (fs0) entry.getKey();
            c8Var.setText(fs0Var2.c);
            if (!fs0Var2.c()) {
                c8Var.setSubtext(an.j0(fs0Var2.g, false, false));
            } else {
                Pair b = fs0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(an.j0(((Long) obj).longValue(), false, false) + " / " + an.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(an.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (fs0Var2.c()) {
                c8Var.setRightIcon(2131232111);
                c8Var.b.setPadding(0, 0, an.M(32.0f), 0);
            } else if (fs0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, fs0Var2, (byte) 25));
        }
        rs0 rs0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((fs0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (rs0Var.e != z) {
            rs0Var.e = z;
            rs0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((fs0) obj3).c()) {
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
        es0 es0Var = this.t0;
        if (es0Var == null) {
            return;
        }
        if (this.i0) {
            es0Var.setArrow(an.Y1(this.k0, an.M(24.0f), an.M(26.0f)));
        } else if (this.c > 0.5f) {
            es0Var.setArrow(an.M(24.0f));
        } else {
            es0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ss0 ss0Var = this.r0;
        Rect rect = this.n;
        ss0Var.setInsets(rect);
        boolean z = this.i0;
        fz0 fz0Var = this.H;
        mz0 mz0Var = this.f;
        jz0 jz0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (jz0Var != null && jz0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (jz0Var != null && jz0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = an.M(46.0f);
            fz0Var.N(rect2, false);
            fz0Var.M(M, false);
            mz0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            fz0Var.N(new Rect(0, 0, 0, 0), false);
            fz0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            p01 p01Var = this.s;
            if (p01Var != null) {
                i = p01Var.L;
            } else {
                i = 0;
            }
            mz0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = an.M(24.0f);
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
        ez0 ez0Var = this.x;
        if (!z3) {
            ez0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ez0Var.setTopActionBarOffsetY(-an.M(24.0f));
            } else {
                ez0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + an.m) - an.M(24.0f));
            }
            ez0Var.setSwipeOffsetAnimationDisallowed(false);
            ez0Var.c();
            ez0Var.invalidate();
            ez0Var.requestLayout();
        }
        if (ez0Var != null) {
            ez0Var.setFullSize(p());
        }
        jz0Var.requestLayout();
        mz0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        ss0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (an.S1() || gr2.h(ord.v0(null, ord.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        mz0 mz0Var = this.f;
        int systemUiVisibility = mz0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        mz0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        cy0 webView;
        fz0 fz0Var = this.H;
        if (fz0Var == null || (webView = fz0Var.getWebView()) == null) {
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
            mz0 mz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                jz0 jz0Var = this.q0;
                if ((jz0Var == null || jz0Var.getTotalHeight() <= 0) && !mz0Var.b0) {
                    mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final o01 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        o01 o01Var = new o01();
        o01Var.q = this.V;
        o01Var.p = this.z0;
        o01Var.n = this.Z;
        o01Var.o = this.a0;
        o01Var.r = this.U.getColor();
        o01Var.a = this.A0;
        boolean z4 = false;
        fz0 fz0Var = this.H;
        if (fz0Var != null && fz0Var.R) {
            z = true;
        } else {
            z = false;
        }
        o01Var.t = z;
        o01Var.D = ord.I.o();
        cy0 cy0Var = null;
        if (fz0Var != null) {
            str = fz0Var.getUrlLoaded();
        } else {
            str = null;
        }
        o01Var.x = str;
        if (fz0Var != null && fz0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o01Var.e = z2;
        if (fz0Var != null) {
            str2 = fz0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        o01Var.f = str2;
        ez0 ez0Var = this.x;
        if ((ez0Var == null || ez0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        o01Var.j = z3;
        o01Var.z = this.i0;
        o01Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        o01Var.B = booleanValue;
        if (ez0Var != null) {
            f = ez0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        o01Var.k = f;
        o01Var.C = this.F0;
        o01Var.u = this.B0;
        o01Var.y = this.w0;
        o01Var.v = this.g0;
        if (ez0Var == null || ez0Var.Q) {
            z4 = true;
        }
        o01Var.l = z4;
        o01Var.w = this.q0.e;
        o01Var.s = this.W;
        ou0 ou0Var = this.G0;
        if (ou0Var != null) {
            ou0Var.b();
        }
        o01Var.K = this.G0;
        if (fz0Var != null) {
            cy0Var = fz0Var.getWebView();
        }
        if (cy0Var != null) {
            fz0Var.J();
            o01Var.b = cy0Var;
            o01Var.d = fz0Var.getBotProxy();
            o01Var.g = cy0Var.getWidth();
            o01Var.h = cy0Var.getHeight();
            cy0Var.onPause();
        }
        boolean z5 = this.a1;
        o01Var.G = z5;
        if (z5) {
            o01Var.H = this.b1;
        }
        o01Var.L = this.H0;
        this.I0 = o01Var;
        return o01Var;
    }

    @Override
    public final v01 mo22d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == e38.w4) {
            this.f.invalidate();
            this.H.n.b(ord.u0(ord.X5, this.J), 153);
            F();
            J();
        } else if (i == e38.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return gr2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = ord.I.o();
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
        mz0 mz0Var = this.f;
        if (mz0Var != null) {
            mz0Var.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            zx zxVar = new zx(getContext());
            this.c1 = zxVar;
            this.x.addView(zxVar, tzg.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new ry0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            an.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(i01 i01Var) {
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
        an.r(this.y0);
        e38.f(this.L).n(this, e38.B1);
        e38.f(this.L).n(this, e38.Q3);
        e38.e().n(this, e38.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            z8b z8bVar = this.d;
            if (z8bVar != null) {
                z8bVar.m.i = 0.0d;
                z8bVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            jz0 jz0Var = this.q0;
            if (jz0Var != null) {
                jz0Var.animate().translationY(jz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(d93.h).start();
            }
            this.H.f();
            ez0 ez0Var = this.x;
            int height = ez0Var.getHeight();
            if (jz0Var != null) {
                i = jz0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = an.M(200.0f);
            } else {
                i2 = 0;
            }
            ez0Var.e(J + i2, true, new my0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        if (ownerActivity == null) {
            return an.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        o6f o6fVar = this.A0;
        if (o6fVar != null && o6fVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            z8b z8bVar = new z8b(this, f1);
            a9b a9bVar = new a9b();
            a9bVar.b(1200.0f);
            a9bVar.a(1.0f);
            z8bVar.m = a9bVar;
            this.d = z8bVar;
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
        jz0 jz0Var;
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
        mz0 mz0Var = this.f;
        mz0Var.setFitsSystemWindows(true);
        mz0Var.setSystemUiVisibility(1792);
        mz0Var.setOnApplyWindowInsetsListener(new uy0(this, (byte) 0));
        if (this.i0 && ((jz0Var = this.q0) == null || jz0Var.getTotalHeight() <= 0)) {
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() | 2);
        } else {
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (gr2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            an.n3(this, z);
        }
        e38.e().b(this, e38.w4);
        e38.f(this.L).b(this, e38.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        z8b z8bVar = this.d;
        if (z8bVar != null) {
            z8bVar.d();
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
        t9f t9fVar = w9f.h(view, windowInsets).a;
        t26 f = t9fVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        t26 f2 = t9fVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = an.X(getContext());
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
            Typeface typeface = an.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = t9fVar.f(8).d;
        if (i4 > rect.bottom && i4 > an.M(20.0f)) {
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
            mk4.g(e, true);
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
                q57 e0 = q57.e0(this.L);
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
                        t9c t9cVar = (t9c) e0.p1.get(i2);
                        if (t9cVar.peer.user_id == j) {
                            r5 = t9cVar;
                            break;
                        }
                        i2++;
                    }
                    if (r5 == 0) {
                        r5 = new TLObject();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        r5.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        e0.p1.add(r5);
                    }
                    r5.rating = Math.exp(i / e0.getMessagesController().X2) + r5.rating;
                    Collections.sort(e0.p1, new cm6((byte) 6));
                    if (e0.p1.size() > 20) {
                        kl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new e47(e0, j, 2, r5.rating));
                    e0.getNotificationCenter().k(e38.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            an.i3(this.y0, max);
            ez0 ez0Var = this.x;
            if (ez0Var != null) {
                ez0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!an.O1(getContext())) {
            return;
        }
        E(true);
        mz0 mz0Var = this.f;
        mz0Var.setAlpha(0.0f);
        mz0Var.addOnLayoutChangeListener(new zy0(this, (byte) 0));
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
            an.h2(n());
        } else {
            an.P3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            TLRPC.User b2 = kq7.w1(this.L).b2(Long.valueOf(this.M));
            if (b2 != null) {
                str = b03.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            df dfVar = alertDialog$Builder.a;
            dfVar.V = str;
            dfVar.X = qo6.M0(2131752860, null);
            alertDialog$Builder.j(qo6.M0(2131752859, null), new ny0(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.show();
            ((TextView) dfVar.d(-1)).setTextColor(ord.u0(ord.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.w():void");
    }

    public final void x(e eVar, o6f o6fVar) {
        boolean z;
        TLRPC.User b2;
        CharSequence charSequence;
        TLRPC.UserFull c2;
        TLRPC.User user;
        s6 s6Var;
        kz0 kz0Var;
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
        this.A0 = o6fVar;
        int i = o6fVar.a;
        this.L = i;
        this.N = o6fVar.b;
        this.M = o6fVar.c;
        this.P = o6fVar.h;
        this.Q = o6fVar.i;
        String str = o6fVar.e;
        this.R = str;
        if (o6fVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = kq7.w1(i).b2(Long.valueOf(this.M));
            charSequence = zfe.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(an.M(20.0f));
            charSequence = p24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        kz0 kz0Var2 = this.b0;
        kz0Var2.setTitle(charSequence);
        if (z) {
            c2 = null;
        } else {
            c2 = kq7.w1(this.L).c2(this.M);
        }
        krd krdVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (user = c2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            qsd.x(kz0Var2.getTitleTextView(), this.Q0, ord.xi, krdVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            kz0Var2.getTitleTextView().setDrawablePadding(an.M(2.0f));
            kz0Var2.getTitleTextView().i(new ms5(this, (byte) 2));
        }
        ss0 ss0Var = this.r0;
        if (ss0Var != null) {
            if (z) {
                r = o6fVar.e;
            } else {
                r = zfe.r(b2);
            }
            if (b2 != null && b2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            ss0Var.a0 = new eod(r, 13.0f, an.o());
            if (!z6) {
                ss0Var.b0 = null;
                ss0Var.c0 = null;
            } else {
                ss0Var.b0 = ss0Var.getContext().getResources().getDrawable(2131232831).mutate();
                ss0Var.c0 = ss0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        s6 y = kz0Var2.y();
        y.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = y;
                kz0Var = kz0Var2;
                if (tL_attachMenuBot.bot_id == this.M) {
                    break;
                }
                y = s6Var;
                kz0Var2 = kz0Var;
            } else {
                s6Var = y;
                kz0Var = kz0Var2;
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
                kq7.w1(this.L).k3(b2, 0, true, new py0(this, (byte) 1));
            }
            if (o6fVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230875);
        } else {
            s6Var2 = s6Var;
        }
        rs0 rs0Var = new rs0(getContext());
        this.f0 = rs0Var;
        t7 c = s6Var2.c(0, rs0Var);
        this.e0 = c;
        c.setOnClickListener(new ry0(this, (byte) 1));
        kz0Var.setActionBarMenuOnItemClick(new xy0(this, (byte) 0));
        JSONObject u = u(krdVar, false);
        fz0 fz0Var = this.H;
        fz0Var.setBotUser(b2);
        if (!z) {
            fz0Var.p(this.L, this.M);
            TLRPC.User user2 = o6fVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                q57.e0(this.L);
                if (!q57.C0(q57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = kq7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        hk4.I(this.L);
                        if (!hk4.M(user2.photo.photo_small, null, true, true).exists()) {
                            q57.e0(this.L).o1(oz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (o6fVar.q != null) {
            s();
            return;
        }
        int i3 = o6fVar.g;
        int i4 = e38.B1;
        switch (i3) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(this.L).n1(this.N);
                tLMethod.bot = kq7.w1(this.L).s1(this.M);
                tLMethod.platform = "android";
                tLMethod.compact = o6fVar.o;
                tLMethod.fullscreen = o6fVar.p;
                String str2 = o6fVar.f;
                if (str2 != null) {
                    tLMethod.url = str2;
                }
                if (this.P != 0) {
                    wpa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = kq7.w1(this.L).n1(this.Q);
                        tLMethod.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = kq7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod, new jy0(this, (byte) 4));
                e38.f(this.L).b(this, i4);
                return;
            case 1:
                ?? tLMethod2 = new TLMethod();
                if ((o6fVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.from_switch_webview = z2;
                tLMethod2.bot = kq7.w1(this.L).s1(this.M);
                tLMethod2.platform = "android";
                if ((o6fVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod2.from_side_menu = z3;
                tLMethod2.compact = o6fVar.o;
                tLMethod2.fullscreen = o6fVar.p;
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod2.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                if (!TextUtils.isEmpty(o6fVar.f)) {
                    tLMethod2.url = o6fVar.f;
                }
                if (!TextUtils.isEmpty(o6fVar.l)) {
                    tLMethod2.start_param = o6fVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod2, new jy0(this, (byte) 3));
                return;
            case 2:
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = kq7.w1(this.L).s1(this.M);
                tLMethod3.peer = kq7.w1(this.L).n1(this.M);
                tLMethod3.platform = "android";
                tLMethod3.compact = o6fVar.o;
                tLMethod3.fullscreen = o6fVar.p;
                tLMethod3.url = o6fVar.f;
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod3.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod3, new jy0(this, (byte) 2));
                e38.f(this.L).b(this, i4);
                return;
            case 3:
                ?? tLMethod4 = new TLMethod();
                ?? tLObject4 = new TLObject();
                TLRPC.BotApp botApp = o6fVar.j;
                tLObject4.id = botApp.id;
                tLObject4.access_hash = botApp.access_hash;
                tLMethod4.app = tLObject4;
                tLMethod4.write_allowed = o6fVar.k;
                tLMethod4.platform = "android";
                if (eVar instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar;
                    if (rx1Var.j() != null) {
                        r1 = kq7.r1(rx1Var.j());
                    } else {
                        r1 = kq7.p1(rx1Var.e);
                    }
                } else {
                    r1 = kq7.r1(o6fVar.m);
                }
                tLMethod4.peer = r1;
                tLMethod4.compact = o6fVar.o;
                tLMethod4.fullscreen = o6fVar.p;
                if (!TextUtils.isEmpty(o6fVar.l)) {
                    tLMethod4.start_param = o6fVar.l;
                }
                if (u != null) {
                    ?? tLObject5 = new TLObject();
                    tLMethod4.theme_params = tLObject5;
                    tLObject5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod4, new jy0(this, (byte) 5), 66);
                return;
            case 4:
                ?? tLMethod5 = new TLMethod();
                tLMethod5.bot = kq7.w1(this.L).s1(o6fVar.c);
                tLMethod5.platform = "android";
                if (eVar instanceof rx1) {
                    rx1 rx1Var2 = (rx1) eVar;
                    if (rx1Var2.j() != null) {
                        n1 = kq7.r1(rx1Var2.j());
                    } else {
                        n1 = kq7.p1(rx1Var2.e);
                    }
                } else {
                    n1 = kq7.w1(this.L).n1(o6fVar.b);
                }
                tLMethod5.peer = n1;
                tLMethod5.compact = o6fVar.o;
                tLMethod5.fullscreen = o6fVar.p;
                if (!TextUtils.isEmpty(o6fVar.l)) {
                    tLMethod5.start_param = o6fVar.l;
                }
                if (u != null) {
                    ?? tLObject6 = new TLObject();
                    tLMethod5.theme_params = tLObject6;
                    tLObject6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod5, new jy0(this, (byte) 0), 66);
                return;
            case 5:
                ?? tLMethod6 = new TLMethod();
                tLMethod6.platform = "android";
                tLMethod6.query_id = o6fVar.d;
                if (u != null) {
                    ?? tLObject7 = new TLObject();
                    tLMethod6.theme_params = tLObject7;
                    tLObject7.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod6, new oc((byte) 0), new d(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    fz0Var.q(this.L, o6fVar.f, false);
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
        ord.a(0.35f, -0.1f, i);
        final iy0 iy0Var = new iy0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = iy0Var.a;
        krd krdVar = this.J;
        iy0Var.c(sparseIntArray, i2, krdVar);
        this.Z = z;
        if (gr2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        iy0Var.c(iy0Var.b, i4, krdVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(d93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = gr2.f(floatValue, i3, i);
                    nz0 nz0Var = nz0.this;
                    nz0Var.V = f;
                    nz0Var.h();
                    mz0 mz0Var = nz0Var.f;
                    mz0Var.invalidate();
                    kz0 kz0Var = nz0Var.b0;
                    kz0Var.setBackgroundColor(nz0Var.V);
                    iy0 iy0Var2 = iy0Var;
                    iy0Var2.b(kz0Var, floatValue);
                    nz0Var.a = iy0Var2.a(ord.rj);
                    mz0Var.invalidate();
                }
            });
            duration.addListener(new dz0(this, i3, i, iy0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            mz0 mz0Var = this.f;
            mz0Var.invalidate();
            int i5 = this.V;
            kz0 kz0Var = this.b0;
            kz0Var.setBackgroundColor(i5);
            iy0Var.b(kz0Var, 1.0f);
            this.a = iy0Var.a(ord.rj);
            mz0Var.invalidate();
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
            an.h2(n());
        } else {
            an.P3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
