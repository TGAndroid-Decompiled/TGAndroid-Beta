package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class at0 extends FrameLayout implements zbd, ip5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final ayb c;
    public final ws0 d;
    public final acd e;
    public final jd f;
    public final wb h;
    public final FrameLayout n;
    public final o61 r;
    public final int s;
    public vbd w;
    public final Rect x;
    public int y;

    public at0(Context context, int i, long j, ayb aybVar, ws0 ws0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = aybVar;
        this.d = ws0Var;
        this.e = new acd(this, bm.p);
        this.s = eyb.u0(eyb.X5, aybVar);
        jd jdVar = new jd(context, ws0Var);
        this.f = jdVar;
        jdVar.setFillViewport(true);
        jdVar.setVerticalScrollBarEnabled(false);
        jdVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        jdVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jdVar, j3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        o61 i2 = l4c.i(24, aybVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, j3f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, j3f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(vob vobVar, RectF rectF) {
        vobVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        vbd vbdVar = this.w;
        if (vbdVar != null) {
            mbd g = pbd.g(vbdVar);
            if (g != null) {
                g.p = null;
            }
            vbd vbdVar2 = this.w;
            mbd g2 = pbd.g(vbdVar2);
            if (g2 != null && g2.o) {
                pbd.i();
                g2.p = null;
                pbd.a.remove(g2.a);
                vbdVar2.n();
                vbdVar2.f = null;
                vbdVar2.g = null;
                vbdVar2.d = null;
                pbd.F();
            }
            this.w = null;
        }
        this.e.r();
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        wb wbVar = this.h;
        int left = wbVar.getLeft();
        jd jdVar = this.f;
        canvas.translate(left - jdVar.getScrollX(), wbVar.getTop() - jdVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        boolean o;
        String d;
        String str;
        if (!this.G && this.w != null && this.E && this.F && getWidth() > 0 && getHeight() > 0) {
            this.G = true;
            this.w.m(getWidth());
            i();
            vbd vbdVar = this.w;
            int[] iArr = gcd.a;
            ayb aybVar = this.c;
            if (aybVar != null) {
                o = aybVar.a();
            } else {
                o = eyb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = fy0.u(aybVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = gcd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                cg4.g(e, true);
                d = gcd.d(o);
            }
            vbdVar.k(d);
            vbd vbdVar2 = this.w;
            acd acdVar = this.e;
            acdVar.b(vbdVar2);
            acdVar.q(true);
            mbd g = pbd.g(this.w);
            if (g != null) {
                g.p = this;
            }
            pbd.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            acd acdVar = this.e;
            acdVar.q(false);
            acdVar.r();
            vbd vbdVar = this.w;
            if (vbdVar != null) {
                pbd.r(vbdVar);
            }
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    @Override
    public final void h() {
        this.h.invalidate();
        this.d.a();
    }

    public final void i() {
        if (this.w != null && getHeight() > 0) {
            float f = bm.p;
            vbd vbdVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = bm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (vbdVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(vbdVar.w)) {
                    return;
                }
                vbdVar.w = format;
                vbdVar.x = true;
                bm.f3(new ubd(vbdVar, (byte) 1));
            }
        }
    }

    @Override
    public final void j() {
        this.h.requestLayout();
    }

    public final void k() {
        String M0;
        ws0 ws0Var = this.d;
        zs0 zs0Var = ws0Var.a;
        TLRPC.Dialog S0 = zs0Var.getMessagesController().S0(zs0Var.a);
        if (S0 != null && S0.top_message != 0 && !ws0Var.a.f0()) {
            zs0 zs0Var2 = ws0Var.a;
            TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = ii6.M0(2131746350, null);
            } else {
                M0 = ii6.M0(2131752987, null);
            }
        } else {
            M0 = ii6.M0(2131744475, null);
        }
        this.r.i(M0, false, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = true;
        f();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E = false;
        g();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        vbd vbdVar = this.w;
        if (vbdVar != null && this.G) {
            vbdVar.m(i);
            i();
        }
        bm.f3(new uz(this, (byte) 27));
    }

    public void setActive(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            f();
        } else {
            g();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        i();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        vbd vbdVar;
        ConcurrentHashMap concurrentHashMap = pbd.a;
        if (tL_botProfileWidget != null && tL_botProfileWidget.payload != null) {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(tL_botProfileWidget.payload));
            sb.append("/");
            sb.append(tL_botProfileWidget.can_query ? 1 : 0);
            sb.append(tL_botProfileWidget.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = pbd.a;
            mbd mbdVar = (mbd) concurrentHashMap2.get(sb2);
            if (mbdVar == null) {
                mbd mbdVar2 = new mbd(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, mbdVar2);
                am7 a0 = am7.a0(mbdVar2.b);
                a0.a.b(new j8d(a0, mbdVar2, (byte) 10));
            } else {
                mbdVar.s = tL_botProfileWidget.public_data_hash;
                pbd.a(mbdVar, pbd.D(tL_botProfileWidget.chat_data), pbd.D(tL_botProfileWidget.public_data));
            }
            vbdVar = pbd.h(sb2);
        } else {
            vbdVar = null;
        }
        if (vbdVar == this.w) {
            return;
        }
        c();
        this.w = vbdVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
