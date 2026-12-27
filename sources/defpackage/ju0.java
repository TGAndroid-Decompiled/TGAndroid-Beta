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
public final class ju0 extends FrameLayout implements f8f, av5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final krd c;
    public final fu0 d;
    public final g8f e;
    public final le f;
    public final wb h;
    public final FrameLayout n;
    public final z71 r;
    public final int s;
    public b8f w;
    public final Rect x;
    public int y;

    public ju0(Context context, int i, long j, krd krdVar, fu0 fu0Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = krdVar;
        this.d = fu0Var;
        this.e = new g8f(this, an.p);
        this.s = ord.u0(ord.X5, krdVar);
        le leVar = new le(context, fu0Var);
        this.f = leVar;
        leVar.setFillViewport(true);
        leVar.setVerticalScrollBarEnabled(false);
        leVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        leVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(leVar, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        z71 g = ayb.g(24, krdVar, context, true);
        this.r = g;
        g.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(g, tzg.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, tzg.e(-1, -2, 80));
        j();
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        tybVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        b8f b8fVar = this.w;
        if (b8fVar != null) {
            r7f g = v7f.g(b8fVar);
            if (g != null) {
                g.p = null;
            }
            b8f b8fVar2 = this.w;
            r7f g2 = v7f.g(b8fVar2);
            if (g2 != null && g2.o) {
                v7f.i();
                g2.p = null;
                v7f.a.remove(g2.a);
                b8fVar2.n();
                b8fVar2.f = null;
                b8fVar2.g = null;
                b8fVar2.d = null;
                v7f.E();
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
            b8f b8fVar = this.w;
            int[] iArr = m8f.a;
            krd krdVar = this.c;
            if (krdVar != null) {
                o = krdVar.a();
            } else {
                o = ord.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = nz0.u(krdVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = m8f.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                mk4.g(e, true);
                d = m8f.d(o);
            }
            b8fVar.k(d);
            b8f b8fVar2 = this.w;
            g8f g8fVar = this.e;
            g8fVar.b(b8fVar2);
            g8fVar.q(true);
            r7f g = v7f.g(this.w);
            if (g != null) {
                g.p = this;
            }
            v7f.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            g8f g8fVar = this.e;
            g8fVar.q(false);
            g8fVar.r();
            b8f b8fVar = this.w;
            if (b8fVar != null) {
                v7f.r(b8fVar);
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
            float f = an.p;
            b8f b8fVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = an.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (b8fVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(b8fVar.w)) {
                    return;
                }
                b8fVar.w = format;
                b8fVar.x = true;
                an.h3(new a8f(b8fVar, (byte) 1));
            }
        }
    }

    public final void j() {
        String M0;
        fu0 fu0Var = this.d;
        iu0 iu0Var = fu0Var.a;
        TLRPC.Dialog U0 = iu0Var.getMessagesController().U0(iu0Var.a);
        if (U0 != null && U0.top_message != 0 && !fu0Var.a.m0()) {
            iu0 iu0Var2 = fu0Var.a;
            TLRPC.User b2 = iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a));
            if (b2 != null && b2.bot_has_main_app) {
                M0 = qo6.M0(2131746272, null);
            } else {
                M0 = qo6.M0(2131752955, null);
            }
        } else {
            M0 = qo6.M0(2131744368, null);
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
        b8f b8fVar = this.w;
        if (b8fVar != null && this.J) {
            b8fVar.m(i);
            i();
        }
        an.h3(new f00(this, (byte) 28));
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
        b8f b8fVar;
        ConcurrentHashMap concurrentHashMap = v7f.a;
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
            ConcurrentHashMap concurrentHashMap2 = v7f.a;
            r7f r7fVar = (r7f) concurrentHashMap2.get(sb2);
            if (r7fVar == null) {
                r7f r7fVar2 = new r7f(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, r7fVar2);
                at7 b0 = at7.b0(r7fVar2.b);
                b0.a.b(new f4f(b0, r7fVar2, (byte) 11));
            } else {
                r7fVar.s = tL_botProfileWidget.public_data_hash;
                v7f.a(r7fVar, v7f.C(tL_botProfileWidget.chat_data), v7f.C(tL_botProfileWidget.public_data));
            }
            b8fVar = v7f.h(sb2);
        } else {
            b8fVar = null;
        }
        if (b8fVar == this.w) {
            return;
        }
        c();
        this.w = b8fVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
