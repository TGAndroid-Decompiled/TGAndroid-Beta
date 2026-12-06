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
public final class vs0 extends FrameLayout implements j9d, hn5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final nvb c;
    public final rs0 d;
    public final k9d e;
    public final kd f;
    public final vb h;
    public final FrameLayout n;
    public final g61 r;
    public final int s;
    public f9d w;
    public final Rect x;
    public int y;

    public vs0(Context context, int i, long j, nvb nvbVar, rs0 rs0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = nvbVar;
        this.d = rs0Var;
        this.e = new k9d(this, ul.p);
        this.s = svb.w0(svb.d6, nvbVar);
        kd kdVar = new kd(context, rs0Var);
        this.f = kdVar;
        kdVar.setFillViewport(true);
        kdVar.setVerticalScrollBarEnabled(false);
        kdVar.setOverScrollMode(2);
        vb vbVar = new vb((byte) 2, context, this);
        this.h = vbVar;
        kdVar.addView(vbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(kdVar, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        g61 i2 = pvb.i(24, nvbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, n0f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, n0f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(imb imbVar, RectF rectF) {
        imbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        f9d f9dVar = this.w;
        if (f9dVar != null) {
            w8d g = z8d.g(f9dVar);
            if (g != null) {
                g.p = null;
            }
            f9d f9dVar2 = this.w;
            w8d g2 = z8d.g(f9dVar2);
            if (g2 != null && g2.o) {
                z8d.i();
                g2.p = null;
                z8d.a.remove(g2.a);
                f9dVar2.n();
                f9dVar2.f = null;
                f9dVar2.g = null;
                f9dVar2.d = null;
                z8d.F();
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
            f9d f9dVar = this.w;
            int[] iArr = q9d.a;
            nvb nvbVar = this.c;
            if (nvbVar != null) {
                o = nvbVar.b();
            } else {
                o = svb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ay0.u(nvbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = q9d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                if4.g(e, true);
                d = q9d.d(o);
            }
            f9dVar.k(d);
            f9d f9dVar2 = this.w;
            k9d k9dVar = this.e;
            k9dVar.b(f9dVar2);
            k9dVar.q(true);
            w8d g = z8d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            z8d.u(this.w);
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
        kd kdVar = this.f;
        canvas.translate(left - kdVar.getScrollX(), vbVar.getTop() - kdVar.getScrollY());
        this.e.c(canvas, vbVar.getWidth());
        canvas.restore();
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            k9d k9dVar = this.e;
            k9dVar.q(false);
            k9dVar.r();
            f9d f9dVar = this.w;
            if (f9dVar != null) {
                z8d.r(f9dVar);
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
            float f = ul.p;
            f9d f9dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = ul.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (f9dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(f9dVar.w)) {
                    return;
                }
                f9dVar.w = format;
                f9dVar.x = true;
                ul.e3(new e9d(f9dVar, (byte) 1));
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
        rs0 rs0Var = this.d;
        us0 us0Var = rs0Var.a;
        TLRPC.Dialog S0 = us0Var.getMessagesController().S0(us0Var.a);
        if (S0 != null && S0.top_message != 0 && !rs0Var.a.e0()) {
            us0 us0Var2 = rs0Var.a;
            TLRPC.User X1 = us0Var2.getMessagesController().X1(Long.valueOf(us0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = fg6.M0(2131746383, null);
            } else {
                M0 = fg6.M0(2131752986, null);
            }
        } else {
            M0 = fg6.M0(2131744514, null);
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
        f9d f9dVar = this.w;
        if (f9dVar != null && this.G) {
            f9dVar.m(i);
            h();
        }
        ul.e3(new k00(this, (byte) 26));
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
        f9d f9dVar;
        ConcurrentHashMap concurrentHashMap = z8d.a;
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
            ConcurrentHashMap concurrentHashMap2 = z8d.a;
            w8d w8dVar = (w8d) concurrentHashMap2.get(sb2);
            if (w8dVar == null) {
                w8d w8dVar2 = new w8d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, w8dVar2);
                gk7 a0 = gk7.a0(w8dVar2.b);
                a0.a.b(new pxc(a0, w8dVar2, (byte) 29));
            } else {
                w8dVar.s = tL_botProfileWidget.public_data_hash;
                z8d.a(w8dVar, z8d.D(tL_botProfileWidget.chat_data), z8d.D(tL_botProfileWidget.public_data));
            }
            f9dVar = z8d.h(sb2);
        } else {
            f9dVar = null;
        }
        if (f9dVar == this.w) {
            return;
        }
        c();
        this.w = f9dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
