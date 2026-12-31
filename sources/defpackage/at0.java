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
public final class at0 extends FrameLayout implements aag, hm5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final wue c;
    public final tm6 d;
    public final bag e;
    public final je f;
    public final wb h;
    public final FrameLayout n;
    public final k61 r;
    public final int s;
    public w9g w;
    public final Rect x;
    public int y;

    public at0(Context context, int i, long j, wue wueVar, tm6 tm6Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = wueVar;
        this.d = tm6Var;
        this.e = new bag(this, pm.p);
        this.s = ave.u0(ave.X5, wueVar);
        je jeVar = new je(context, tm6Var);
        this.f = jeVar;
        jeVar.setFillViewport(true);
        jeVar.setVerticalScrollBarEnabled(false);
        jeVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 3, context, this);
        this.h = wbVar;
        jeVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jeVar, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        k61 i2 = loa.i(24, wueVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(i2, g2i.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, g2i.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        thbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public final void d() {
        this.h.invalidate();
        this.d.C();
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
        je jeVar = this.f;
        canvas.translate(left - jeVar.getScrollX(), wbVar.getTop() - jeVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        h();
        w9g w9gVar = this.w;
        if (w9gVar != null) {
            n9g g = q9g.g(w9gVar);
            if (g != null) {
                g.p = null;
            }
            w9g w9gVar2 = this.w;
            n9g g2 = q9g.g(w9gVar2);
            if (g2 != null && g2.o) {
                q9g.i();
                g2.p = null;
                q9g.a.remove(g2.a);
                w9gVar2.n();
                w9gVar2.f = null;
                w9gVar2.g = null;
                w9gVar2.d = null;
                q9g.E();
            }
            this.w = null;
        }
        this.e.r();
    }

    public final void g() {
        boolean o;
        String d;
        String str;
        if (!this.J && this.w != null && this.H && this.I && getWidth() > 0 && getHeight() > 0) {
            this.J = true;
            this.w.m(getWidth());
            i();
            w9g w9gVar = this.w;
            int[] iArr = hag.a;
            wue wueVar = this.c;
            if (wueVar != null) {
                o = wueVar.a();
            } else {
                o = ave.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = cy0.u(wueVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = hag.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                qe4.g(e, true);
                d = hag.d(o);
            }
            w9gVar.k(d);
            w9g w9gVar2 = this.w;
            bag bagVar = this.e;
            bagVar.b(w9gVar2);
            bagVar.q(true);
            n9g g = q9g.g(this.w);
            if (g != null) {
                g.p = this;
            }
            q9g.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    public final void h() {
        if (this.J) {
            this.J = false;
            bag bagVar = this.e;
            bagVar.q(false);
            bagVar.r();
            w9g w9gVar = this.w;
            if (w9gVar != null) {
                q9g.r(w9gVar);
            }
        }
    }

    public final void i() {
        if (this.w != null && getHeight() > 0) {
            float f = pm.p;
            w9g w9gVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = pm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (w9gVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(w9gVar.w)) {
                    return;
                }
                w9gVar.w = format;
                w9gVar.x = true;
                pm.h3(new v9g(w9gVar, (byte) 1));
            }
        }
    }

    public final void j() {
        String M0;
        tm6 tm6Var = this.d;
        zs0 zs0Var = (zs0) tm6Var.b;
        zs0 zs0Var2 = (zs0) tm6Var.b;
        qub U0 = zs0Var.getMessagesController().U0(zs0Var.a);
        if (U0 != null && U0.top_message != 0 && !zs0Var2.l0()) {
            s8d b2 = zs0Var2.getMessagesController().b2(Long.valueOf(zs0Var2.a));
            if (b2 != null && b2.bot_has_main_app) {
                M0 = rf6.M0(2131746239, null);
            } else {
                M0 = rf6.M0(2131752955, null);
            }
        } else {
            M0 = rf6.M0(2131744333, null);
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
        g();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        h();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w9g w9gVar = this.w;
        if (w9gVar != null && this.J) {
            w9gVar.m(i);
            i();
        }
        pm.h3(new mz(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        if (z) {
            g();
        } else {
            h();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        i();
    }

    public void setWidget(xmb xmbVar) {
        w9g w9gVar;
        ConcurrentHashMap concurrentHashMap = q9g.a;
        if (xmbVar != null && xmbVar.payload != null) {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(xmbVar.payload));
            sb.append("/");
            sb.append(xmbVar.can_query ? 1 : 0);
            sb.append(xmbVar.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = q9g.a;
            n9g n9gVar = (n9g) concurrentHashMap2.get(sb2);
            if (n9gVar == null) {
                n9g n9gVar2 = new n9g(sb2, i, j, xmbVar);
                concurrentHashMap2.put(sb2, n9gVar2);
                wi7 c0 = wi7.c0(n9gVar2.b);
                c0.a.b(new d5g(c0, n9gVar2, (byte) 15));
            } else {
                n9gVar.s = xmbVar.public_data_hash;
                q9g.a(n9gVar, q9g.C(xmbVar.chat_data), q9g.C(xmbVar.public_data));
            }
            w9gVar = q9g.h(sb2);
        } else {
            w9gVar = null;
        }
        if (w9gVar == this.w) {
            return;
        }
        f();
        this.w = w9gVar;
        g();
    }

    @Override
    public final void c() {
    }

    @Override
    public void setCursor(String str) {
    }
}
