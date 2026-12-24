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
public final class ou0 extends FrameLayout implements apd, jv5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final h8c c;
    public final ku0 d;
    public final bpd e;
    public final le f;
    public final wb h;
    public final FrameLayout n;
    public final f81 r;
    public final int s;
    public wod w;
    public final Rect x;
    public int y;

    public ou0(Context context, int i, long j, h8c h8cVar, ku0 ku0Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = h8cVar;
        this.d = ku0Var;
        this.e = new bpd(this, cn.p);
        this.s = l8c.u0(l8c.X5, h8cVar);
        le leVar = new le(context, ku0Var);
        this.f = leVar;
        leVar.setFillViewport(true);
        leVar.setVerticalScrollBarEnabled(false);
        leVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        leVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(leVar, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        f81 g = xyb.g(24, h8cVar, context, true);
        this.r = g;
        g.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(g, mgf.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, mgf.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        wod wodVar = this.w;
        if (wodVar != null) {
            lod g = ood.g(wodVar);
            if (g != null) {
                g.p = null;
            }
            wod wodVar2 = this.w;
            lod g2 = ood.g(wodVar2);
            if (g2 != null && g2.o) {
                ood.i();
                g2.p = null;
                ood.a.remove(g2.a);
                wodVar2.n();
                wodVar2.f = null;
                wodVar2.g = null;
                wodVar2.d = null;
                ood.E();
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
        le leVar = this.f;
        canvas.translate(left - leVar.getScrollX(), wbVar.getTop() - leVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        boolean o;
        String d;
        String str;
        if (!this.J && this.w != null && this.H && this.I && getWidth() > 0 && getHeight() > 0) {
            this.J = true;
            this.w.m(getWidth());
            i();
            wod wodVar = this.w;
            int[] iArr = hpd.a;
            h8c h8cVar = this.c;
            if (h8cVar != null) {
                o = h8cVar.a();
            } else {
                o = l8c.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = sz0.u(h8cVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = hpd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                tk4.g(e, true);
                d = hpd.d(o);
            }
            wodVar.k(d);
            wod wodVar2 = this.w;
            bpd bpdVar = this.e;
            bpdVar.b(wodVar2);
            bpdVar.q(true);
            lod g = ood.g(this.w);
            if (g != null) {
                g.p = this;
            }
            ood.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            bpd bpdVar = this.e;
            bpdVar.q(false);
            bpdVar.r();
            wod wodVar = this.w;
            if (wodVar != null) {
                ood.r(wodVar);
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
            float f = cn.p;
            wod wodVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = cn.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (wodVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(wodVar.w)) {
                    return;
                }
                wodVar.w = format;
                wodVar.x = true;
                cn.g3(new vod(wodVar, (byte) 1));
            }
        }
    }

    public final void j() {
        String M0;
        ku0 ku0Var = this.d;
        nu0 nu0Var = ku0Var.a;
        TLRPC.Dialog T0 = nu0Var.getMessagesController().T0(nu0Var.a);
        if (T0 != null && T0.top_message != 0 && !ku0Var.a.l0()) {
            nu0 nu0Var2 = ku0Var.a;
            TLRPC.User a2 = nu0Var2.getMessagesController().a2(Long.valueOf(nu0Var2.a));
            if (a2 != null && a2.bot_has_main_app) {
                M0 = xo6.M0(2131746269, null);
            } else {
                M0 = xo6.M0(2131752955, null);
            }
        } else {
            M0 = xo6.M0(2131744365, null);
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
        this.H = true;
        f();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        g();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        wod wodVar = this.w;
        if (wodVar != null && this.J) {
            wodVar.m(i);
            i();
        }
        cn.g3(new h00(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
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
        wod wodVar;
        ConcurrentHashMap concurrentHashMap = ood.a;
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
            ConcurrentHashMap concurrentHashMap2 = ood.a;
            lod lodVar = (lod) concurrentHashMap2.get(sb2);
            if (lodVar == null) {
                lod lodVar2 = new lod(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, lodVar2);
                et7 a0 = et7.a0(lodVar2.b);
                a0.a.b(new ykd(a0, lodVar2, (byte) 11));
            } else {
                lodVar.s = tL_botProfileWidget.public_data_hash;
                ood.a(lodVar, ood.C(tL_botProfileWidget.chat_data), ood.C(tL_botProfileWidget.public_data));
            }
            wodVar = ood.h(sb2);
        } else {
            wodVar = null;
        }
        if (wodVar == this.w) {
            return;
        }
        c();
        this.w = wodVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
