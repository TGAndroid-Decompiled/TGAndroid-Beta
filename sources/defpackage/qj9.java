package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qj9 {
    public final ImageReceiver a;
    public rm b;
    public vk9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = ztc.w0;
    public float h = 1.0f;

    public qj9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        rm rmVar = this.b;
        Rect rect = this.c;
        if (rmVar != null) {
            im imVar = rmVar.k;
            if (imVar != null) {
                imVar.p0((int) (rect.width() * 0.1f));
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
            rm rmVar = this.b;
            if (rmVar != null) {
                rmVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        rm rmVar2 = this.b;
        if (rmVar2 != null) {
            rmVar2.o(this.f);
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

    public final void e(vk9 vk9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, vk9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            rm rmVar = this.b;
            if (rmVar != null) {
                rmVar.o(this.f);
                this.b = null;
            }
            this.e = vk9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (vk9Var.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(this.d).r.get(vk9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.Y(qy5.b(tL_availableReaction.select_animation), str, null, null, av3.f(tL_availableReaction.select_animation, j6c.g6, 0.2f, null), 0L, "tgs", vk9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            rm rmVar2 = new rm(i, ztc.w0, vk9Var.g);
            this.b = rmVar2;
            if (this.g) {
                rmVar2.b(this.f);
            }
            rm rmVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            rmVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
