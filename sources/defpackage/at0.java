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
public final class at0 extends FrameLayout implements xbd, hp5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final yxb c;
    public final ws0 d;
    public final ybd e;
    public final jd f;
    public final wb h;
    public final FrameLayout n;
    public final o61 r;
    public final int s;
    public tbd w;
    public final Rect x;
    public int y;

    public at0(Context context, int i, long j, yxb yxbVar, ws0 ws0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = yxbVar;
        this.d = ws0Var;
        this.e = new ybd(this, bm.p);
        this.s = cyb.u0(cyb.X5, yxbVar);
        jd jdVar = new jd(context, ws0Var);
        this.f = jdVar;
        jdVar.setFillViewport(true);
        jdVar.setVerticalScrollBarEnabled(false);
        jdVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        jdVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jdVar, h3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        o61 i2 = j4c.i(24, yxbVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, h3f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, h3f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(sob sobVar, RectF rectF) {
        sobVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        tbd tbdVar = this.w;
        if (tbdVar != null) {
            kbd g = nbd.g(tbdVar);
            if (g != null) {
                g.p = null;
            }
            tbd tbdVar2 = this.w;
            kbd g2 = nbd.g(tbdVar2);
            if (g2 != null && g2.o) {
                nbd.i();
                g2.p = null;
                nbd.a.remove(g2.a);
                tbdVar2.n();
                tbdVar2.f = null;
                tbdVar2.g = null;
                tbdVar2.d = null;
                nbd.F();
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
        jd jdVar = this.f;
        canvas.translate(left - jdVar.getScrollX(), wbVar.getTop() - jdVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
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
            tbd tbdVar = this.w;
            int[] iArr = ecd.a;
            yxb yxbVar = this.c;
            if (yxbVar != null) {
                o = yxbVar.a();
            } else {
                o = cyb.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = fy0.u(yxbVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = ecd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                bg4.g(e, true);
                d = ecd.d(o);
            }
            tbdVar.k(d);
            tbd tbdVar2 = this.w;
            ybd ybdVar = this.e;
            ybdVar.b(tbdVar2);
            ybdVar.q(true);
            kbd g = nbd.g(this.w);
            if (g != null) {
                g.p = this;
            }
            nbd.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            ybd ybdVar = this.e;
            ybdVar.q(false);
            ybdVar.r();
            tbd tbdVar = this.w;
            if (tbdVar != null) {
                nbd.r(tbdVar);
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
            float f = bm.p;
            tbd tbdVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = bm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (tbdVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(tbdVar.w)) {
                    return;
                }
                tbdVar.w = format;
                tbdVar.x = true;
                bm.f3(new sbd(tbdVar, (byte) 1));
            }
        }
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
        if (S0 != null && S0.top_message != 0 && !ws0Var.a.f0()) {
            zs0 zs0Var2 = ws0Var.a;
            TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
            if (X1 != null && X1.bot_has_main_app) {
                M0 = hi6.M0(2131746350, null);
            } else {
                M0 = hi6.M0(2131752987, null);
            }
        } else {
            M0 = hi6.M0(2131744475, null);
        }
        this.r.i(M0, false, true);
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
        tbd tbdVar = this.w;
        if (tbdVar != null && this.G) {
            tbdVar.m(i);
            i();
        }
        bm.f3(new uz(this, (byte) 27));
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
        tbd tbdVar;
        ConcurrentHashMap concurrentHashMap = nbd.a;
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
            ConcurrentHashMap concurrentHashMap2 = nbd.a;
            kbd kbdVar = (kbd) concurrentHashMap2.get(sb2);
            if (kbdVar == null) {
                kbd kbdVar2 = new kbd(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, kbdVar2);
                zl7 a0 = zl7.a0(kbdVar2.b);
                a0.a.b(new r8d(a0, kbdVar2, (byte) 9));
            } else {
                kbdVar.s = tL_botProfileWidget.public_data_hash;
                nbd.a(kbdVar, nbd.D(tL_botProfileWidget.chat_data), nbd.D(tL_botProfileWidget.public_data));
            }
            tbdVar = nbd.h(sb2);
        } else {
            tbdVar = null;
        }
        if (tbdVar == this.w) {
            return;
        }
        c();
        this.w = tbdVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
