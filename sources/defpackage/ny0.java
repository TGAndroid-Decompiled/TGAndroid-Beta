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
public final class ny0 extends Dialog implements ax7, uz0 {
    public static final HashSet e1 = new HashSet();
    public static final yva f1;
    public static int g1;
    public t0g A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public qt0 G0;
    public final fy0 H;
    public boolean H0;
    public final ly0 I;
    public nz0 I0;
    public final ule J;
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
    public fme P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public h16 S0;
    public final Paint T;
    public hr0 T0;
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
    public final ky0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public lx c1;
    public sza d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public r7 e0;
    public final my0 f;
    public tr0 f0;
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
    public final jy0 q0;
    public int r;
    public final ur0 r0;
    public final oz0 s;
    public o41 s0;
    public gr0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final kz0 w;
    public boolean w0;
    public final ey0 x;
    public final r98 x0;
    public final FrameLayout.LayoutParams y;
    public final mx0 y0;
    public int z0;

    static {
        yva yvaVar = new yva(new pn0((byte) 10), new pn0((byte) 11));
        yvaVar.c = 100.0f;
        f1 = yvaVar;
        g1 = 0;
    }

    public ny0(Context context, ule uleVar) {
        super(context, 2131755352);
        boolean z;
        Object obj;
        oz0 oz0Var;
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
        this.y0 = new mx0(this, (byte) 1);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = uleVar;
        int v0 = yle.v0(null, yle.rj, false);
        this.b = v0;
        this.a = v0;
        ey0 ey0Var = new ey0((byte) 0, context, this);
        this.x = ey0Var;
        ey0Var.setAllowFullSizeSwipe(true);
        ey0Var.setShouldWaitWebViewScroll(true);
        int i = yle.X5;
        fy0 fy0Var = new fy0(this, context, uleVar, yle.u0(i, uleVar), (byte) 0);
        this.H = fy0Var;
        fy0Var.setOnVerifiedAge(this.P0);
        fy0Var.setDelegate(new iy0(this, context, uleVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(1073741824);
        this.V = yle.u0(i, uleVar);
        int u0 = yle.u0(yle.U6, uleVar);
        this.W = u0;
        nm.t3(this, u0, false, null);
        my0 my0Var = new my0(this, context);
        this.f = my0Var;
        my0Var.setDelegate(new ox0(this, (byte) 0));
        FrameLayout.LayoutParams e = euh.e(-1, -1, 49);
        this.y = e;
        my0Var.addView(ey0Var, e);
        jy0 jy0Var = new jy0(this, getContext(), uleVar);
        this.q0 = jy0Var;
        jy0Var.setOnButtonClickListener(new px0(this, (byte) 0));
        jy0Var.setOnResizeListener(new mx0(this, (byte) 3));
        my0Var.addView(jy0Var, euh.e(-1, -2, 81));
        ur0 ur0Var = new ur0(getContext());
        this.r0 = ur0Var;
        ur0Var.setAlpha(0.0f);
        ur0Var.setVisibility(8);
        if (!mk7.w1(this.L).r4.X1.f && apa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.j0 = z;
        if (z) {
            obj = ey0Var.getRenderNode();
        } else {
            obj = null;
        }
        ur0Var.setParentRenderNode(obj);
        my0Var.addView(ur0Var, euh.e(-1, -1, 119));
        ur0Var.setOnCloseClickListener(new mx0(this, (byte) 4));
        ur0Var.setOnCollapseClickListener(new mx0(this, (byte) 5));
        ur0Var.setOnMenuClickListener(new mx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = euh.e(-1, 200, 55);
        this.v0 = e2;
        my0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(2131231246).mutate();
        ?? aVar = new a(context, uleVar);
        this.b0 = aVar;
        aVar.setBackgroundColor(0);
        aVar.setBackButtonImage(2131231278);
        F();
        aVar.setActionBarMenuOnItemClick(new xx0(this, (byte) 1));
        aVar.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = euh.e(-1, -2, 49);
        this.c0 = e3;
        my0Var.addView((View) aVar, e3);
        ?? k32Var = new k32(context, uleVar);
        this.I = k32Var;
        my0Var.addView((View) k32Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        fy0Var.setWebViewProgressListener(new px(this, (byte) 1));
        ey0Var.addView(fy0Var, euh.c(-1.0f, -1));
        ey0Var.setScrollListener(new mx0(this, (byte) 7));
        ey0Var.setScrollEndListener(new mx0(this, (byte) 8));
        ey0Var.setDelegate(new nx0(this));
        ey0Var.setIsKeyboardVisible(new nx0(this));
        r98 r98Var = new r98(context);
        this.x0 = r98Var;
        my0Var.addView(r98Var, euh.c(-1.0f, -1));
        setContentView(my0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            oz0Var = launchActivity.P();
        } else {
            oz0Var = null;
        }
        this.s = oz0Var;
        if (oz0Var != null) {
            nt0 nt0Var = new nt0(my0Var, (byte) 6);
            mx0 mx0Var = new mx0(this, (byte) 2);
            oz0Var.M.add(nt0Var);
            oz0Var.N.add(mx0Var);
            this.w = new kz0(oz0Var);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        wrb wrbVar;
        ArrayList<wrb> arrayList = zz6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                wrb wrbVar2 = arrayList.get(i2);
                i2++;
                wrb wrbVar3 = wrbVar2;
                if (wrbVar3.bot_id == j) {
                    wrbVar = wrbVar3;
                    break;
                }
            } else {
                wrbVar = null;
                break;
            }
        }
        if (wrbVar == null) {
            return;
        }
        String a0 = fj6.a0(null, null, 2131752945, wrbVar.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = fj6.M0(2131752944, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(a0);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new xg(i, j, wrbVar, runnable));
        nu8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(ule uleVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = yle.s(-16777216, yle.u0(yle.b5, uleVar));
            vbf vbfVar = new vbf() {
                @Override
                public final Object a(Object obj) {
                    int s2 = yle.s(s, ((Integer) obj).intValue());
                    Integer valueOf = Integer.valueOf(s2);
                    if (z) {
                        return String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2)));
                    }
                    return valueOf;
                }
            };
            jSONObject.put("bg_color", vbfVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", vbfVar.a(Integer.valueOf(yle.u0(yle.X5, uleVar))));
            int i = yle.U6;
            jSONObject.put("secondary_bg_color", vbfVar.a(Integer.valueOf(yle.u0(i, uleVar))));
            jSONObject.put("text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.A6, uleVar))));
            jSONObject.put("hint_color", vbfVar.a(Integer.valueOf(yle.u0(yle.B6, uleVar))));
            jSONObject.put("link_color", vbfVar.a(Integer.valueOf(yle.u0(yle.D6, uleVar))));
            jSONObject.put("button_color", vbfVar.a(Integer.valueOf(yle.u0(yle.xi, uleVar))));
            jSONObject.put("button_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.Bi, uleVar))));
            jSONObject.put("header_bg_color", vbfVar.a(Integer.valueOf(yle.u0(yle.m8, uleVar))));
            jSONObject.put("accent_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.k6, uleVar))));
            jSONObject.put("section_header_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.F6, uleVar))));
            jSONObject.put("subtitle_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.t6, uleVar))));
            jSONObject.put("destructive_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.j7, uleVar))));
            jSONObject.put("section_separator_color", vbfVar.a(Integer.valueOf(yle.u0(yle.X6, uleVar))));
            jSONObject.put("bottom_bar_bg_color", vbfVar.a(Integer.valueOf(yle.u0(i, uleVar))));
            return jSONObject;
        } catch (Exception e) {
            ug4.g(e, true);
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
            duration.setInterpolator(i63.f);
            this.X0.addUpdateListener(new kx0(this, color, i, (byte) 0));
            this.X0.addListener(new qo(this, i, (byte) 1));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        lx lxVar = this.c1;
        if (lxVar != null) {
            if (nm.B(paint.getColor()) > 0.721f) {
                z2 = false;
            }
            lxVar.b(z2, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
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
        if (z3 && !mk7.w1(this.L).r4.X1.f && apa.o() >= 2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.j0 = z4;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            qz qzVar = ur0Var.e0;
            nm.r(qzVar);
            ur0Var.Q = z;
            if (!z2) {
                ur0Var.R.g(z, true);
            }
            ur0Var.invalidate();
            if (z) {
                nm.i3(qzVar, 2500L);
            }
            ur0 ur0Var2 = this.r0;
            if (this.j0) {
                obj = this.x.getRenderNode();
            } else {
                obj = null;
            }
            ur0Var2.setParentRenderNode(obj);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (z2) {
            I();
            L();
            H();
            if (nm.S1() && !nm.E && !nm.R1()) {
                int i2 = nm.q.x;
                f2 = (i2 - ((int) (Math.min(i2, point.y) * 0.8f))) / 2.0f;
            } else {
                f2 = 0.0f;
            }
            int i3 = this.n.left;
            if (z) {
                f3 = i3 + f2;
                f4 = this.x.getTranslationY();
                currentActionBarHeight = -nm.M(24.0f);
            } else {
                f3 = (-i3) - f2;
                f2 = -f2;
                f4 = -nm.M(24.0f);
                currentActionBarHeight = (a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f);
            }
            float f6 = currentActionBarHeight;
            float currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
            ey0 ey0Var = this.x;
            sza szaVar = ey0Var.w;
            if (szaVar != null) {
                szaVar.d();
            }
            sza szaVar2 = ey0Var.K;
            if (szaVar2 != null) {
                szaVar2.d();
            }
            this.x.setSwipeOffsetAnimationDisallowed(true);
            this.b0.setVisibility(0);
            ey0 ey0Var2 = this.x;
            if (z) {
                ey0Var2.setTopActionBarOffsetY(-nm.M(24.0f));
            } else {
                ey0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - nm.M(24.0f));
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
            this.x.setTranslationY(nm.V1(f4, f6, this.l0));
            this.x.setTranslationX(nm.V1(f3, 0.0f, this.l0));
            this.q0.setTranslationX(nm.V1(f2, 0.0f, this.l0));
            this.r0.setAlpha(this.k0);
            this.f.invalidate();
            this.H.setViewPortHeightOffset(this.x.getTranslationY() - f6);
            this.H.l(false, false);
            this.m0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z0 = ofFloat;
            float f7 = f3;
            ofFloat.addUpdateListener(new ay0(this, z, f4, f6, f7, f2));
            this.Z0.addListener(new by0(this, z, currentActionBarHeight2, f7));
            this.Z0.setDuration(280L);
            this.Z0.setInterpolator(i63.h);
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
        ky0 ky0Var = this.b0;
        if (z) {
            i = 8;
        }
        ky0Var.setVisibility(i);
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
        jy0 jy0Var = this.q0;
        Paint paint = jy0Var.a;
        jy0Var.e.b = i;
        paint.setColor(i);
        if (!z) {
            jy0Var.d.a(i, true);
            this.W = i;
            h();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new kx0(this, i2, i, (byte) 1));
            duration.addListener(new cy0(this, i2, i, (byte) 0));
            duration.start();
        }
        nm.t3(this, this.W, false, null);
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
        ofFloat.addListener(new y7(this, z, (byte) 7));
        this.W0.addUpdateListener(new lx0(this, (byte) 0));
        this.W0.setInterpolator(i63.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = yle.A6;
            ule uleVar = this.J;
            int u0 = yle.u0(i, uleVar);
            ky0 ky0Var = this.b0;
            ky0Var.setTitleColor(u0);
            ky0Var.M(yle.u0(i, uleVar), false);
            ky0Var.L(yle.u0(yle.o8, uleVar), false);
            ky0Var.N(yle.u0(yle.A8, uleVar), false);
            ky0Var.O(yle.u0(yle.y8, uleVar), false, false);
            ky0Var.O(yle.u0(yle.z8, uleVar), true, false);
            ky0Var.P(yle.u0(yle.C5, uleVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        o41 o41Var;
        boolean z;
        ir0 c = ir0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        hr0 hr0Var = c.f;
        boolean z2 = true;
        if (hr0Var == null) {
            o41 o41Var2 = this.s0;
            if (o41Var2 != null) {
                o41Var2.b();
                this.s0 = null;
            }
        } else if ((hr0Var.c() && !hr0Var.l) || hr0Var.k) {
            if (this.T0 != hr0Var && (o41Var = this.s0) != null) {
                o41Var.b();
                this.s0 = null;
            }
            o41 o41Var3 = this.s0;
            if (o41Var3 == null || !o41Var3.m) {
                this.T0 = hr0Var;
                gr0 gr0Var = new gr0(getContext(), this.J);
                this.t0 = gr0Var;
                o41 f = o41.f(this.u0, gr0Var, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(hr0Var)) {
                this.s0 = null;
            }
            hr0Var.k = false;
            hr0Var.l = true;
        } else {
            gr0 gr0Var2 = this.t0;
            if (gr0Var2 != null) {
                this.T0 = hr0Var;
                if (gr0Var2.g(hr0Var)) {
                    this.s0 = null;
                }
            }
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            hr0 hr0Var2 = (hr0) entry.getKey();
            a8Var.setText(hr0Var2.c);
            if (!hr0Var2.c()) {
                a8Var.setSubtext(nm.j0(hr0Var2.g, false, false));
            } else {
                Pair b = hr0Var2.b();
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i > 0) {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false) + " / " + nm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false));
                }
            }
            if (hr0Var2.c()) {
                a8Var.setRightIcon(2131232111);
                a8Var.b.setPadding(0, 0, nm.M(32.0f), 0);
            } else if (hr0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new s(this, hr0Var2, (byte) 25));
        }
        tr0 tr0Var = this.f0;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                if (((hr0) obj2).c()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (tr0Var.e != z) {
            tr0Var.e = z;
            tr0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((hr0) obj3).c()) {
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
        gr0 gr0Var = this.t0;
        if (gr0Var == null) {
            return;
        }
        if (this.i0) {
            gr0Var.setArrow(nm.Y1(this.k0, nm.M(24.0f), nm.M(26.0f)));
        } else if (this.c > 0.5f) {
            gr0Var.setArrow(nm.M(24.0f));
        } else {
            gr0Var.setArrow(-1);
        }
    }

    public final void I() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ur0 ur0Var = this.r0;
        Rect rect = this.n;
        ur0Var.setInsets(rect);
        boolean z = this.i0;
        fy0 fy0Var = this.H;
        my0 my0Var = this.f;
        jy0 jy0Var = this.q0;
        int i7 = 0;
        if (z) {
            if (jy0Var != null && jy0Var.getTotalHeight() > 0) {
                i5 = rect.bottom;
            } else {
                i5 = 0;
            }
            int i8 = rect.left;
            int i9 = rect.top;
            int i10 = rect.right;
            if (this.r > i5 || (jy0Var != null && jy0Var.getTotalHeight() > 0)) {
                i6 = 0;
            } else {
                i6 = rect.bottom;
            }
            Rect rect2 = new Rect(i8, i9, i10, i6);
            int M = nm.M(46.0f);
            fy0Var.N(rect2, false);
            fy0Var.M(M, false);
            my0Var.setPadding(0, 0, 0, Math.max(this.r, i5));
        } else {
            fy0Var.N(new Rect(0, 0, 0, 0), false);
            fy0Var.M(0, false);
            int i11 = rect.left;
            int i12 = rect.right;
            int i13 = this.r;
            oz0 oz0Var = this.s;
            if (oz0Var != null) {
                i = oz0Var.L;
            } else {
                i = 0;
            }
            my0Var.setPadding(i11, 0, i12, Math.max(i13, i + rect.bottom));
        }
        this.y.topMargin = nm.M(24.0f);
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
        ey0 ey0Var = this.x;
        if (!z3) {
            ey0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ey0Var.setTopActionBarOffsetY(-nm.M(24.0f));
            } else {
                ey0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f));
            }
            ey0Var.setSwipeOffsetAnimationDisallowed(false);
            ey0Var.c();
            ey0Var.invalidate();
            ey0Var.requestLayout();
        }
        if (ey0Var != null) {
            ey0Var.setFullSize(p());
        }
        jy0Var.requestLayout();
        my0Var.requestLayout();
        if (!this.i0) {
            i7 = 8;
        }
        ur0Var.setVisibility(i7);
    }

    public final void J() {
        boolean z;
        int i;
        boolean z2 = true;
        if (this.Z) {
            z = !this.X;
        } else {
            z = (nm.S1() || so2.h(yle.v0(null, yle.X5, true)) < 0.7210000157356262d || this.c < 0.85f) ? false : false;
        }
        Boolean bool = this.e;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.e = Boolean.valueOf(z);
        my0 my0Var = this.f;
        int systemUiVisibility = my0Var.getSystemUiVisibility();
        if (z) {
            i = systemUiVisibility | 8192;
        } else {
            i = systemUiVisibility & (-8193);
        }
        my0Var.setSystemUiVisibility(i);
    }

    public final void K() {
        dx0 webView;
        fy0 fy0Var = this.H;
        if (fy0Var == null || (webView = fy0Var.getWebView()) == null) {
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
            my0 my0Var = this.f;
            if (z) {
                attributes.flags |= i;
                jy0 jy0Var = this.q0;
                if ((jy0Var == null || jy0Var.getTotalHeight() <= 0) && !my0Var.b0) {
                    my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void a(boolean z) {
        m(false);
    }

    @Override
    public final nz0 c() {
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        boolean booleanValue;
        float f;
        nz0 nz0Var = new nz0();
        nz0Var.q = this.V;
        nz0Var.p = this.z0;
        nz0Var.n = this.Z;
        nz0Var.o = this.a0;
        nz0Var.r = this.U.getColor();
        nz0Var.a = this.A0;
        boolean z4 = false;
        fy0 fy0Var = this.H;
        if (fy0Var != null && fy0Var.R) {
            z = true;
        } else {
            z = false;
        }
        nz0Var.t = z;
        nz0Var.D = yle.I.o();
        dx0 dx0Var = null;
        if (fy0Var != null) {
            str = fy0Var.getUrlLoaded();
        } else {
            str = null;
        }
        nz0Var.x = str;
        if (fy0Var != null && fy0Var.x0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nz0Var.e = z2;
        if (fy0Var != null) {
            str2 = fy0Var.getTrustedOrigin();
        } else {
            str2 = null;
        }
        nz0Var.f = str2;
        ey0 ey0Var = this.x;
        if ((ey0Var == null || ey0Var.getSwipeOffsetY() >= 0.0f) && !this.C0 && !p() && !this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        nz0Var.j = z3;
        nz0Var.z = this.i0;
        nz0Var.A = this.j0;
        Boolean bool = this.E0;
        if (bool == null) {
            booleanValue = this.D0;
        } else {
            booleanValue = bool.booleanValue();
        }
        nz0Var.B = booleanValue;
        if (ey0Var != null) {
            f = ey0Var.getOffsetY();
        } else {
            f = Float.MAX_VALUE;
        }
        nz0Var.k = f;
        nz0Var.C = this.F0;
        nz0Var.u = this.B0;
        nz0Var.y = this.w0;
        nz0Var.v = this.g0;
        if (ey0Var == null || ey0Var.Q) {
            z4 = true;
        }
        nz0Var.l = z4;
        nz0Var.w = this.q0.e;
        nz0Var.s = this.W;
        qt0 qt0Var = this.G0;
        if (qt0Var != null) {
            qt0Var.b();
        }
        nz0Var.K = this.G0;
        if (fy0Var != null) {
            dx0Var = fy0Var.getWebView();
        }
        if (dx0Var != null) {
            fy0Var.J();
            nz0Var.b = dx0Var;
            nz0Var.d = fy0Var.getBotProxy();
            nz0Var.g = dx0Var.getWidth();
            nz0Var.h = dx0Var.getHeight();
            dx0Var.onPause();
        }
        boolean z5 = this.a1;
        nz0Var.G = z5;
        if (z5) {
            nz0Var.H = this.b1;
        }
        nz0Var.L = this.H0;
        this.I0 = nz0Var;
        return nz0Var;
    }

    @Override
    public final vz0 mo4d() {
        return this.f;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
            }
        } else if (i == ex7.w4) {
            this.f.invalidate();
            this.H.n.b(yle.u0(yle.X5, this.J), 153);
            F();
            J();
        } else if (i == ex7.Q3) {
            G();
        }
    }

    @Override
    public final void dismiss() {
        m(false);
    }

    @Override
    public final int e(int i) {
        return so2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (botappsettings != null) {
            boolean o = yle.I.o();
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
        my0 my0Var = this.f;
        if (my0Var != null) {
            my0Var.invalidate();
        }
    }

    public final void i() {
        if (this.c1 == null) {
            lx lxVar = new lx(getContext());
            this.c1 = lxVar;
            this.x.addView(lxVar, euh.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new rx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            nm.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(iz0 iz0Var) {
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
        nm.r(this.y0);
        ex7.f(this.L).n(this, ex7.B1);
        ex7.f(this.L).n(this, ex7.Q3);
        ex7.e().n(this, ex7.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            sza szaVar = this.d;
            if (szaVar != null) {
                szaVar.m.i = 0.0d;
                szaVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            jy0 jy0Var = this.q0;
            if (jy0Var != null) {
                jy0Var.animate().translationY(jy0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(i63.h).start();
            }
            this.H.f();
            ey0 ey0Var = this.x;
            int height = ey0Var.getHeight();
            if (jy0Var != null) {
                i = jy0Var.getTotalHeight();
            } else {
                i = 0;
            }
            int i3 = height + i;
            Rect rect = this.n;
            int J = this.f.J() + i3 + rect.top + rect.bottom;
            if (p()) {
                i2 = nm.M(200.0f);
            } else {
                i2 = 0;
            }
            ey0Var.e(J + i2, true, new mx0(this, (byte) 0));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        if (ownerActivity == null) {
            return nm.X(getContext());
        }
        return ownerActivity;
    }

    public final boolean o() {
        t0g t0gVar = this.A0;
        if (t0gVar != null && t0gVar.g == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            sza szaVar = new sza(this, f1);
            tza tzaVar = new tza();
            tzaVar.b(1200.0f);
            tzaVar.a(1.0f);
            szaVar.m = tzaVar;
            this.d = szaVar;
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
        jy0 jy0Var;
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
        my0 my0Var = this.f;
        my0Var.setFitsSystemWindows(true);
        my0Var.setSystemUiVisibility(1792);
        my0Var.setOnApplyWindowInsetsListener(new ux0(this, (byte) 0));
        if (this.i0 && ((jy0Var = this.q0) == null || jy0Var.getTotalHeight() <= 0)) {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
        } else {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
        }
        if (i >= 26) {
            if (so2.h(this.W) < 0.7210000157356262d) {
                z = false;
            }
            nm.n3(this, z);
        }
        ex7.e().b(this, ex7.w4);
        ex7.f(this.L).b(this, ex7.Q3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        sza szaVar = this.d;
        if (szaVar != null) {
            szaVar.d();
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
        y3g y3gVar = b4g.h(view, windowInsets).a;
        ex5 f = y3gVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        ex5 f2 = y3gVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            Activity X = nm.X(getContext());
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
            Typeface typeface = nm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            } else {
                i = 0;
            }
            rect.top = Math.max(i3, i);
        }
        int i4 = y3gVar.f(8).d;
        if (i4 > rect.bottom && i4 > nm.M(20.0f)) {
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
            ug4.g(e, true);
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
            if (tLObject instanceof m5d) {
                m5d m5dVar = (m5d) tLObject;
                this.O = m5dVar.query_id;
                str = m5dVar.url;
                z = m5dVar.same_origin;
                this.E0 = Boolean.valueOf(m5dVar.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(m5dVar.fullscreen, !z2, this.j0);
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
                zz6 e0 = zz6.e0(this.L);
                long j = this.A0.c;
                k2d b2 = e0.getMessagesController().b2(Long.valueOf(j));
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
                        mvc mvcVar = (mvc) e0.p1.get(i2);
                        if (mvcVar.peer.user_id == j) {
                            r5 = mvcVar;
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
                    Collections.sort(e0.p1, new wf6((byte) 11));
                    if (e0.p1.size() > 20) {
                        sh4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new py6(e0, j, 2, r5.rating));
                    e0.getNotificationCenter().k(ex7.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            nm.i3(this.y0, max);
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
            }
        }
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        E(true);
        my0 my0Var = this.f;
        my0Var.setAlpha(0.0f);
        my0Var.addOnLayoutChangeListener(new zx0(this, (byte) 0));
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
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    public final boolean v() {
        String str;
        if (this.w0) {
            k2d b2 = mk7.w1(this.L).b2(Long.valueOf(this.M));
            if (b2 != null) {
                str = jx2.m(0, b2.first_name, b2.last_name);
            } else {
                str = null;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = str;
            zeVar.X = fj6.M0(2131752860, null);
            alertDialog$Builder.j(fj6.M0(2131752859, null), new nx0(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.show();
            ((TextView) zeVar.d(-1)).setTextColor(yle.u0(yle.k7, this.J));
            return false;
        }
        m(false);
        return true;
    }

    public final void w() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny0.w():void");
    }

    public final void x(e eVar, t0g t0gVar) {
        boolean z;
        k2d b2;
        CharSequence charSequence;
        l2d c2;
        k2d k2dVar;
        r6 r6Var;
        ky0 ky0Var;
        wrb wrbVar;
        r6 r6Var2;
        boolean z2;
        boolean z3;
        g8c q1;
        g8c n1;
        boolean z4;
        boolean z5;
        TL_bots.botAppSettings botappsettings;
        String r;
        boolean z6;
        this.A0 = t0gVar;
        int i = t0gVar.a;
        this.L = i;
        this.N = t0gVar.b;
        this.M = t0gVar.c;
        this.P = t0gVar.h;
        this.Q = t0gVar.i;
        String str = t0gVar.e;
        this.R = str;
        if (t0gVar.g == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = mk7.w1(i).b2(Long.valueOf(this.M));
            charSequence = faf.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(20.0f));
            charSequence = oz3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        ky0 ky0Var2 = this.b0;
        ky0Var2.setTitle(charSequence);
        if (z) {
            c2 = null;
        } else {
            c2 = mk7.w1(this.L).c2(this.M);
        }
        ule uleVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (k2dVar = c2.user) != null && k2dVar.verified)) {
            this.Q0 = getContext().getResources().getDrawable(2131232833).mutate();
            ane.x(ky0Var2.getTitleTextView(), this.Q0, yle.xi, uleVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(255);
            ky0Var2.getTitleTextView().setDrawablePadding(nm.M(2.0f));
            ky0Var2.getTitleTextView().i(new zm5(this, (byte) 2));
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            if (z) {
                r = t0gVar.e;
            } else {
                r = faf.r(b2);
            }
            if (b2 != null && b2.verified) {
                z6 = true;
            } else {
                z6 = false;
            }
            ur0Var.a0 = new mie(r, 13.0f, nm.o());
            if (!z6) {
                ur0Var.b0 = null;
                ur0Var.c0 = null;
            } else {
                ur0Var.b0 = ur0Var.getContext().getResources().getDrawable(2131232831).mutate();
                ur0Var.c0 = ur0Var.getContext().getResources().getDrawable(2131232832).mutate();
            }
        }
        r6 y = ky0Var2.y();
        y.removeAllViews();
        ArrayList<wrb> arrayList = zz6.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                wrb wrbVar2 = arrayList.get(i2);
                i2++;
                wrbVar = wrbVar2;
                r6Var = y;
                ky0Var = ky0Var2;
                if (wrbVar.bot_id == this.M) {
                    break;
                }
                y = r6Var;
                ky0Var2 = ky0Var;
            } else {
                r6Var = y;
                ky0Var = ky0Var2;
                wrbVar = null;
                break;
            }
        }
        if (!this.J0 && !z) {
            if (c2 != null) {
                wsb wsbVar = c2.bot_info;
                if (wsbVar != null && (botappsettings = wsbVar.app_settings) != null) {
                    z4 = false;
                    g(botappsettings, false);
                } else {
                    z4 = false;
                }
                z5 = true;
            } else {
                z4 = false;
                z5 = true;
                mk7.w1(this.L).i3(b2, 0, true, new px0(this, (byte) 1));
            }
            if (t0gVar.p) {
                C(z5, z4, this.j0);
            }
        }
        if (this.P0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(2131296494, 2131230875);
        } else {
            r6Var2 = r6Var;
        }
        tr0 tr0Var = new tr0(getContext());
        this.f0 = tr0Var;
        r7 c = r6Var2.c(0, tr0Var);
        this.e0 = c;
        c.setOnClickListener(new rx0(this, (byte) 1));
        ky0Var.setActionBarMenuOnItemClick(new xx0(this, (byte) 0));
        JSONObject u = u(uleVar, false);
        fy0 fy0Var = this.H;
        fy0Var.setBotUser(b2);
        if (!z) {
            fy0Var.p(this.L, this.M);
            k2d k2dVar2 = t0gVar.m;
            if (wrbVar != null && wrbVar.show_in_side_menu) {
                zz6.e0(this.L);
                if (!zz6.C0(zz6.i2 ? 1 : 0, this.M)) {
                    if (k2dVar2 == null) {
                        k2dVar2 = mk7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (k2dVar2 != null && k2dVar2.photo != null) {
                        pg4.I(this.L);
                        if (!pg4.M(k2dVar2.photo.photo_small, null, true, true).exists()) {
                            zz6.e0(this.L).o1(au5.l(this.L, 1, k2dVar2), 0);
                        }
                    }
                }
            }
        }
        if (t0gVar.q != null) {
            s();
            return;
        }
        int i3 = t0gVar.g;
        int i4 = ex7.B1;
        switch (i3) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(this.L).n1(this.N);
                tLMethod.bot = mk7.w1(this.L).s1(this.M);
                tLMethod.platform = "android";
                tLMethod.compact = t0gVar.o;
                tLMethod.fullscreen = t0gVar.p;
                String str2 = t0gVar.f;
                if (str2 != null) {
                    tLMethod.url = str2;
                }
                if (this.P != 0) {
                    oha.B(this.L);
                    int i5 = this.P;
                    k9c k9cVar = new k9c();
                    k9cVar.reply_to_msg_id = i5;
                    tLMethod.reply_to = k9cVar;
                    if (this.Q != 0) {
                        k9cVar.monoforum_peer_id = mk7.w1(this.L).n1(this.Q);
                        tLMethod.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    k9c k9cVar2 = new k9c();
                    tLMethod.reply_to = k9cVar2;
                    k9cVar2.monoforum_peer_id = mk7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod, new jx0(this, (byte) 4));
                ex7.f(this.L).b(this, i4);
                return;
            case 1:
                ?? tLMethod2 = new TLMethod();
                if ((t0gVar.n & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod2.from_switch_webview = z2;
                tLMethod2.bot = mk7.w1(this.L).s1(this.M);
                tLMethod2.platform = "android";
                if ((t0gVar.n & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tLMethod2.from_side_menu = z3;
                tLMethod2.compact = t0gVar.o;
                tLMethod2.fullscreen = t0gVar.p;
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod2.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                if (!TextUtils.isEmpty(t0gVar.f)) {
                    tLMethod2.url = t0gVar.f;
                }
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    tLMethod2.start_param = t0gVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod2, new jx0(this, (byte) 3));
                return;
            case 2:
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = mk7.w1(this.L).s1(this.M);
                tLMethod3.peer = mk7.w1(this.L).n1(this.M);
                tLMethod3.platform = "android";
                tLMethod3.compact = t0gVar.o;
                tLMethod3.fullscreen = t0gVar.p;
                tLMethod3.url = t0gVar.f;
                if (u != null) {
                    ?? tLObject3 = new TLObject();
                    tLMethod3.theme_params = tLObject3;
                    tLObject3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod3, new jx0(this, (byte) 2));
                ex7.f(this.L).b(this, i4);
                return;
            case 3:
                ?? tLMethod4 = new TLMethod();
                ?? tLObject4 = new TLObject();
                qsb qsbVar = t0gVar.j;
                tLObject4.id = qsbVar.id;
                tLObject4.access_hash = qsbVar.access_hash;
                tLMethod4.app = tLObject4;
                tLMethod4.write_allowed = t0gVar.k;
                tLMethod4.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    if (yv1Var.i() != null) {
                        q1 = mk7.q1(yv1Var.i());
                    } else {
                        q1 = mk7.o1(yv1Var.e);
                    }
                } else {
                    q1 = mk7.q1(t0gVar.m);
                }
                tLMethod4.peer = q1;
                tLMethod4.compact = t0gVar.o;
                tLMethod4.fullscreen = t0gVar.p;
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    tLMethod4.start_param = t0gVar.l;
                }
                if (u != null) {
                    ?? tLObject5 = new TLObject();
                    tLMethod4.theme_params = tLObject5;
                    tLObject5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod4, new jx0(this, (byte) 5), 66);
                return;
            case 4:
                ?? tLMethod5 = new TLMethod();
                tLMethod5.bot = mk7.w1(this.L).s1(t0gVar.c);
                tLMethod5.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar;
                    if (yv1Var2.i() != null) {
                        n1 = mk7.q1(yv1Var2.i());
                    } else {
                        n1 = mk7.o1(yv1Var2.e);
                    }
                } else {
                    n1 = mk7.w1(this.L).n1(t0gVar.b);
                }
                tLMethod5.peer = n1;
                tLMethod5.compact = t0gVar.o;
                tLMethod5.fullscreen = t0gVar.p;
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    tLMethod5.start_param = t0gVar.l;
                }
                if (u != null) {
                    ?? tLObject6 = new TLObject();
                    tLMethod5.theme_params = tLObject6;
                    tLObject6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod5, new jx0(this, (byte) 0), 66);
                return;
            case 5:
                ?? tLMethod6 = new TLMethod();
                tLMethod6.platform = "android";
                tLMethod6.query_id = t0gVar.d;
                if (u != null) {
                    ?? tLObject7 = new TLObject();
                    tLMethod6.theme_params = tLObject7;
                    tLObject7.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod6, new lc((byte) 0), new d(this, (byte) 19), 66);
                return;
            case 6:
                if (!this.J0) {
                    fy0Var.q(this.L, t0gVar.f, false);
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
        yle.a(0.35f, -0.1f, i);
        final ix0 ix0Var = new ix0();
        int i4 = 0;
        if (this.Z) {
            i2 = this.V;
        } else {
            i2 = 0;
        }
        ule uleVar = this.J;
        ix0Var.m((SparseIntArray) ix0Var.b, i2, uleVar);
        this.Z = z;
        if (so2.h(i) < 0.7210000157356262d) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.X = z3;
        if (this.Z) {
            i4 = i;
        }
        ix0Var.m((SparseIntArray) ix0Var.c, i4, uleVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = so2.f(floatValue, i3, i);
                    ny0 ny0Var = ny0.this;
                    ny0Var.V = f;
                    ny0Var.h();
                    my0 my0Var = ny0Var.f;
                    my0Var.invalidate();
                    ky0 ky0Var = ny0Var.b0;
                    ky0Var.setBackgroundColor(ny0Var.V);
                    ix0 ix0Var2 = ix0Var;
                    ix0Var2.j(ky0Var, floatValue);
                    ny0Var.a = ix0Var2.c(yle.rj);
                    my0Var.invalidate();
                }
            });
            duration.addListener(new dy0(this, i3, i, ix0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            my0 my0Var = this.f;
            my0Var.invalidate();
            int i5 = this.V;
            ky0 ky0Var = this.b0;
            ky0Var.setBackgroundColor(i5);
            ix0Var.j(ky0Var, 1.0f);
            this.a = ix0Var.c(yle.rj);
            my0Var.invalidate();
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
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    @Override
    public final void b(boolean z) {
    }
}
