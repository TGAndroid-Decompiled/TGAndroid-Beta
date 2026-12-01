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
public final class ds0 extends FrameLayout implements k6d, yl5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final vsb c;
    public final zr0 d;
    public final l6d e;
    public final xc f;
    public final sb h;
    public final FrameLayout n;
    public final o51 r;
    public final int s;
    public g6d w;
    public final Rect x;
    public int y;

    public ds0(Context context, int i, long j, vsb vsbVar, zr0 zr0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = vsbVar;
        this.d = zr0Var;
        this.e = new l6d(this, gl.p);
        this.s = zsb.v0(zsb.d6, vsbVar);
        xc xcVar = new xc(context, zr0Var);
        this.f = xcVar;
        xcVar.setFillViewport(true);
        xcVar.setVerticalScrollBarEnabled(false);
        xcVar.setOverScrollMode(2);
        sb sbVar = new sb((byte) 2, context, this);
        this.h = sbVar;
        xcVar.addView(sbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(xcVar, rxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        o51 i2 = ksb.i(24, vsbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, rxe.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, rxe.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(qjb qjbVar, RectF rectF) {
        qjbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        g6d g6dVar = this.w;
        if (g6dVar != null) {
            x5d g = a6d.g(g6dVar);
            if (g != null) {
                g.p = null;
            }
            g6d g6dVar2 = this.w;
            x5d g2 = a6d.g(g6dVar2);
            if (g2 != null && g2.o) {
                a6d.i();
                g2.p = null;
                a6d.a.remove(g2.a);
                g6dVar2.n();
                g6dVar2.f = null;
                g6dVar2.g = null;
                g6dVar2.d = null;
                a6d.F();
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
            g6d g6dVar = this.w;
            int[] iArr = s6d.a;
            vsb vsbVar = this.c;
            if (vsbVar != null) {
                o = vsbVar.b();
            } else {
                o = zsb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ix0.u(vsbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = s6d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                zd4.g(e, true);
                d = s6d.d(o);
            }
            g6dVar.k(d);
            g6d g6dVar2 = this.w;
            l6d l6dVar = this.e;
            l6dVar.b(g6dVar2);
            l6dVar.q(true);
            x5d g = a6d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            a6d.u(this.w);
            sb sbVar = this.h;
            sbVar.requestLayout();
            sbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            l6d l6dVar = this.e;
            l6dVar.q(false);
            l6dVar.r();
            g6d g6dVar = this.w;
            if (g6dVar != null) {
                a6d.r(g6dVar);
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
            g6d g6dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = gl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (g6dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(g6dVar.w)) {
                    return;
                }
                g6dVar.w = format;
                g6dVar.x = true;
                gl.d3(new f6d(g6dVar, (byte) 1));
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
        if (S0 != null && S0.top_message != 0 && !zr0Var.a.d0()) {
            cs0 cs0Var2 = zr0Var.a;
            TLRPC.User X1 = cs0Var2.getMessagesController().X1(Long.valueOf(cs0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = ue6.M0(2131746427, null);
            } else {
                M0 = ue6.M0(2131752985, null);
            }
        } else {
            M0 = ue6.M0(2131744564, null);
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
        g6d g6dVar = this.w;
        if (g6dVar != null && this.G) {
            g6dVar.m(i);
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
        g6d g6dVar;
        ConcurrentHashMap concurrentHashMap = a6d.a;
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
            ConcurrentHashMap concurrentHashMap2 = a6d.a;
            x5d x5dVar = (x5d) concurrentHashMap2.get(sb2);
            if (x5dVar == null) {
                x5d x5dVar2 = new x5d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, x5dVar2);
                ui7 a0 = ui7.a0(x5dVar2.b);
                a0.a.c(new uzc(a0, x5dVar2, (byte) 17));
            } else {
                x5dVar.s = tL_botProfileWidget.public_data_hash;
                a6d.a(x5dVar, a6d.D(tL_botProfileWidget.chat_data), a6d.D(tL_botProfileWidget.public_data));
            }
            g6dVar = a6d.h(sb2);
        } else {
            g6dVar = null;
        }
        if (g6dVar == this.w) {
            return;
        }
        c();
        this.w = g6dVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
