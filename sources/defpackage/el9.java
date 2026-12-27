package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class el9 {
    public final ImageReceiver a;
    public pn b;
    public jm9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = mfe.w0;
    public float h = 1.0f;

    public el9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        pn pnVar = this.b;
        Rect rect = this.c;
        if (pnVar != null) {
            gn gnVar = pnVar.k;
            if (gnVar != null) {
                gnVar.p0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(rect.left, rect.top, rect.width(), rect.height());
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            pn pnVar = this.b;
            if (pnVar != null) {
                pnVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        pn pnVar2 = this.b;
        if (pnVar2 != null) {
            pnVar2.o(this.f);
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

    public final void e(jm9 jm9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, jm9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            pn pnVar = this.b;
            if (pnVar != null) {
                pnVar.o(this.f);
                this.b = null;
            }
            this.e = jm9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (jm9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(this.d).r.get(jm9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Y(oz5.b(tL_availableReaction.select_animation), str, null, null, bw3.f(tL_availableReaction.select_animation, ord.g6, 0.2f, null), 0L, "tgs", jm9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            pn pnVar2 = new pn(i, mfe.w0, jm9Var.g);
            this.b = pnVar2;
            if (this.g) {
                pnVar2.b(this.f);
            }
            pn pnVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            pnVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
