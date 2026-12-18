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
public final class ty0 extends Dialog implements r18, a01 {
    public static final HashSet e1 = new HashSet();
    public static final q3b f1;
    public static int g1;
    public tkd A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public tt0 G0;
    public final ly0 H;
    public boolean H0;
    public final ry0 I;
    public uz0 I0;
    public final f6c J;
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
    public q6c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public y56 S0;
    public final Paint T;
    public kr0 T0;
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
    public final qy0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public bx c1;
    public j7b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final sy0 f;
    public wr0 f0;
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
    public final py0 q0;
    public int r;
    public final xr0 r0;
    public final vz0 s;
    public w41 s0;
    public jr0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final rz0 w;
    public boolean w0;
    public final ky0 x;
    public final me8 x0;
    public final FrameLayout.LayoutParams y;
    public final sx0 y0;
    public int z0;

    static {
        q3b q3bVar = new q3b(new pn0((byte) 10), new pn0((byte) 11));
        q3bVar.c = 100.0f;
        f1 = q3bVar;
        g1 = 0;
    }

    public ty0(Context context, f6c f6cVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        vz0 vz0Var;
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
        this.y0 = new sx0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = f6cVar;
        int v0 = j6c.v0(null, j6c.rj, false);
        this.b = v0;
        this.a = v0;
        ky0 ky0Var = new ky0((byte) 0, context, this);
        this.x = ky0Var;
        ky0Var.setAllowFullSizeSwipe(true);
        ky0Var.setShouldWaitWebViewScroll(true);
        int i = j6c.X5;
        ly0 ly0Var = new ly0(this, context, f6cVar, j6c.u0(i, f6cVar), (byte) 0);
        this.H = ly0Var;
        ly0Var.setOnVerifiedAge(this.P0);
        ly0Var.setDelegate(new oy0(this, context, f6cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = j6c.u0(i, f6cVar);
        int u0 = j6c.u0(j6c.U6, f6cVar);
        this.W = u0;
        cm.r3(this, u0, false, null);
        sy0 sy0Var = new sy0(this, context);
        this.f = sy0Var;
        sy0Var.setDelegate(new ux0(this, (byte) 0));
        FrameLayout.LayoutParams e = zdf.e(-1, -1, 49);
        this.y = e;
        sy0Var.addView(ky0Var, e);
        py0 py0Var = new py0(this, getContext(), f6cVar);
        this.q0 = py0Var;
        py0Var.setOnButtonClickListener(new vx0(this, (byte) 0));
        py0Var.setOnResizeListener(new sx0(this, (byte) 3));
        sy0Var.addView(py0Var, zdf.e(-1, -2, 81));
        xr0 xr0Var = new xr0(getContext());
        this.r0 = xr0Var;
        xr0Var.setAlpha(0.0f);
        xr0Var.setVisibility(8);
        if (!ep7.s1(this.L).q4.P1.f && hwa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = ky0Var.getRenderNode();
        } else {
            obj = null;
        }
        xr0Var.setParentRenderNode(obj);
        sy0Var.addView(xr0Var, zdf.e(-1, -1, 119));
        xr0Var.setOnCloseClickListener(new sx0(this, (byte) 4));
        xr0Var.setOnCollapseClickListener(new sx0(this, (byte) 5));
        xr0Var.setOnMenuClickListener(new sx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = zdf.e(-1, 200, 55);
        this.v0 = e2;
        sy0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231245).mutate();
        ?? aVar = new a(context, f6cVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231277);
        F();
        aVar.setActionBarMenuOnItemClick(new dy0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = zdf.e(-1, -2, 49);
        this.c0 = e3;
        sy0Var.addView((View) aVar, e3);
        ?? r42Var = new r42(context, f6cVar);
        this.I = r42Var;
        sy0Var.addView((View) r42Var, zdf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ly0Var.setWebViewProgressListener(new fx(this, (byte) 1));
        ky0Var.addView(ly0Var, zdf.c(-1.0f, -1));
        ky0Var.setScrollListener(new sx0(this, (byte) 7));
        ky0Var.setScrollEndListener(new sx0(this, (byte) 8));
        ky0Var.setDelegate(new tx0(this));
        ky0Var.setIsKeyboardVisible(new tx0(this));
        me8 me8Var = new me8(context);
        this.x0 = me8Var;
        sy0Var.addView(me8Var, zdf.c(-1.0f, -1));
        setContentView(sy0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            vz0Var = launchActivity.O();
        } else {
            vz0Var = null;
        }
        this.s = vz0Var;
        if (vz0Var != null) {
            rt0 rt0Var = new rt0(sy0Var, (byte) 4);
            sx0 sx0Var = new sx0(this, (byte) 2);
            vz0Var.M.add(rt0Var);
            vz0Var.N.add(sx0Var);
            this.w = new rz0(vz0Var);
        }
    }

    public static void f(ty0 ty0Var) {
        super.dismiss();
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(i).b.bots;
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
        String a0 = on6.a0(null, null, 2131752977, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = on6.M0(2131752976, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(a0);
        alertDialog$Builder.j(on6.M0(2131747437, null), new bg(i, j, tL_attachMenuBot, runnable));
        wz8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public static JSONObject u(f6c f6cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = j6c.s(-16777216, j6c.u0(j6c.b5, f6cVar));
            zvc zvcVar = new zvc() {
                @Override
                public final Object a(Object obj) {
                    int s2 = j6c.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", zvcVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.X5, f6cVar))));
            int i = j6c.U6;
            jSONObject.put("secondary_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(i, f6cVar))));
            jSONObject.put("text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.A6, f6cVar))));
            jSONObject.put("hint_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.B6, f6cVar))));
            jSONObject.put("link_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.D6, f6cVar))));
            jSONObject.put("button_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.xi, f6cVar))));
            jSONObject.put("button_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.Bi, f6cVar))));
            jSONObject.put("header_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.m8, f6cVar))));
            jSONObject.put("accent_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.k6, f6cVar))));
            jSONObject.put("section_header_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.F6, f6cVar))));
            jSONObject.put("subtitle_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.t6, f6cVar))));
            jSONObject.put("destructive_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.j7, f6cVar))));
            jSONObject.put("section_separator_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.X6, f6cVar))));
            jSONObject.put("bottom_bar_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(i, f6cVar))));
            return jSONObject;
        } catch (Exception e) {
            pj4.g(e, true);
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
            duration.setInterpolator(i83.f);
            this.X0.addUpdateListener(new qx0(this, color, i, (byte) 0));
            this.X0.addListener(new fo(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        bx bxVar = this.c1;
        if (bxVar != null) {
            if (cm.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            bxVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ky0 ky0Var = this.x;
            if (ky0Var != null) {
                ky0Var.setFullSize(p());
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
        if (z3 && !ep7.s1(this.L).q4.P1.f && hwa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        xr0 xr0Var = this.r0;
        if (xr0Var != null) {
            a00 a00Var = xr0Var.e0;
            cm.r(a00Var);
            xr0Var.Q = z;
            if (!z2) {
                xr0Var.R.f(z, true);
            }
            xr0Var.invalidate();
            if (z) {
                cm.g3(a00Var, 2500L);
            }
            xr0 xr0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            xr0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (cm.R1() && !cm.E && !cm.Q1()) {
                int i2 = cm.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -cm.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -cm.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + cm.m) - cm.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
            ky0 ky0Var = this.x;
            j7b j7bVar = ky0Var.w;
            if (j7bVar != null) {
                j7bVar.d();
            }
            j7b j7bVar2 = ky0Var.K;
            if (j7bVar2 != null) {
                j7bVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            ky0 ky0Var2 = this.x;
            if (z) {
                ky0Var2.setTopActionBarOffsetY(-cm.M(24.0f));
            } else {
                ky0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cm.M(24.0f));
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
            this.x.setTranslationY(cm.U1(f4, f6, this.l0));
            this.x.setTranslationX(cm.U1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(cm.U1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new gy0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new hy0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(i83.h);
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
        qy0 qy0Var = this.b0;
        if (z) {
            i = 8;
        }
        qy0Var.setVisibility(i);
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
        py0 py0Var = this.q0;
        Paint paint = py0Var.a;
        py0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            py0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new qx0(this, i2, i, (byte) 1));
            duration.addListener(new iy0(this, i2, i, (byte) 0));
            duration.start();
        }
        cm.r3(this, this.W, false, null);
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
        this.W0.addUpdateListener(new rx0(this, (byte) 0));
        this.W0.setInterpolator(i83.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = j6c.A6;
            f6c f6cVar = this.J;
            int u0 = j6c.u0(i, f6cVar);
            qy0 qy0Var = this.b0;
            qy0Var.setTitleColor(u0);
            qy0Var.J(j6c.u0(i, f6cVar), false);
            qy0Var.I(j6c.u0(j6c.o8, f6cVar), false);
            qy0Var.K(j6c.u0(j6c.A8, f6cVar), false);
            qy0Var.M(j6c.u0(j6c.y8, f6cVar), false, false);
            qy0Var.M(j6c.u0(j6c.z8, f6cVar), true, false);
            qy0Var.N(j6c.u0(j6c.C5, f6cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        w41 w41Var;
        boolean z;
        lr0 c = lr0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        kr0 kr0Var = c.f;
        boolean z2 = true;
        if (kr0Var == null) {
            w41 w41Var2 = this.s0;
            if (w41Var2 != null) {
                w41Var2.b();
                this.s0 = null;
            }
        } else if ((kr0Var.c() && !kr0Var.l) || kr0Var.k) {
            if (this.T0 != kr0Var && (w41Var = this.s0) != null) {
                w41Var.b();
                this.s0 = null;
            }
            w41 w41Var3 = this.s0;
            if (w41Var3 == null || !w41Var3.m) {
                this.T0 = kr0Var;
                jr0 jr0Var = new jr0(getContext(), this.J);
                this.t0 = jr0Var;
                w41 f = w41.f(this.u0, jr0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(kr0Var)) {
                this.s0 = null;
            }
            kr0Var.k = false;
            kr0Var.l = true;
        } else {
            jr0 jr0Var2 = this.t0;
            if (jr0Var2 != null) {
                this.T0 = kr0Var;
                if (jr0Var2.g(kr0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            kr0 kr0Var2 = (kr0) entry.getKey();
            c8Var.setText(kr0Var2.c);
            if (!kr0Var2.c()) {
                c8Var.setSubtext(cm.j0(kr0Var2.g, false, false));
            } else {
                Pair b = kr0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    c8Var.setSubtext(cm.j0(((Long) obj).longValue(), false, false) + " / " + cm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (kr0Var2.c()) {
                c8Var.setRightIcon(2131232110);
                c8Var.b.setPadding(0, 0, cm.M(32.0f), 0);
            } else if (kr0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, kr0Var2, (byte) 25));
        }
        wr0 wr0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((kr0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (wr0Var.e != z) {
            wr0Var.e = z;
            wr0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((kr0) obj3).c()) {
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
        jr0 jr0Var = this.t0;
        if (jr0Var == null) {
            return;
        }
        if (this.i0) {
            jr0Var.setArrow(cm.X1(this.k0, cm.M(24.0f), cm.M(26.0f)));
        } else if (this.c > 0.5f) {
            jr0Var.setArrow(cm.M(24.0f));
        } else {
            jr0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        xr0 xr0Var = this.r0;
        Rect rect = this.n;
        xr0Var.setInsets(rect);
        boolean z = this.i0;
        ly0 ly0Var = this.H;
        sy0 sy0Var = this.f;
        py0 py0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (py0Var != null && py0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (py0Var != null && py0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = cm.M(46.0f);
            ly0Var.N(rect2, false);
            ly0Var.M(M, false);
            sy0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            ly0Var.N(new Rect(0, 0, 0, 0), false);
            ly0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            vz0 vz0Var = this.s;
            if (vz0Var != null) {
                i = vz0Var.L;
            } else {
                i = 0;
            }
            sy0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = cm.M(24.0f);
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
        ky0 ky0Var = this.x;
        if (!z3) {
            ky0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ky0Var.setTopActionBarOffsetY(-cm.M(24.0f));
            } else {
                ky0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cm.m) - cm.M(24.0f));
            }
            ky0Var.setSwipeOffsetAnimationDisallowed(false);
            ky0Var.c();
            ky0Var.invalidate();
            ky0Var.requestLayout();
        }
        if (ky0Var != null) {
            ky0Var.setFullSize(p());
        }
        py0Var.requestLayout();
        sy0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        xr0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (cm.R1() || lq2.h(j6c.v0(null, j6c.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        sy0 sy0Var = this.f;
        int systemUiVisibility = sy0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        sy0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        ix0 webView;
        ly0 ly0Var = this.H;
        if (ly0Var == null || (webView = ly0Var.getWebView()) == null) {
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
            sy0 sy0Var = this.f;
            if (z) {
                attributes.flags |= i;
                py0 py0Var = this.q0;
                if ((py0Var == null || py0Var.getTotalHeight() <= 0) && !sy0Var.b0) {
                    sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final uz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        uz0 uz0Var = new uz0();
        uz0Var.q = this.V;
        uz0Var.p = this.z0;
        uz0Var.n = this.Z;
        uz0Var.o = this.a0;
        uz0Var.r = this.U.getColor();
        uz0Var.a = this.A0;
        boolean z4 = false;
        ly0 ly0Var = this.H;
        if (ly0Var != null && ly0Var.R) {
            z = true;
        } else {
            z = false;
        }
        uz0Var.t = z;
        uz0Var.D = j6c.I.o();
        ix0 ix0Var = null;
        if (ly0Var != null) {
            str = ly0Var.getUrlLoaded();
        } else {
            str = null;
        }
        uz0Var.x = str;
        if (ly0Var != null && ly0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uz0Var.e = z2;
        if (ly0Var != null) {
            str2 = ly0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        uz0Var.f = str2;
        ky0 ky0Var = this.x;
        if ((ky0Var == null || ky0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        uz0Var.j = z3;
        uz0Var.z = this.i0;
        uz0Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        uz0Var.B = booleanValue;
        if (ky0Var != null) {
            f = ky0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        uz0Var.k = f;
        uz0Var.C = this.F0;
        uz0Var.u = this.B0;
        uz0Var.y = this.w0;
        uz0Var.v = this.g0;
        if (ky0Var == null || ky0Var.Q) {
            z4 = true;
        }
        uz0Var.l = z4;
        uz0Var.w = this.q0.e;
        uz0Var.s = this.W;
        tt0 tt0Var = this.G0;
        if (tt0Var != null) {
            tt0Var.b();
        }
        uz0Var.K = this.G0;
        if (ly0Var != null) {
            ix0Var = ly0Var.getWebView();
        }
        if (ix0Var != null) {
            ly0Var.J();
            uz0Var.b = ix0Var;
            uz0Var.d = ly0Var.getBotProxy();
            uz0Var.g = ix0Var.getWidth();
            uz0Var.h = ix0Var.getHeight();
            ix0Var.onPause();
        }
        boolean z5 = this.a1;
        uz0Var.G = z5;
        if (z5) {
            uz0Var.H = this.b1;
        }
        uz0Var.L = this.H0;
        this.I0 = uz0Var;
        return uz0Var;
    }

    @Override
    public final b01 mo22d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == v18.s4) {
            this.f.invalidate();
            this.H.n.b(j6c.u0(j6c.X5, this.J), 153);
            F();
            J();
        } else if (i == v18.N3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return lq2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = j6c.I.o();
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
        if (!this.U0 && (launchActivity = LaunchActivity.L1) != null) {
            launchActivity.G(true, true, true);
        }
        sy0 sy0Var = this.f;
        if (sy0Var != null) {
            sy0Var.invalidate();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            bx bxVar = new bx(getContext());
            this.c1 = bxVar;
            this.x.addView(bxVar, zdf.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new xx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cm.W3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean k(pz0 pz0Var) {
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
        cm.r(this.y0);
        v18.f(this.L).n(this, v18.B1);
        v18.f(this.L).n(this, v18.N3);
        v18.e().n(this, v18.s4);
        if (z && ((launchActivity = LaunchActivity.L1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            j7b j7bVar = this.d;
            if (j7bVar != null) {
                j7bVar.m.i = 0.0d;
                j7bVar.h();
            }
            LaunchActivity.L1.A0.b(this);
        } else {
            py0 py0Var = this.q0;
            if (py0Var != null) {
                py0Var.animate().translationY(py0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(i83.h).start();
            }
            this.H.f();
            ky0 ky0Var = this.x;
            int height = ky0Var.getHeight();
            if (py0Var != null) {
                i = py0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = cm.M(200.0f);
            } else {
                i2 = 0;
            }
            ky0Var.e(J + i2, true, new sx0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.L1;
        }
        if (ownerActivity == null) {
            return cm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        tkd tkdVar = this.A0;
        if (tkdVar != null && tkdVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            j7b j7bVar = new j7b(this, f1);
            k7b k7bVar = new k7b();
            k7bVar.b(1200.0f);
            k7bVar.a(1.0f);
            j7bVar.m = k7bVar;
            this.d = j7bVar;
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
        py0 py0Var;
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
        sy0 sy0Var = this.f;
        sy0Var.setFitsSystemWindows(true);
        sy0Var.setSystemUiVisibility(1792);
        sy0Var.setOnApplyWindowInsetsListener(new ay0(this, (byte) 0));
        if (this.i0 && ((py0Var = this.q0) == null || py0Var.getTotalHeight() <= 0)) {
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() | 2);
        } else {
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (lq2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            cm.l3(this, z);
        }
        v18.e().b(this, v18.s4);
        v18.f(this.L).b(this, v18.N3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        j7b j7bVar = this.d;
        if (j7bVar != null) {
            j7bVar.d();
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
        znd zndVar = cod.h(view, windowInsets).a;
        u16 f = zndVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        u16 f2 = zndVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = cm.X(getContext());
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
            Typeface typeface = cm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = zndVar.f(8).d;
        if (i4 > rect.bottom && i4 > cm.M(20.0f)) {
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
            pj4.g(e, true);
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
                l47 d0 = l47.d0(this.L);
                long j = this.A0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    if (d0.getUserConfig().K != 0) {
                        i = Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().K);
                    } else {
                        i = 60;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 >= d0.p1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.p1.get(i2);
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
                        d0.p1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(i / d0.getMessagesController().X2) + tL_topPeer.rating;
                    Collections.sort(d0.p1, new al6((byte) 6));
                    if (d0.p1.size() > 20) {
                        nk4.v(1, d0.p1);
                    }
                    d0.getMessagesStorage().a.b(new c37(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(v18.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cm.g3(this.y0, max);
            ky0 ky0Var = this.x;
            if (ky0Var != null) {
                ky0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!cm.N1(getContext())) {
            return;
        }
        E(true);
        sy0 sy0Var = this.f;
        sy0Var.setAlpha(0.0f);
        sy0Var.addOnLayoutChangeListener(new fy0(this, (byte) 0));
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
            cm.g2(n());
        } else {
            cm.N3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            TLRPC.User X1 = ep7.s1(this.L).X1(Long.valueOf(this.M));
            if (X1 != null) {
                str = gz2.m(0, X1.first_name, X1.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = str;
            eeVar.X = on6.M0(2131752892, null);
            alertDialog$Builder.j(on6.M0(2131752891, null), new tx0(this));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.show();
            ((TextView) eeVar.d(-1)).setTextColor(j6c.u0(j6c.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty0.w():void");
    }

    public final void x(e eVar, tkd tkdVar) {
        boolean z;
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.UserFull Y1;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        qy0 qy0Var;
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
        this.A0 = tkdVar;
        int i = tkdVar.a;
        this.L = i;
        this.N = tkdVar.b;
        this.M = tkdVar.c;
        this.P = tkdVar.h;
        this.Q = tkdVar.i;
        String str = tkdVar.e;
        this.R = str;
        if (tkdVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = ep7.s1(i).X1(Long.valueOf(this.M));
            charSequence = muc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cm.M(20.0f));
            charSequence = m14.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        qy0 qy0Var2 = this.b0;
        qy0Var2.setTitle(charSequence);
        if (z) {
            Y1 = null;
        } else {
            Y1 = ep7.s1(this.L).Y1(this.M);
        }
        f6c f6cVar = this.J;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232832).mutate();
            m7c.x(qy0Var2.getTitleTextView(), this.Q0, j6c.xi, f6cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            qy0Var2.getTitleTextView().setDrawablePadding(cm.M(2.0f));
            qy0Var2.getTitleTextView().i(new or5(this, (byte) 2));
        }
        xr0 xr0Var = this.r0;
        if (xr0Var != null) {
            if (z) {
                r = tkdVar.e;
            } else {
                r = muc.r(X1);
            }
            if (X1 != null && X1.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            b = 2;
            xr0Var.a0 = new y2c(r, 13.0f, cm.o());
            if (!z6) {
                xr0Var.b0 = null;
                xr0Var.c0 = null;
            } else {
                xr0Var.b0 = xr0Var.getContext().getResources().getDrawable(2131232830).mutate();
                xr0Var.c0 = xr0Var.getContext().getResources().getDrawable(2131232831).mutate();
            }
        } else {
            b = 2;
        }
        s6 w = qy0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                s6Var = w;
                qy0Var = qy0Var2;
                if (tL_attachMenuBot.bot_id == this.M) {
                    break;
                }
                w = s6Var;
                qy0Var2 = qy0Var;
            } else {
                s6Var = w;
                qy0Var = qy0Var2;
                tL_attachMenuBot = null;
                break;
            }
        }
        if (!this.J0 && !z) {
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
                ep7.s1(this.L).f3(X1, 0, true, new vx0(this, (byte) 1));
            }
            if (tkdVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(2131296494, 2131230874);
        } else {
            s6Var2 = s6Var;
        }
        wr0 wr0Var = new wr0(getContext());
        this.f0 = wr0Var;
        t7 c = s6Var2.c(0, wr0Var);
        this.e0 = c;
        c.setOnClickListener(new xx0(this, (byte) 1));
        qy0Var.setActionBarMenuOnItemClick(new dy0(this, (byte) 0));
        JSONObject u = u(f6cVar, false);
        ly0 ly0Var = this.H;
        ly0Var.setBotUser(X1);
        if (!z) {
            ly0Var.p(this.L, this.M);
            TLRPC.User user2 = tkdVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                l47.d0(this.L);
                if (!l47.B0(l47.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = ep7.s1(this.L).X1(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        kj4.H(this.L);
                        if (!kj4.L(user2.photo.photo_small, null, true, true).exists()) {
                            l47.d0(this.L).n1(qy5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (tkdVar.q != null) {
            s();
            return;
        }
        int i3 = tkdVar.g;
        int i4 = v18.B1;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = ep7.s1(this.L).j1(this.N);
                tL_messages_requestWebView.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = tkdVar.o;
                tL_messages_requestWebView.fullscreen = tkdVar.p;
                String str2 = tkdVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.P != 0) {
                    noa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = ep7.s1(this.L).j1(this.Q);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = ep7.s1(this.L).j1(this.Q);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestWebView, new px0(this, (byte) 4));
                v18.f(this.L).b(this, i4);
                return;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                if ((tkdVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tL_messages_requestSimpleWebView.from_switch_webview = z2;
                tL_messages_requestSimpleWebView.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestSimpleWebView.platform = "android";
                if ((tkdVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tL_messages_requestSimpleWebView.from_side_menu = z3;
                tL_messages_requestSimpleWebView.compact = tkdVar.o;
                tL_messages_requestSimpleWebView.fullscreen = tkdVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(tkdVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = tkdVar.f;
                }
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = tkdVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestSimpleWebView, new px0(this, (byte) 3));
                return;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestWebView2.peer = ep7.s1(this.L).j1(this.M);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = tkdVar.o;
                tL_messages_requestWebView2.fullscreen = tkdVar.p;
                tL_messages_requestWebView2.url = tkdVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestWebView2, new px0(this, b));
                v18.f(this.L).b(this, i4);
                return;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = tkdVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = tkdVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof zw1) {
                    zw1 zw1Var = (zw1) eVar;
                    if (zw1Var.j() != null) {
                        n1 = ep7.n1(zw1Var.j());
                    } else {
                        n1 = ep7.l1(zw1Var.e);
                    }
                } else {
                    n1 = ep7.n1(tkdVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = tkdVar.o;
                tL_messages_requestAppWebView.fullscreen = tkdVar.p;
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestAppWebView.start_param = tkdVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestAppWebView, new px0(this, (byte) 5), 66);
                return;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = ep7.s1(this.L).o1(tkdVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof zw1) {
                    zw1 zw1Var2 = (zw1) eVar;
                    if (zw1Var2.j() != null) {
                        j1 = ep7.n1(zw1Var2.j());
                    } else {
                        j1 = ep7.l1(zw1Var2.e);
                    }
                } else {
                    j1 = ep7.s1(this.L).j1(tkdVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = tkdVar.o;
                tL_messages_requestMainWebView.fullscreen = tkdVar.p;
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestMainWebView.start_param = tkdVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestMainWebView, new px0(this, (byte) 0), 66);
                return;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = tkdVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tL_messages_requestChatJoinWebView, new tc((byte) 0), new c(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    ly0Var.q(this.L, tkdVar.f, false);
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
        j6c.a(0.35f, -0.1f, i);
        final ox0 ox0Var = new ox0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = ox0Var.a;
        f6c f6cVar = this.J;
        ox0Var.c(sparseIntArray, i2, f6cVar);
        this.Z = z;
        if (lq2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        ox0Var.c(ox0Var.b, i4, f6cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = lq2.f(floatValue, i3, i);
                    ty0 ty0Var = ty0.this;
                    ty0Var.V = f;
                    ty0Var.h();
                    sy0 sy0Var = ty0Var.f;
                    sy0Var.invalidate();
                    qy0 qy0Var = ty0Var.b0;
                    qy0Var.setBackgroundColor(ty0Var.V);
                    ox0 ox0Var2 = ox0Var;
                    ox0Var2.b(qy0Var, floatValue);
                    ty0Var.a = ox0Var2.a(j6c.rj);
                    sy0Var.invalidate();
                }
            });
            duration.addListener(new jy0(this, i3, i, ox0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            sy0 sy0Var = this.f;
            sy0Var.invalidate();
            int i5 = this.V;
            qy0 qy0Var = this.b0;
            qy0Var.setBackgroundColor(i5);
            ox0Var.b(qy0Var, 1.0f);
            this.a = ox0Var.a(j6c.rj);
            sy0Var.invalidate();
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
            cm.g2(n());
        } else {
            cm.N3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
