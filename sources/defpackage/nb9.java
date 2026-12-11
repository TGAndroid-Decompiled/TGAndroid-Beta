package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class nb9 {
    public final ImageReceiver a;
    public pm b;
    public sc9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = djc.t0;
    public float h = 1.0f;

    public nb9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        pm pmVar = this.b;
        Rect rect = this.c;
        if (pmVar != null) {
            gm gmVar = pmVar.k;
            if (gmVar != null) {
                gmVar.q0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(rect.left, rect.top, rect.width(), rect.height());
        imageReceiver.setAlpha(this.h);
        imageReceiver.h(canvas, null);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.I();
            pm pmVar = this.b;
            if (pmVar != null) {
                pmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        pm pmVar2 = this.b;
        if (pmVar2 != null) {
            pmVar2.o(this.f);
        }
    }

    public final void c(Rect rect) {
        this.c.set(rect);
    }

    public final void d(int i) {
        if (this.j != i) {
            this.j = i;
            this.k = new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_ATOP);
            View view = this.f;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void e(sc9 sc9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, sc9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            pm pmVar = this.b;
            if (pmVar != null) {
                pmVar.o(this.f);
                this.b = null;
            }
            this.e = sc9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (sc9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(this.d).r.get(sc9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Z(vs5.b(tL_availableReaction.select_animation), str, null, null, ur3.f(tL_availableReaction.select_animation, jwb.m6, 0.2f, null), 0L, "tgs", sc9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            pm pmVar2 = new pm(i, djc.t0, sc9Var.g);
            this.b = pmVar2;
            if (this.g) {
                pmVar2.b(this.f);
            }
            pm pmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            pmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
