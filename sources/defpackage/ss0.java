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
public final class ss0 extends FrameLayout implements c4d, sk5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final wqb c;
    public final os0 d;
    public final d4d e;
    public final yd f;
    public final tb h;
    public final FrameLayout n;
    public final c61 r;
    public final int s;
    public y3d w;
    public final Rect x;
    public int y;

    public ss0(Context context, int i, long j, wqb wqbVar, os0 os0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = wqbVar;
        this.d = os0Var;
        this.e = new d4d(this, hm.p);
        this.s = brb.v0(brb.d6, wqbVar);
        yd ydVar = new yd(context, os0Var);
        this.f = ydVar;
        ydVar.setFillViewport(true);
        ydVar.setVerticalScrollBarEnabled(false);
        ydVar.setOverScrollMode(2);
        tb tbVar = new tb((byte) 2, context, this);
        this.h = tbVar;
        ydVar.addView(tbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(ydVar, dve.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        c61 i2 = yqb.i(24, wqbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, dve.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, dve.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        rhbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        h();
        y3d y3dVar = this.w;
        if (y3dVar != null) {
            o3d g = r3d.g(y3dVar);
            if (g != null) {
                g.p = null;
            }
            y3d y3dVar2 = this.w;
            o3d g2 = r3d.g(y3dVar2);
            if (g2 != null && g2.o) {
                r3d.i();
                g2.p = null;
                r3d.a.remove(g2.a);
                y3dVar2.n();
                y3dVar2.f = null;
                y3dVar2.g = null;
                y3dVar2.d = null;
                r3d.F();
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
            y3d y3dVar = this.w;
            int[] iArr = k4d.a;
            wqb wqbVar = this.c;
            if (wqbVar != null) {
                o = wqbVar.a();
            } else {
                o = brb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = wx0.u(wqbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = k4d.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                fd4.g(e, true);
                d = k4d.d(o);
            }
            y3dVar.k(d);
            y3d y3dVar2 = this.w;
            d4d d4dVar = this.e;
            d4dVar.b(y3dVar2);
            d4dVar.q(true);
            o3d g = r3d.g(this.w);
            if (g != null) {
                g.p = this;
            }
            r3d.u(this.w);
            tb tbVar = this.h;
            tbVar.requestLayout();
            tbVar.invalidate();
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
        tb tbVar = this.h;
        int left = tbVar.getLeft();
        yd ydVar = this.f;
        canvas.translate(left - ydVar.getScrollX(), tbVar.getTop() - ydVar.getScrollY());
        this.e.c(canvas, tbVar.getWidth());
        canvas.restore();
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    public final void h() {
        if (this.G) {
            this.G = false;
            d4d d4dVar = this.e;
            d4dVar.q(false);
            d4dVar.r();
            y3d y3dVar = this.w;
            if (y3dVar != null) {
                r3d.r(y3dVar);
            }
        }
    }

    @Override
    public final void i() {
        this.h.requestLayout();
    }

    public final void j() {
        if (this.w != null && getHeight() > 0) {
            float f = hm.p;
            y3d y3dVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float L = hm.L(72.0f) / f;
            float height = getHeight() / f;
            synchronized (y3dVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(L), Float.valueOf(height));
                if (format.equals(y3dVar.w)) {
                    return;
                }
                y3dVar.w = format;
                y3dVar.x = true;
                hm.c3(new x3d(y3dVar, (byte) 1));
            }
        }
    }

    public final void k() {
        String M0;
        os0 os0Var = this.d;
        rs0 rs0Var = os0Var.a;
        TLRPC.Dialog T0 = rs0Var.getMessagesController().T0(rs0Var.a);
        if (T0 != null && T0.top_message != 0 && !os0Var.a.e0()) {
            rs0 rs0Var2 = os0Var.a;
            TLRPC.User Y1 = rs0Var2.getMessagesController().Y1(Long.valueOf(rs0Var2.a));
            if (Y1 != null && Y1.bot_has_main_app) {
                M0 = nd6.M0(2131746403, null);
            } else {
                M0 = nd6.M0(2131752961, null);
            }
        } else {
            M0 = nd6.M0(2131744540, null);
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
        h();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        y3d y3dVar = this.w;
        if (y3dVar != null && this.G) {
            y3dVar.m(i);
            j();
        }
        hm.c3(new f00(this, (byte) 26));
    }

    public void setActive(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            e();
        } else {
            h();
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
        y3d y3dVar;
        ConcurrentHashMap concurrentHashMap = r3d.a;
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
            ConcurrentHashMap concurrentHashMap2 = r3d.a;
            o3d o3dVar = (o3d) concurrentHashMap2.get(sb2);
            if (o3dVar == null) {
                o3d o3dVar2 = new o3d(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, o3dVar2);
                nh7 a0 = nh7.a0(o3dVar2.b);
                a0.a.c(new hzc(a0, o3dVar2, (byte) 14));
            } else {
                o3dVar.s = tL_botProfileWidget.public_data_hash;
                r3d.a(o3dVar, r3d.D(tL_botProfileWidget.chat_data), r3d.D(tL_botProfileWidget.public_data));
            }
            y3dVar = r3d.h(sb2);
        } else {
            y3dVar = null;
        }
        if (y3dVar == this.w) {
            return;
        }
        c();
        this.w = y3dVar;
        e();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
