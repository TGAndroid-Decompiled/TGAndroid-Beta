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
public final class ot0 extends FrameLayout implements lmd, cu5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final f6c c;
    public final kt0 d;
    public final mmd e;
    public final kd f;
    public final wb h;
    public final FrameLayout n;
    public final f71 r;
    public final int s;
    public hmd w;
    public final Rect x;
    public int y;

    public ot0(Context context, int i, long j, f6c f6cVar, kt0 kt0Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = f6cVar;
        this.d = kt0Var;
        this.e = new mmd(this, cm.p);
        this.s = j6c.u0(j6c.X5, f6cVar);
        kd kdVar = new kd(context, kt0Var);
        this.f = kdVar;
        kdVar.setFillViewport(true);
        kdVar.setVerticalScrollBarEnabled(false);
        kdVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        kdVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(kdVar, zdf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        f71 f = cyb.f(24, f6cVar, context, true);
        this.r = f;
        f.setOnClickListener(new j1(this, (byte) 23));
        frameLayout.addView(f, zdf.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, zdf.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        hmd hmdVar = this.w;
        if (hmdVar != null) {
            xld g = amd.g(hmdVar);
            if (g != null) {
                g.p = null;
            }
            hmd hmdVar2 = this.w;
            xld g2 = amd.g(hmdVar2);
            if (g2 != null && g2.o) {
                amd.i();
                g2.p = null;
                amd.a.remove(g2.a);
                hmdVar2.n();
                hmdVar2.f = null;
                hmdVar2.g = null;
                hmdVar2.d = null;
                amd.F();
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
        kd kdVar = this.f;
        canvas.translate(left - kdVar.getScrollX(), wbVar.getTop() - kdVar.getScrollY());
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
            hmd hmdVar = this.w;
            int[] iArr = smd.a;
            f6c f6cVar = this.c;
            if (f6cVar != null) {
                o = f6cVar.a();
            } else {
                o = j6c.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ty0.u(f6cVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = smd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                pj4.g(e, true);
                d = smd.d(o);
            }
            hmdVar.k(d);
            hmd hmdVar2 = this.w;
            mmd mmdVar = this.e;
            mmdVar.b(hmdVar2);
            mmdVar.q(true);
            xld g = amd.g(this.w);
            if (g != null) {
                g.p = this;
            }
            amd.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            mmd mmdVar = this.e;
            mmdVar.q(false);
            mmdVar.r();
            hmd hmdVar = this.w;
            if (hmdVar != null) {
                amd.r(hmdVar);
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
            float f = cm.p;
            hmd hmdVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = cm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (hmdVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(hmdVar.w)) {
                    return;
                }
                hmdVar.w = format;
                hmdVar.x = true;
                cm.f3(new gmd(hmdVar, (byte) 1));
            }
        }
    }

    @Override
    public final void j() {
        this.h.requestLayout();
    }

    public final void k() {
        String M0;
        kt0 kt0Var = this.d;
        nt0 nt0Var = kt0Var.a;
        TLRPC.Dialog S0 = nt0Var.getMessagesController().S0(nt0Var.a);
        if (S0 != null && S0.top_message != 0 && !kt0Var.a.l0()) {
            nt0 nt0Var2 = kt0Var.a;
            TLRPC.User X1 = nt0Var2.getMessagesController().X1(Long.valueOf(nt0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = on6.M0(2131746314, null);
            } else {
                M0 = on6.M0(2131752987, null);
            }
        } else {
            M0 = on6.M0(2131744439, null);
        }
        this.r.i(M0, false, true);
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
        hmd hmdVar = this.w;
        if (hmdVar != null && this.J) {
            hmdVar.m(i);
            i();
        }
        cm.f3(new a00(this, (byte) 26));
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
        hmd hmdVar;
        ConcurrentHashMap concurrentHashMap = amd.a;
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
            ConcurrentHashMap concurrentHashMap2 = amd.a;
            xld xldVar = (xld) concurrentHashMap2.get(sb2);
            if (xldVar == null) {
                xld xldVar2 = new xld(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, xldVar2);
                sr7 a0 = sr7.a0(xldVar2.b);
                a0.a.b(new uld(a0, xldVar2, (byte) 1));
            } else {
                xldVar.s = tL_botProfileWidget.public_data_hash;
                amd.a(xldVar, amd.D(tL_botProfileWidget.chat_data), amd.D(tL_botProfileWidget.public_data));
            }
            hmdVar = amd.h(sb2);
        } else {
            hmdVar = null;
        }
        if (hmdVar == this.w) {
            return;
        }
        c();
        this.w = hmdVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
