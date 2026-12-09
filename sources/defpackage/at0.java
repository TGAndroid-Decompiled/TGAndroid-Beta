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
public final class at0 extends FrameLayout implements cad, lo5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final iwb c;
    public final ws0 d;
    public final dad e;
    public final jd f;
    public final wb h;
    public final FrameLayout n;
    public final l61 r;
    public final int s;
    public y9d w;
    public final Rect x;
    public int y;

    public at0(Context context, int i, long j, iwb iwbVar, ws0 ws0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = iwbVar;
        this.d = ws0Var;
        this.e = new dad(this, bm.p);
        this.s = nwb.w0(nwb.d6, iwbVar);
        jd jdVar = new jd(context, ws0Var);
        this.f = jdVar;
        jdVar.setFillViewport(true);
        jdVar.setVerticalScrollBarEnabled(false);
        jdVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        jdVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jdVar, k1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        l61 i2 = kwb.i(24, iwbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, k1f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, k1f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(enb enbVar, RectF rectF) {
        enbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        y9d y9dVar = this.w;
        if (y9dVar != null) {
            p9d g = s9d.g(y9dVar);
            if (g != null) {
                g.p = null;
            }
            y9d y9dVar2 = this.w;
            p9d g2 = s9d.g(y9dVar2);
            if (g2 != null && g2.o) {
                s9d.i();
                g2.p = null;
                s9d.a.remove(g2.a);
                y9dVar2.n();
                y9dVar2.f = null;
                y9dVar2.g = null;
                y9dVar2.d = null;
                s9d.F();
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
            y9d y9dVar = this.w;
            int[] iArr = jad.a;
            iwb iwbVar = this.c;
            if (iwbVar != null) {
                o = iwbVar.b();
            } else {
                o = nwb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = fy0.u(iwbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = jad.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                mf4.g(e, true);
                d = jad.d(o);
            }
            y9dVar.k(d);
            y9d y9dVar2 = this.w;
            dad dadVar = this.e;
            dadVar.b(y9dVar2);
            dadVar.q(true);
            p9d g = s9d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            s9d.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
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

    public final void g() {
        if (this.G) {
            this.G = false;
            dad dadVar = this.e;
            dadVar.q(false);
            dadVar.r();
            y9d y9dVar = this.w;
            if (y9dVar != null) {
                s9d.r(y9dVar);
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
            float f = bm.p;
            y9d y9dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = bm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (y9dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(y9dVar.w)) {
                    return;
                }
                y9dVar.w = format;
                y9dVar.x = true;
                bm.f3(new x9d(y9dVar, (byte) 1));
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
        if (S0 != null && S0.top_message != 0 && !ws0Var.a.e0()) {
            zs0 zs0Var2 = ws0Var.a;
            TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = kh6.M0(2131746374, null);
            } else {
                M0 = kh6.M0(2131752986, null);
            }
        } else {
            M0 = kh6.M0(2131744505, null);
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
        y9d y9dVar = this.w;
        if (y9dVar != null && this.G) {
            y9dVar.m(i);
            h();
        }
        bm.f3(new bz(this, (byte) 28));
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
        y9d y9dVar;
        ConcurrentHashMap concurrentHashMap = s9d.a;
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
            ConcurrentHashMap concurrentHashMap2 = s9d.a;
            p9d p9dVar = (p9d) concurrentHashMap2.get(sb2);
            if (p9dVar == null) {
                p9d p9dVar2 = new p9d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, p9dVar2);
                ml7 a0 = ml7.a0(p9dVar2.b);
                a0.a.b(new w6d(a0, p9dVar2, (byte) 9));
            } else {
                p9dVar.s = tL_botProfileWidget.public_data_hash;
                s9d.a(p9dVar, s9d.D(tL_botProfileWidget.chat_data), s9d.D(tL_botProfileWidget.public_data));
            }
            y9dVar = s9d.h(sb2);
        } else {
            y9dVar = null;
        }
        if (y9dVar == this.w) {
            return;
        }
        c();
        this.w = y9dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
