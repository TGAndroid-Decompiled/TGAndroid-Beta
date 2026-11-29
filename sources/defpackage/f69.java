package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class f69 {
    public final ImageReceiver a;
    public wm b;
    public l79 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = aec.t0;
    public float h = 1.0f;

    public f69(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        wm wmVar = this.b;
        Rect rect = this.c;
        if (wmVar != null) {
            nm nmVar = wmVar.k;
            if (nmVar != null) {
                nmVar.q0((int) (rect.width() * 0.1f));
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
            wm wmVar = this.b;
            if (wmVar != null) {
                wmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        wm wmVar2 = this.b;
        if (wmVar2 != null) {
            wmVar2.o(this.f);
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

    public final void e(l79 l79Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, l79Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            wm wmVar = this.b;
            if (wmVar != null) {
                wmVar.o(this.f);
                this.b = null;
            }
            this.e = l79Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (l79Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(this.d).r.get(l79Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Z(ep5.b(tL_availableReaction.select_animation), str, null, null, sq3.f(tL_availableReaction.select_animation, brb.m6, 0.2f, null), 0L, "tgs", l79Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            wm wmVar2 = new wm(i, aec.t0, l79Var.g);
            this.b = wmVar2;
            if (this.g) {
                wmVar2.b(this.f);
            }
            wm wmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            wmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
