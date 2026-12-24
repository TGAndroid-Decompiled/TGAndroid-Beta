package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qe9 {
    public final ImageReceiver a;
    public qm b;
    public vf9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = znc.t0;
    public float h = 1.0f;

    public qe9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.z1 = true;
    }

    public final void a(Canvas canvas) {
        qm qmVar = this.b;
        Rect rect = this.c;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.o0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(rect.left, rect.top, rect.width(), rect.height());
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        qm qmVar2 = this.b;
        if (qmVar2 != null) {
            qmVar2.o(this.f);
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

    public final void e(vf9 vf9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, vf9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            qm qmVar = this.b;
            if (qmVar != null) {
                qmVar.o(this.f);
                this.b = null;
            }
            this.e = vf9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (vf9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.d).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.X(gu5.b(tL_availableReaction.select_animation), str, null, null, os3.f(tL_availableReaction.select_animation, p0c.g6, 0.2f, null), 0L, "tgs", vf9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            qm qmVar2 = new qm(i, znc.t0, vf9Var.g);
            this.b = qmVar2;
            if (this.g) {
                qmVar2.b(this.f);
            }
            qm qmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            qmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
