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
public final class sr0 extends FrameLayout implements j5d, bl5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final trb c;
    public final or0 d;
    public final k5d e;
    public final yc f;
    public final tb h;
    public final FrameLayout n;
    public final d51 r;
    public final int s;
    public f5d w;
    public final Rect x;
    public int y;

    public sr0(Context context, int i, long j, trb trbVar, or0 or0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = trbVar;
        this.d = or0Var;
        this.e = new k5d(this, hl.p);
        this.s = xrb.v0(xrb.d6, trbVar);
        yc ycVar = new yc(context, or0Var);
        this.f = ycVar;
        ycVar.setFillViewport(true);
        ycVar.setVerticalScrollBarEnabled(false);
        ycVar.setOverScrollMode(2);
        tb tbVar = new tb((byte) 2, context, this);
        this.h = tbVar;
        ycVar.addView(tbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(ycVar, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        d51 i2 = irb.i(24, trbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, rwe.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, rwe.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        oibVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        f5d f5dVar = this.w;
        if (f5dVar != null) {
            w4d g = z4d.g(f5dVar);
            if (g != null) {
                g.p = null;
            }
            f5d f5dVar2 = this.w;
            w4d g2 = z4d.g(f5dVar2);
            if (g2 != null && g2.o) {
                z4d.i();
                g2.p = null;
                z4d.a.remove(g2.a);
                f5dVar2.n();
                f5dVar2.f = null;
                f5dVar2.g = null;
                f5dVar2.d = null;
                z4d.F();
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
            f5d f5dVar = this.w;
            int[] iArr = r5d.a;
            trb trbVar = this.c;
            if (trbVar != null) {
                o = trbVar.a();
            } else {
                o = xrb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = xw0.u(trbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = r5d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                ed4.g(e, true);
                d = r5d.d(o);
            }
            f5dVar.k(d);
            f5d f5dVar2 = this.w;
            k5d k5dVar = this.e;
            k5dVar.b(f5dVar2);
            k5dVar.q(true);
            w4d g = z4d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            z4d.u(this.w);
            tb tbVar = this.h;
            tbVar.requestLayout();
            tbVar.invalidate();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        tb tbVar = this.h;
        int left = tbVar.getLeft();
        yc ycVar = this.f;
        canvas.translate(left - ycVar.getScrollX(), tbVar.getTop() - ycVar.getScrollY());
        this.e.c(canvas, tbVar.getWidth());
        canvas.restore();
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            k5d k5dVar = this.e;
            k5dVar.q(false);
            k5dVar.r();
            f5d f5dVar = this.w;
            if (f5dVar != null) {
                z4d.r(f5dVar);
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
            float f = hl.p;
            f5d f5dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = hl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (f5dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(f5dVar.w)) {
                    return;
                }
                f5dVar.w = format;
                f5dVar.x = true;
                hl.d3(new e5d(f5dVar, (byte) 1));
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
        or0 or0Var = this.d;
        rr0 rr0Var = or0Var.a;
        TLRPC.Dialog S0 = rr0Var.getMessagesController().S0(rr0Var.a);
        if (S0 != null && S0.top_message != 0 && !or0Var.a.d0()) {
            rr0 rr0Var2 = or0Var.a;
            TLRPC.User X1 = rr0Var2.getMessagesController().X1(Long.valueOf(rr0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = xd6.M0(2131746427, null);
            } else {
                M0 = xd6.M0(2131752985, null);
            }
        } else {
            M0 = xd6.M0(2131744564, null);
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
        f5d f5dVar = this.w;
        if (f5dVar != null && this.G) {
            f5dVar.m(i);
            h();
        }
        hl.d3(new oz(this, (byte) 24));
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
        f5d f5dVar;
        ConcurrentHashMap concurrentHashMap = z4d.a;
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
            ConcurrentHashMap concurrentHashMap2 = z4d.a;
            w4d w4dVar = (w4d) concurrentHashMap2.get(sb2);
            if (w4dVar == null) {
                w4d w4dVar2 = new w4d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, w4dVar2);
                uh7 a0 = uh7.a0(w4dVar2.b);
                a0.a.c(new uyc(a0, w4dVar2, (byte) 17));
            } else {
                w4dVar.s = tL_botProfileWidget.public_data_hash;
                z4d.a(w4dVar, z4d.D(tL_botProfileWidget.chat_data), z4d.D(tL_botProfileWidget.public_data));
            }
            f5dVar = z4d.h(sb2);
        } else {
            f5dVar = null;
        }
        if (f5dVar == this.w) {
            return;
        }
        c();
        this.w = f5dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
