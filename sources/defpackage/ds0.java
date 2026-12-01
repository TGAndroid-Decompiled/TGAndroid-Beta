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
public final class ds0 extends FrameLayout implements o6d, yl5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final atb c;
    public final zr0 d;
    public final p6d e;
    public final xc f;
    public final sb h;
    public final FrameLayout n;
    public final o51 r;
    public final int s;
    public k6d w;
    public final Rect x;
    public int y;

    public ds0(Context context, int i, long j, atb atbVar, zr0 zr0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = atbVar;
        this.d = zr0Var;
        this.e = new p6d(this, gl.p);
        this.s = etb.v0(etb.d6, atbVar);
        xc xcVar = new xc(context, zr0Var);
        this.f = xcVar;
        xcVar.setFillViewport(true);
        xcVar.setVerticalScrollBarEnabled(false);
        xcVar.setOverScrollMode(2);
        sb sbVar = new sb((byte) 2, context, this);
        this.h = sbVar;
        xcVar.addView(sbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(xcVar, vxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        o51 i2 = psb.i(24, atbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, vxe.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, vxe.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(ujb ujbVar, RectF rectF) {
        ujbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        k6d k6dVar = this.w;
        if (k6dVar != null) {
            b6d g = e6d.g(k6dVar);
            if (g != null) {
                g.p = null;
            }
            k6d k6dVar2 = this.w;
            b6d g2 = e6d.g(k6dVar2);
            if (g2 != null && g2.o) {
                e6d.i();
                g2.p = null;
                e6d.a.remove(g2.a);
                k6dVar2.n();
                k6dVar2.f = null;
                k6dVar2.g = null;
                k6dVar2.d = null;
                e6d.F();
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
        sb sbVar = this.h;
        int left = sbVar.getLeft();
        xc xcVar = this.f;
        canvas.translate(left - xcVar.getScrollX(), sbVar.getTop() - xcVar.getScrollY());
        this.e.c(canvas, sbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        boolean o;
        String d;
        String str;
        if (!this.G && this.w != null && this.E && this.F && getWidth() > 0 && getHeight() > 0) {
            this.G = true;
            this.w.m(getWidth());
            h();
            k6d k6dVar = this.w;
            int[] iArr = w6d.a;
            atb atbVar = this.c;
            if (atbVar != null) {
                o = atbVar.b();
            } else {
                o = etb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ix0.u(atbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = w6d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                zd4.g(e, true);
                d = w6d.d(o);
            }
            k6dVar.k(d);
            k6d k6dVar2 = this.w;
            p6d p6dVar = this.e;
            p6dVar.b(k6dVar2);
            p6dVar.q(true);
            b6d g = e6d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            e6d.u(this.w);
            sb sbVar = this.h;
            sbVar.requestLayout();
            sbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            p6d p6dVar = this.e;
            p6dVar.q(false);
            p6dVar.r();
            k6d k6dVar = this.w;
            if (k6dVar != null) {
                e6d.r(k6dVar);
            }
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    public final void h() {
        if (this.w != null && getHeight() > 0) {
            float f = gl.p;
            k6d k6dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = gl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (k6dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(k6dVar.w)) {
                    return;
                }
                k6dVar.w = format;
                k6dVar.x = true;
                gl.d3(new j6d(k6dVar, (byte) 1));
            }
        }
    }

    @Override
    public final void i() {
        this.h.invalidate();
        this.d.a();
    }

    public final void j() {
        String M0;
        zr0 zr0Var = this.d;
        cs0 cs0Var = zr0Var.a;
        TLRPC.Dialog S0 = cs0Var.getMessagesController().S0(cs0Var.a);
        if (S0 != null && S0.top_message != 0 && !zr0Var.a.e0()) {
            cs0 cs0Var2 = zr0Var.a;
            TLRPC.User X1 = cs0Var2.getMessagesController().X1(Long.valueOf(cs0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = ue6.M0(2131746425, null);
            } else {
                M0 = ue6.M0(2131752985, null);
            }
        } else {
            M0 = ue6.M0(2131744562, null);
        }
        this.r.i(M0, false, true);
    }

    @Override
    public final void k() {
        this.h.requestLayout();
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
        k6d k6dVar = this.w;
        if (k6dVar != null && this.G) {
            k6dVar.m(i);
            h();
        }
        gl.d3(new rz(this, (byte) 26));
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
        h();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        k6d k6dVar;
        ConcurrentHashMap concurrentHashMap = e6d.a;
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
            ConcurrentHashMap concurrentHashMap2 = e6d.a;
            b6d b6dVar = (b6d) concurrentHashMap2.get(sb2);
            if (b6dVar == null) {
                b6d b6dVar2 = new b6d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, b6dVar2);
                vi7 a0 = vi7.a0(b6dVar2.b);
                a0.a.c(new vyc(a0, b6dVar2, (byte) 18));
            } else {
                b6dVar.s = tL_botProfileWidget.public_data_hash;
                e6d.a(b6dVar, e6d.D(tL_botProfileWidget.chat_data), e6d.D(tL_botProfileWidget.public_data));
            }
            k6dVar = e6d.h(sb2);
        } else {
            k6dVar = null;
        }
        if (k6dVar == this.w) {
            return;
        }
        c();
        this.w = k6dVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
