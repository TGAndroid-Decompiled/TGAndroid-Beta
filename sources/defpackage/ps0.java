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
public final class ps0 extends FrameLayout implements m7d, sm5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final rtb c;
    public final ls0 d;
    public final n7d e;
    public final fd f;
    public final tb h;
    public final FrameLayout n;
    public final a61 r;
    public final int s;
    public i7d w;
    public final Rect x;
    public int y;

    public ps0(Context context, int i, long j, rtb rtbVar, ls0 ls0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = rtbVar;
        this.d = ls0Var;
        this.e = new n7d(this, ol.p);
        this.s = wtb.v0(wtb.d6, rtbVar);
        fd fdVar = new fd(context, ls0Var);
        this.f = fdVar;
        fdVar.setFillViewport(true);
        fdVar.setVerticalScrollBarEnabled(false);
        fdVar.setOverScrollMode(2);
        tb tbVar = new tb((byte) 2, context, this);
        this.h = tbVar;
        fdVar.addView(tbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(fdVar, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        a61 i2 = ttb.i(24, rtbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, sye.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, sye.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(mkb mkbVar, RectF rectF) {
        mkbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        i7d i7dVar = this.w;
        if (i7dVar != null) {
            x6d g = b7d.g(i7dVar);
            if (g != null) {
                g.p = null;
            }
            i7d i7dVar2 = this.w;
            x6d g2 = b7d.g(i7dVar2);
            if (g2 != null && g2.o) {
                b7d.i();
                g2.p = null;
                b7d.a.remove(g2.a);
                i7dVar2.n();
                i7dVar2.f = null;
                i7dVar2.g = null;
                i7dVar2.d = null;
                b7d.F();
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
        tb tbVar = this.h;
        int left = tbVar.getLeft();
        fd fdVar = this.f;
        canvas.translate(left - fdVar.getScrollX(), tbVar.getTop() - fdVar.getScrollY());
        this.e.c(canvas, tbVar.getWidth());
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
            i7d i7dVar = this.w;
            int[] iArr = u7d.a;
            rtb rtbVar = this.c;
            if (rtbVar != null) {
                o = rtbVar.b();
            } else {
                o = wtb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ux0.u(rtbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = u7d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                ue4.g(e, true);
                d = u7d.d(o);
            }
            i7dVar.k(d);
            i7d i7dVar2 = this.w;
            n7d n7dVar = this.e;
            n7dVar.b(i7dVar2);
            n7dVar.q(true);
            x6d g = b7d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            b7d.u(this.w);
            tb tbVar = this.h;
            tbVar.requestLayout();
            tbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            n7d n7dVar = this.e;
            n7dVar.q(false);
            n7dVar.r();
            i7d i7dVar = this.w;
            if (i7dVar != null) {
                b7d.r(i7dVar);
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
            float f = ol.p;
            i7d i7dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = ol.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (i7dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(i7dVar.w)) {
                    return;
                }
                i7dVar.w = format;
                i7dVar.x = true;
                ol.d3(new h7d(i7dVar, (byte) 1));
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
        ls0 ls0Var = this.d;
        os0 os0Var = ls0Var.a;
        TLRPC.Dialog S0 = os0Var.getMessagesController().S0(os0Var.a);
        if (S0 != null && S0.top_message != 0 && !ls0Var.a.e0()) {
            os0 os0Var2 = ls0Var.a;
            TLRPC.User X1 = os0Var2.getMessagesController().X1(Long.valueOf(os0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = of6.M0(2131746422, null);
            } else {
                M0 = of6.M0(2131752985, null);
            }
        } else {
            M0 = of6.M0(2131744558, null);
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
        i7d i7dVar = this.w;
        if (i7dVar != null && this.G) {
            i7dVar.m(i);
            h();
        }
        ol.d3(new e00(this, (byte) 26));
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
        i7d i7dVar;
        ConcurrentHashMap concurrentHashMap = b7d.a;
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
            ConcurrentHashMap concurrentHashMap2 = b7d.a;
            x6d x6dVar = (x6d) concurrentHashMap2.get(sb2);
            if (x6dVar == null) {
                x6d x6dVar2 = new x6d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, x6dVar2);
                oj7 a0 = oj7.a0(x6dVar2.b);
                a0.a.c(new pzc(a0, x6dVar2, (byte) 18));
            } else {
                x6dVar.s = tL_botProfileWidget.public_data_hash;
                b7d.a(x6dVar, b7d.D(tL_botProfileWidget.chat_data), b7d.D(tL_botProfileWidget.public_data));
            }
            i7dVar = b7d.h(sb2);
        } else {
            i7dVar = null;
        }
        if (i7dVar == this.w) {
            return;
        }
        c();
        this.w = i7dVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
