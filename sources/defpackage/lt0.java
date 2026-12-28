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
public final class lt0 extends FrameLayout implements pyf, lp5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final wie c;
    public final pp6 d;
    public final qyf e;
    public final he f;
    public final ub h;
    public final FrameLayout n;
    public final v61 r;
    public final int s;
    public lyf w;
    public final Rect x;
    public int y;

    public lt0(Context context, int i, long j, wie wieVar, pp6 pp6Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = wieVar;
        this.d = pp6Var;
        this.e = new qyf(this, nm.p);
        this.s = aje.u0(aje.X5, wieVar);
        he heVar = new he(context, pp6Var);
        this.f = heVar;
        heVar.setFillViewport(true);
        heVar.setVerticalScrollBarEnabled(false);
        heVar.setOverScrollMode(2);
        ub ubVar = new ub((byte) 2, context, this);
        this.h = ubVar;
        heVar.addView(ubVar, new FrameLayout.LayoutParams(-1, -2));
        addView(heVar, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        v61 h = emb.h(24, wieVar, context, true);
        this.r = h;
        h.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(h, nqh.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, nqh.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        wmbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    @Override
    public final void d() {
        this.h.invalidate();
        this.d.A();
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        ub ubVar = this.h;
        int left = ubVar.getLeft();
        he heVar = this.f;
        canvas.translate(left - heVar.getScrollX(), ubVar.getTop() - heVar.getScrollY());
        this.e.c(canvas, ubVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        i();
        lyf lyfVar = this.w;
        if (lyfVar != null) {
            cyf g = fyf.g(lyfVar);
            if (g != null) {
                g.p = null;
            }
            lyf lyfVar2 = this.w;
            cyf g2 = fyf.g(lyfVar2);
            if (g2 != null && g2.o) {
                fyf.i();
                g2.p = null;
                fyf.a.remove(g2.a);
                lyfVar2.n();
                lyfVar2.f = null;
                lyfVar2.g = null;
                lyfVar2.d = null;
                fyf.E();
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
            j();
            lyf lyfVar = this.w;
            int[] iArr = wyf.a;
            wie wieVar = this.c;
            if (wieVar != null) {
                o = wieVar.a();
            } else {
                o = aje.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ny0.u(wieVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = wyf.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                tg4.g(e, true);
                d = wyf.d(o);
            }
            lyfVar.k(d);
            lyf lyfVar2 = this.w;
            qyf qyfVar = this.e;
            qyfVar.b(lyfVar2);
            qyfVar.q(true);
            cyf g = fyf.g(this.w);
            if (g != null) {
                g.p = this;
            }
            fyf.u(this.w);
            ub ubVar = this.h;
            ubVar.requestLayout();
            ubVar.invalidate();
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
        this.h.requestLayout();
    }

    public final void i() {
        if (this.J) {
            this.J = false;
            qyf qyfVar = this.e;
            qyfVar.q(false);
            qyfVar.r();
            lyf lyfVar = this.w;
            if (lyfVar != null) {
                fyf.r(lyfVar);
            }
        }
    }

    public final void j() {
        if (this.w != null && getHeight() > 0) {
            float f = nm.p;
            lyf lyfVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = nm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (lyfVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(lyfVar.w)) {
                    return;
                }
                lyfVar.w = format;
                lyfVar.x = true;
                nm.h3(new kyf(lyfVar, (byte) 1));
            }
        }
    }

    public final void k() {
        String M0;
        pp6 pp6Var = this.d;
        kt0 kt0Var = (kt0) pp6Var.b;
        kt0 kt0Var2 = (kt0) pp6Var.b;
        yxb U0 = kt0Var.getMessagesController().U0(kt0Var.a);
        if (U0 != null && U0.top_message != 0 && !kt0Var2.m0()) {
            qzc b2 = kt0Var2.getMessagesController().b2(Long.valueOf(kt0Var2.a));
            if (b2 != null && b2.bot_has_main_app) {
                M0 = ki6.M0(2131746272, null);
            } else {
                M0 = ki6.M0(2131752955, null);
            }
        } else {
            M0 = ki6.M0(2131744368, null);
        }
        this.r.i(M0, false, true);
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
        i();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        lyf lyfVar = this.w;
        if (lyfVar != null && this.J) {
            lyfVar.m(i);
            j();
        }
        nm.h3(new qz(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        if (z) {
            g();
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

    public void setWidget(nrb nrbVar) {
        lyf lyfVar;
        ConcurrentHashMap concurrentHashMap = fyf.a;
        if (nrbVar != null && nrbVar.payload != null) {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(nrbVar.payload));
            sb.append("/");
            sb.append(nrbVar.can_query ? 1 : 0);
            sb.append(nrbVar.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = fyf.a;
            cyf cyfVar = (cyf) concurrentHashMap2.get(sb2);
            if (cyfVar == null) {
                cyf cyfVar2 = new cyf(sb2, i, j, nrbVar);
                concurrentHashMap2.put(sb2, cyfVar2);
                xl7 b0 = xl7.b0(cyfVar2.b);
                b0.a.b(new gvf(b0, cyfVar2, (byte) 8));
            } else {
                cyfVar.s = nrbVar.public_data_hash;
                fyf.a(cyfVar, fyf.C(nrbVar.chat_data), fyf.C(nrbVar.public_data));
            }
            lyfVar = fyf.h(sb2);
        } else {
            lyfVar = null;
        }
        if (lyfVar == this.w) {
            return;
        }
        f();
        this.w = lyfVar;
        g();
    }

    @Override
    public final void c() {
    }

    @Override
    public void setCursor(String str) {
    }
}
