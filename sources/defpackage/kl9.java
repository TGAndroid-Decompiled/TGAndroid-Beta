package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kl9 {
    public final ImageReceiver a;
    public rn b;
    public pm9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = hwc.w0;
    public float h = 1.0f;

    public kl9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        rn rnVar = this.b;
        Rect rect = this.c;
        if (rnVar != null) {
            in inVar = rnVar.k;
            if (inVar != null) {
                inVar.p0((int) (rect.width() * 0.1f));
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
            rn rnVar = this.b;
            if (rnVar != null) {
                rnVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        rn rnVar2 = this.b;
        if (rnVar2 != null) {
            rnVar2.o(this.f);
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

    public final void e(pm9 pm9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, pm9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            rn rnVar = this.b;
            if (rnVar != null) {
                rnVar.o(this.f);
                this.b = null;
            }
            this.e = pm9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (pm9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.d).r.get(pm9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Y(xz5.b(tL_availableReaction.select_animation), str, null, null, hw3.f(tL_availableReaction.select_animation, l8c.g6, 0.2f, null), 0L, "tgs", pm9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            rn rnVar2 = new rn(i, hwc.w0, pm9Var.g);
            this.b = rnVar2;
            if (this.g) {
                rnVar2.b(this.f);
            }
            rn rnVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            rnVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
