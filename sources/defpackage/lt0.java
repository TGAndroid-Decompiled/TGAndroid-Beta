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
public final class lt0 extends FrameLayout implements j2g, np5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final ule c;
    public final kq6 d;
    public final k2g e;
    public final he f;
    public final ub h;
    public final FrameLayout n;
    public final w61 r;
    public final int s;
    public f2g w;
    public final Rect x;
    public int y;

    public lt0(Context context, int i, long j, ule uleVar, kq6 kq6Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = uleVar;
        this.d = kq6Var;
        this.e = new k2g(this, nm.p);
        this.s = yle.u0(yle.X5, uleVar);
        he heVar = new he(context, kq6Var);
        this.f = heVar;
        heVar.setFillViewport(true);
        heVar.setVerticalScrollBarEnabled(false);
        heVar.setOverScrollMode(2);
        ub ubVar = new ub((byte) 2, context, this);
        this.h = ubVar;
        heVar.addView(ubVar, new FrameLayout.LayoutParams(-1, -2));
        addView(heVar, euh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        w61 h = mob.h(24, uleVar, context, true);
        this.r = h;
        h.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(h, euh.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, euh.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(epb epbVar, RectF rectF) {
        epbVar.b = true;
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
        f2g f2gVar = this.w;
        if (f2gVar != null) {
            w1g g = z1g.g(f2gVar);
            if (g != null) {
                g.p = null;
            }
            f2g f2gVar2 = this.w;
            w1g g2 = z1g.g(f2gVar2);
            if (g2 != null && g2.o) {
                z1g.i();
                g2.p = null;
                z1g.a.remove(g2.a);
                f2gVar2.n();
                f2gVar2.f = null;
                f2gVar2.g = null;
                f2gVar2.d = null;
                z1g.E();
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
            f2g f2gVar = this.w;
            int[] iArr = q2g.a;
            ule uleVar = this.c;
            if (uleVar != null) {
                o = uleVar.a();
            } else {
                o = yle.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = ny0.u(uleVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = q2g.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                ug4.g(e, true);
                d = q2g.d(o);
            }
            f2gVar.k(d);
            f2g f2gVar2 = this.w;
            k2g k2gVar = this.e;
            k2gVar.b(f2gVar2);
            k2gVar.q(true);
            w1g g = z1g.g(this.w);
            if (g != null) {
                g.p = this;
            }
            z1g.u(this.w);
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
            k2g k2gVar = this.e;
            k2gVar.q(false);
            k2gVar.r();
            f2g f2gVar = this.w;
            if (f2gVar != null) {
                z1g.r(f2gVar);
            }
        }
    }

    public final void j() {
        if (this.w != null && getHeight() > 0) {
            float f = nm.p;
            f2g f2gVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = nm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (f2gVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(f2gVar.w)) {
                    return;
                }
                f2gVar.w = format;
                f2gVar.x = true;
                nm.h3(new e2g(f2gVar, (byte) 1));
            }
        }
    }

    public final void k() {
        String M0;
        kq6 kq6Var = this.d;
        kt0 kt0Var = (kt0) kq6Var.b;
        kt0 kt0Var2 = (kt0) kq6Var.b;
        g0c U0 = kt0Var.getMessagesController().U0(kt0Var.a);
        if (U0 != null && U0.top_message != 0 && !kt0Var2.m0()) {
            k2d b2 = kt0Var2.getMessagesController().b2(Long.valueOf(kt0Var2.a));
            if (b2 != null && b2.bot_has_main_app) {
                M0 = fj6.M0(2131746239, null);
            } else {
                M0 = fj6.M0(2131752955, null);
            }
        } else {
            M0 = fj6.M0(2131744335, null);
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
        f2g f2gVar = this.w;
        if (f2gVar != null && this.J) {
            f2gVar.m(i);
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

    public void setWidget(vtb vtbVar) {
        f2g f2gVar;
        ConcurrentHashMap concurrentHashMap = z1g.a;
        if (vtbVar != null && vtbVar.payload != null) {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(vtbVar.payload));
            sb.append("/");
            sb.append(vtbVar.can_query ? 1 : 0);
            sb.append(vtbVar.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = z1g.a;
            w1g w1gVar = (w1g) concurrentHashMap2.get(sb2);
            if (w1gVar == null) {
                w1g w1gVar2 = new w1g(sb2, i, j, vtbVar);
                concurrentHashMap2.put(sb2, w1gVar2);
                cn7 c0 = cn7.c0(w1gVar2.b);
                c0.a.b(new jxf(c0, w1gVar2, (byte) 15));
            } else {
                w1gVar.s = vtbVar.public_data_hash;
                z1g.a(w1gVar, z1g.C(vtbVar.chat_data), z1g.C(vtbVar.public_data));
            }
            f2gVar = z1g.h(sb2);
        } else {
            f2gVar = null;
        }
        if (f2gVar == this.w) {
            return;
        }
        f();
        this.w = f2gVar;
        g();
    }

    @Override
    public final void c() {
    }

    @Override
    public void setCursor(String str) {
    }
}
