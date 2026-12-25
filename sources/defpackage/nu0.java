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
public final class nu0 extends FrameLayout implements qnd, fv5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final z6c c;
    public final ju0 d;
    public final rnd e;
    public final le f;
    public final wb h;
    public final FrameLayout n;
    public final d81 r;
    public final int s;
    public mnd w;
    public final Rect x;
    public int y;

    public nu0(Context context, int i, long j, z6c z6cVar, ju0 ju0Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = z6cVar;
        this.d = ju0Var;
        this.e = new rnd(this, cn.p);
        this.s = d7c.u0(d7c.X5, z6cVar);
        le leVar = new le(context, ju0Var);
        this.f = leVar;
        leVar.setFillViewport(true);
        leVar.setVerticalScrollBarEnabled(false);
        leVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        leVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(leVar, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        d81 g = bxb.g(24, z6cVar, context, true);
        this.r = g;
        g.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(g, eff.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, eff.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        txbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        mnd mndVar = this.w;
        if (mndVar != null) {
            dnd g = gnd.g(mndVar);
            if (g != null) {
                g.p = null;
            }
            mnd mndVar2 = this.w;
            dnd g2 = gnd.g(mndVar2);
            if (g2 != null && g2.o) {
                gnd.i();
                g2.p = null;
                gnd.a.remove(g2.a);
                mndVar2.n();
                mndVar2.f = null;
                mndVar2.g = null;
                mndVar2.d = null;
                gnd.E();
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
        wb wbVar = this.h;
        int left = wbVar.getLeft();
        le leVar = this.f;
        canvas.translate(left - leVar.getScrollX(), wbVar.getTop() - leVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        boolean o;
        String d;
        String str;
        if (!this.J && this.w != null && this.H && this.I && getWidth() > 0 && getHeight() > 0) {
            this.J = true;
            this.w.m(getWidth());
            i();
            mnd mndVar = this.w;
            int[] iArr = xnd.a;
            z6c z6cVar = this.c;
            if (z6cVar != null) {
                o = z6cVar.a();
            } else {
                o = d7c.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = rz0.u(z6cVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = xnd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                rk4.g(e, true);
                d = xnd.d(o);
            }
            mndVar.k(d);
            mnd mndVar2 = this.w;
            rnd rndVar = this.e;
            rndVar.b(mndVar2);
            rndVar.q(true);
            dnd g = gnd.g(this.w);
            if (g != null) {
                g.p = this;
            }
            gnd.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            rnd rndVar = this.e;
            rndVar.q(false);
            rndVar.r();
            mnd mndVar = this.w;
            if (mndVar != null) {
                gnd.r(mndVar);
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
            float f = cn.p;
            mnd mndVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = cn.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (mndVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(mndVar.w)) {
                    return;
                }
                mndVar.w = format;
                mndVar.x = true;
                cn.g3(new lnd(mndVar, (byte) 1));
            }
        }
    }

    public final void j() {
        String M0;
        ju0 ju0Var = this.d;
        mu0 mu0Var = ju0Var.a;
        TLRPC.Dialog U0 = mu0Var.getMessagesController().U0(mu0Var.a);
        if (U0 != null && U0.top_message != 0 && !ju0Var.a.l0()) {
            mu0 mu0Var2 = ju0Var.a;
            TLRPC.User b2 = mu0Var2.getMessagesController().b2(Long.valueOf(mu0Var2.a));
            if (b2 != null && b2.bot_has_main_app) {
                M0 = uo6.M0(2131746272, null);
            } else {
                M0 = uo6.M0(2131752955, null);
            }
        } else {
            M0 = uo6.M0(2131744368, null);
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
        f();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        g();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        mnd mndVar = this.w;
        if (mndVar != null && this.J) {
            mndVar.m(i);
            i();
        }
        cn.g3(new h00(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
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
        mnd mndVar;
        ConcurrentHashMap concurrentHashMap = gnd.a;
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
            ConcurrentHashMap concurrentHashMap2 = gnd.a;
            dnd dndVar = (dnd) concurrentHashMap2.get(sb2);
            if (dndVar == null) {
                dnd dndVar2 = new dnd(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, dndVar2);
                qs7 a0 = qs7.a0(dndVar2.b);
                a0.a.b(new xjd(a0, dndVar2, (byte) 9));
            } else {
                dndVar.s = tL_botProfileWidget.public_data_hash;
                gnd.a(dndVar, gnd.C(tL_botProfileWidget.chat_data), gnd.C(tL_botProfileWidget.public_data));
            }
            mndVar = gnd.h(sb2);
        } else {
            mndVar = null;
        }
        if (mndVar == this.w) {
            return;
        }
        c();
        this.w = mndVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
