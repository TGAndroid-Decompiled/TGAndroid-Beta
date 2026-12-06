package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qa9 {
    public final ImageReceiver a;
    public jm b;
    public wb9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = uic.t0;
    public float h = 1.0f;

    public qa9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
    }

    public final void a(Canvas canvas) {
        jm jmVar = this.b;
        Rect rect = this.c;
        if (jmVar != null) {
            am amVar = jmVar.k;
            if (amVar != null) {
                amVar.q0((int) (rect.width() * 0.1f));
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
            jm jmVar = this.b;
            if (jmVar != null) {
                jmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.K();
        jm jmVar2 = this.b;
        if (jmVar2 != null) {
            jmVar2.o(this.f);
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

    public final void e(wb9 wb9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, wb9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            jm jmVar = this.b;
            if (jmVar != null) {
                jmVar.o(this.f);
                this.b = null;
            }
            this.e = wb9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (wb9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(this.d).r.get(wb9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Z(sr5.b(tL_availableReaction.select_animation), str, null, null, sr3.f(tL_availableReaction.select_animation, svb.m6, 0.2f, null), 0L, "tgs", wb9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            jm jmVar2 = new jm(i, uic.t0, wb9Var.g);
            this.b = jmVar2;
            if (this.g) {
                jmVar2.b(this.f);
            }
            jm jmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            jmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
