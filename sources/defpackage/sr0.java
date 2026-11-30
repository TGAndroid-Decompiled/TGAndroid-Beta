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
public final class sr0 extends FrameLayout implements r3d, xj5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final kqb c;
    public final or0 d;
    public final s3d e;
    public final xc f;
    public final sb h;
    public final FrameLayout n;
    public final d51 r;
    public final int s;
    public n3d w;
    public final Rect x;
    public int y;

    public sr0(Context context, int i, long j, kqb kqbVar, or0 or0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = kqbVar;
        this.d = or0Var;
        this.e = new s3d(this, gl.p);
        this.s = pqb.v0(pqb.d6, kqbVar);
        xc xcVar = new xc(context, or0Var);
        this.f = xcVar;
        xcVar.setFillViewport(true);
        xcVar.setVerticalScrollBarEnabled(false);
        xcVar.setOverScrollMode(2);
        sb sbVar = new sb((byte) 2, context, this);
        this.h = sbVar;
        xcVar.addView(sbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(xcVar, que.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        d51 i2 = mqb.i(24, kqbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, que.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, que.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(hhb hhbVar, RectF rectF) {
        hhbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        i();
        n3d n3dVar = this.w;
        if (n3dVar != null) {
            e3d g = h3d.g(n3dVar);
            if (g != null) {
                g.p = null;
            }
            n3d n3dVar2 = this.w;
            e3d g2 = h3d.g(n3dVar2);
            if (g2 != null && g2.o) {
                h3d.i();
                g2.p = null;
                h3d.a.remove(g2.a);
                n3dVar2.n();
                n3dVar2.f = null;
                n3dVar2.g = null;
                n3dVar2.d = null;
                h3d.F();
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
            j();
            n3d n3dVar = this.w;
            int[] iArr = z3d.a;
            kqb kqbVar = this.c;
            if (kqbVar != null) {
                o = kqbVar.a();
            } else {
                o = pqb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = xw0.u(kqbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = z3d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                yc4.g(e, true);
                d = z3d.d(o);
            }
            n3dVar.k(d);
            n3d n3dVar2 = this.w;
            s3d s3dVar = this.e;
            s3dVar.b(n3dVar2);
            s3dVar.q(true);
            e3d g = h3d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            h3d.u(this.w);
            sb sbVar = this.h;
            sbVar.requestLayout();
            sbVar.invalidate();
        }
    }

    @Override
    public final void f() {
        this.h.invalidate();
        this.d.a();
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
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

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    @Override
    public final void h() {
        this.h.requestLayout();
    }

    public final void i() {
        if (this.G) {
            this.G = false;
            s3d s3dVar = this.e;
            s3dVar.q(false);
            s3dVar.r();
            n3d n3dVar = this.w;
            if (n3dVar != null) {
                h3d.r(n3dVar);
            }
        }
    }

    public final void j() {
        if (this.w != null && getHeight() > 0) {
            float f = gl.p;
            n3d n3dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = gl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (n3dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(n3dVar.w)) {
                    return;
                }
                n3dVar.w = format;
                n3dVar.x = true;
                gl.d3(new m3d(n3dVar, (byte) 1));
            }
        }
    }

    public final void k() {
        String M0;
        or0 or0Var = this.d;
        rr0 rr0Var = or0Var.a;
        TLRPC.Dialog S0 = rr0Var.getMessagesController().S0(rr0Var.a);
        if (S0 != null && S0.top_message != 0 && !or0Var.a.c0()) {
            rr0 rr0Var2 = or0Var.a;
            TLRPC.User X1 = rr0Var2.getMessagesController().X1(Long.valueOf(rr0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = sc6.M0(2131746427, null);
            } else {
                M0 = sc6.M0(2131752985, null);
            }
        } else {
            M0 = sc6.M0(2131744564, null);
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
        i();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        n3d n3dVar = this.w;
        if (n3dVar != null && this.G) {
            n3dVar.m(i);
            j();
        }
        gl.d3(new oz(this, (byte) 24));
    }

    public void setActive(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            e();
        } else {
            i();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        j();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        n3d n3dVar;
        ConcurrentHashMap concurrentHashMap = h3d.a;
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
            ConcurrentHashMap concurrentHashMap2 = h3d.a;
            e3d e3dVar = (e3d) concurrentHashMap2.get(sb2);
            if (e3dVar == null) {
                e3d e3dVar2 = new e3d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, e3dVar2);
                rg7 a0 = rg7.a0(e3dVar2.b);
                a0.a.c(new ryc(a0, e3dVar2, (byte) 16));
            } else {
                e3dVar.s = tL_botProfileWidget.public_data_hash;
                h3d.a(e3dVar, h3d.D(tL_botProfileWidget.chat_data), h3d.D(tL_botProfileWidget.public_data));
            }
            n3dVar = h3d.h(sb2);
        } else {
            n3dVar = null;
        }
        if (n3dVar == this.w) {
            return;
        }
        c();
        this.w = n3dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
