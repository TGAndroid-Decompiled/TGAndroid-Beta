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
public final class at0 extends FrameLayout implements u9d, ko5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final ewb c;
    public final ws0 d;
    public final v9d e;
    public final id f;
    public final vb h;
    public final FrameLayout n;
    public final l61 r;
    public final int s;
    public q9d w;
    public final Rect x;
    public int y;

    public at0(Context context, int i, long j, ewb ewbVar, ws0 ws0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = ewbVar;
        this.d = ws0Var;
        this.e = new v9d(this, am.p);
        this.s = jwb.w0(jwb.d6, ewbVar);
        id idVar = new id(context, ws0Var);
        this.f = idVar;
        idVar.setFillViewport(true);
        idVar.setVerticalScrollBarEnabled(false);
        idVar.setOverScrollMode(2);
        vb vbVar = new vb((byte) 2, context, this);
        this.h = vbVar;
        idVar.addView(vbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(idVar, b1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        l61 i2 = gwb.i(24, ewbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, b1f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, b1f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(anb anbVar, RectF rectF) {
        anbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        q9d q9dVar = this.w;
        if (q9dVar != null) {
            g9d g = j9d.g(q9dVar);
            if (g != null) {
                g.p = null;
            }
            q9d q9dVar2 = this.w;
            g9d g2 = j9d.g(q9dVar2);
            if (g2 != null && g2.o) {
                j9d.i();
                g2.p = null;
                j9d.a.remove(g2.a);
                q9dVar2.n();
                q9dVar2.f = null;
                q9dVar2.g = null;
                q9dVar2.d = null;
                j9d.F();
            }
            this.w = null;
        }
        this.e.r();
    }

    public final void e() {
        boolean o;
        String d;
        String str;
        if (!this.G && this.w != null && this.E && this.F && getWidth() > 0 && getHeight() > 0) {
            this.G = true;
            this.w.m(getWidth());
            h();
            q9d q9dVar = this.w;
            int[] iArr = bad.a;
            ewb ewbVar = this.c;
            if (ewbVar != null) {
                o = ewbVar.b();
            } else {
                o = jwb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = fy0.u(ewbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = bad.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                lf4.g(e, true);
                d = bad.d(o);
            }
            q9dVar.k(d);
            q9d q9dVar2 = this.w;
            v9d v9dVar = this.e;
            v9dVar.b(q9dVar2);
            v9dVar.q(true);
            g9d g = j9d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            j9d.u(this.w);
            vb vbVar = this.h;
            vbVar.requestLayout();
            vbVar.invalidate();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        vb vbVar = this.h;
        int left = vbVar.getLeft();
        id idVar = this.f;
        canvas.translate(left - idVar.getScrollX(), vbVar.getTop() - idVar.getScrollY());
        this.e.c(canvas, vbVar.getWidth());
        canvas.restore();
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            v9d v9dVar = this.e;
            v9dVar.q(false);
            v9dVar.r();
            q9d q9dVar = this.w;
            if (q9dVar != null) {
                j9d.r(q9dVar);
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
            float f = am.p;
            q9d q9dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = am.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (q9dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(q9dVar.w)) {
                    return;
                }
                q9dVar.w = format;
                q9dVar.x = true;
                am.f3(new p9d(q9dVar, (byte) 1));
            }
        }
    }

    @Override
    public final void i() {
        this.h.invalidate();
        this.d.a();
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
                M0 = jh6.M0(2131746366, null);
            } else {
                M0 = jh6.M0(2131752987, null);
            }
        } else {
            M0 = jh6.M0(2131744491, null);
        }
        this.r.i(M0, false, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = true;
        e();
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
        q9d q9dVar = this.w;
        if (q9dVar != null && this.G) {
            q9dVar.m(i);
            h();
        }
        am.f3(new tz(this, (byte) 27));
    }

    public void setActive(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            e();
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
        q9d q9dVar;
        ConcurrentHashMap concurrentHashMap = j9d.a;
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
            ConcurrentHashMap concurrentHashMap2 = j9d.a;
            g9d g9dVar = (g9d) concurrentHashMap2.get(sb2);
            if (g9dVar == null) {
                g9d g9dVar2 = new g9d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, g9dVar2);
                zk7 a0 = zk7.a0(g9dVar2.b);
                a0.a.b(new m6d(a0, g9dVar2, (byte) 9));
            } else {
                g9dVar.s = tL_botProfileWidget.public_data_hash;
                j9d.a(g9dVar, j9d.D(tL_botProfileWidget.chat_data), j9d.D(tL_botProfileWidget.public_data));
            }
            q9dVar = j9d.h(sb2);
        } else {
            q9dVar = null;
        }
        if (q9dVar == this.w) {
            return;
        }
        c();
        this.w = q9dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
