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
public final class ds0 extends FrameLayout implements n6d, zl5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final ysb c;
    public final zr0 d;
    public final o6d e;
    public final xc f;
    public final sb h;
    public final FrameLayout n;
    public final o51 r;
    public final int s;
    public j6d w;
    public final Rect x;
    public int y;

    public ds0(Context context, int i, long j, ysb ysbVar, zr0 zr0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = ysbVar;
        this.d = zr0Var;
        this.e = new o6d(this, gl.p);
        this.s = ctb.v0(ctb.d6, ysbVar);
        xc xcVar = new xc(context, zr0Var);
        this.f = xcVar;
        xcVar.setFillViewport(true);
        xcVar.setVerticalScrollBarEnabled(false);
        xcVar.setOverScrollMode(2);
        sb sbVar = new sb((byte) 2, context, this);
        this.h = sbVar;
        xcVar.addView(sbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(xcVar, uxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        o51 i2 = nsb.i(24, ysbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, uxe.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, uxe.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(tjb tjbVar, RectF rectF) {
        tjbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        j6d j6dVar = this.w;
        if (j6dVar != null) {
            z5d g = d6d.g(j6dVar);
            if (g != null) {
                g.p = null;
            }
            j6d j6dVar2 = this.w;
            z5d g2 = d6d.g(j6dVar2);
            if (g2 != null && g2.o) {
                d6d.i();
                g2.p = null;
                d6d.a.remove(g2.a);
                j6dVar2.n();
                j6dVar2.f = null;
                j6dVar2.g = null;
                j6dVar2.d = null;
                d6d.F();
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
            j6d j6dVar = this.w;
            int[] iArr = v6d.a;
            ysb ysbVar = this.c;
            if (ysbVar != null) {
                o = ysbVar.b();
            } else {
                o = ctb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ix0.u(ysbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = v6d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                ae4.g(e, true);
                d = v6d.d(o);
            }
            j6dVar.k(d);
            j6d j6dVar2 = this.w;
            o6d o6dVar = this.e;
            o6dVar.b(j6dVar2);
            o6dVar.q(true);
            z5d g = d6d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            d6d.u(this.w);
            sb sbVar = this.h;
            sbVar.requestLayout();
            sbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            o6d o6dVar = this.e;
            o6dVar.q(false);
            o6dVar.r();
            j6d j6dVar = this.w;
            if (j6dVar != null) {
                d6d.r(j6dVar);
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
            j6d j6dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = gl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (j6dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(j6dVar.w)) {
                    return;
                }
                j6dVar.w = format;
                j6dVar.x = true;
                gl.d3(new i6d(j6dVar, (byte) 1));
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
                M0 = ve6.M0(2131746427, null);
            } else {
                M0 = ve6.M0(2131752985, null);
            }
        } else {
            M0 = ve6.M0(2131744564, null);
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
        j6d j6dVar = this.w;
        if (j6dVar != null && this.G) {
            j6dVar.m(i);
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
        j6d j6dVar;
        ConcurrentHashMap concurrentHashMap = d6d.a;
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
            ConcurrentHashMap concurrentHashMap2 = d6d.a;
            z5d z5dVar = (z5d) concurrentHashMap2.get(sb2);
            if (z5dVar == null) {
                z5d z5dVar2 = new z5d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, z5dVar2);
                vi7 a0 = vi7.a0(z5dVar2.b);
                a0.a.c(new xzc(a0, z5dVar2, (byte) 17));
            } else {
                z5dVar.s = tL_botProfileWidget.public_data_hash;
                d6d.a(z5dVar, d6d.D(tL_botProfileWidget.chat_data), d6d.D(tL_botProfileWidget.public_data));
            }
            j6dVar = d6d.h(sb2);
        } else {
            j6dVar = null;
        }
        if (j6dVar == this.w) {
            return;
        }
        c();
        this.w = j6dVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
