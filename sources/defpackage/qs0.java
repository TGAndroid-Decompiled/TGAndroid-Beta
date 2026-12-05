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
public final class qs0 extends FrameLayout implements d9d, bn5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final hvb c;
    public final ms0 d;
    public final e9d e;
    public final gd f;
    public final tb h;
    public final FrameLayout n;
    public final b61 r;
    public final int s;
    public z8d w;
    public final Rect x;
    public int y;

    public qs0(Context context, int i, long j, hvb hvbVar, ms0 ms0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = hvbVar;
        this.d = ms0Var;
        this.e = new e9d(this, pl.p);
        this.s = lvb.v0(lvb.d6, hvbVar);
        gd gdVar = new gd(context, ms0Var);
        this.f = gdVar;
        gdVar.setFillViewport(true);
        gdVar.setVerticalScrollBarEnabled(false);
        gdVar.setOverScrollMode(2);
        tb tbVar = new tb((byte) 2, context, this);
        this.h = tbVar;
        gdVar.addView(tbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(gdVar, j0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        b61 i2 = wub.i(24, hvbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 22));
        frameLayout.addView(i2, j0f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, j0f.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(amb ambVar, RectF rectF) {
        ambVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        z8d z8dVar = this.w;
        if (z8dVar != null) {
            q8d g = t8d.g(z8dVar);
            if (g != null) {
                g.p = null;
            }
            z8d z8dVar2 = this.w;
            q8d g2 = t8d.g(z8dVar2);
            if (g2 != null && g2.o) {
                t8d.i();
                g2.p = null;
                t8d.a.remove(g2.a);
                z8dVar2.n();
                z8dVar2.f = null;
                z8dVar2.g = null;
                z8dVar2.d = null;
                t8d.F();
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
        gd gdVar = this.f;
        canvas.translate(left - gdVar.getScrollX(), tbVar.getTop() - gdVar.getScrollY());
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
            i();
            z8d z8dVar = this.w;
            int[] iArr = k9d.a;
            hvb hvbVar = this.c;
            if (hvbVar != null) {
                o = hvbVar.b();
            } else {
                o = lvb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = vx0.u(hvbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = k9d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                ef4.g(e, true);
                d = k9d.d(o);
            }
            z8dVar.k(d);
            z8d z8dVar2 = this.w;
            e9d e9dVar = this.e;
            e9dVar.b(z8dVar2);
            e9dVar.q(true);
            q8d g = t8d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            t8d.u(this.w);
            tb tbVar = this.h;
            tbVar.requestLayout();
            tbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            e9d e9dVar = this.e;
            e9dVar.q(false);
            e9dVar.r();
            z8d z8dVar = this.w;
            if (z8dVar != null) {
                t8d.r(z8dVar);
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
            float f = pl.p;
            z8d z8dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = pl.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (z8dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(z8dVar.w)) {
                    return;
                }
                z8dVar.w = format;
                z8dVar.x = true;
                pl.e3(new y8d(z8dVar, (byte) 1));
            }
        }
    }

    public final void j() {
        String M0;
        ms0 ms0Var = this.d;
        ps0 ps0Var = ms0Var.a;
        TLRPC.Dialog S0 = ps0Var.getMessagesController().S0(ps0Var.a);
        if (S0 != null && S0.top_message != 0 && !ms0Var.a.e0()) {
            ps0 ps0Var2 = ms0Var.a;
            TLRPC.User X1 = ps0Var2.getMessagesController().X1(Long.valueOf(ps0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = ag6.M0(2131746382, null);
            } else {
                M0 = ag6.M0(2131752985, null);
            }
        } else {
            M0 = ag6.M0(2131744513, null);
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
        z8d z8dVar = this.w;
        if (z8dVar != null && this.G) {
            z8dVar.m(i);
            i();
        }
        pl.e3(new f00(this, (byte) 26));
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
        i();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        z8d z8dVar;
        ConcurrentHashMap concurrentHashMap = t8d.a;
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
            ConcurrentHashMap concurrentHashMap2 = t8d.a;
            q8d q8dVar = (q8d) concurrentHashMap2.get(sb2);
            if (q8dVar == null) {
                q8d q8dVar2 = new q8d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, q8dVar2);
                ak7 a0 = ak7.a0(q8dVar2.b);
                a0.a.b(new ixc(a0, q8dVar2, (byte) 29));
            } else {
                q8dVar.s = tL_botProfileWidget.public_data_hash;
                t8d.a(q8dVar, t8d.D(tL_botProfileWidget.chat_data), t8d.D(tL_botProfileWidget.public_data));
            }
            z8dVar = t8d.h(sb2);
        } else {
            z8dVar = null;
        }
        if (z8dVar == this.w) {
            return;
        }
        c();
        this.w = z8dVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
