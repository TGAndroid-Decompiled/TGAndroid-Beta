package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
public final class l89 {
    public final ImageReceiver a;
    public en b;
    public p99 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = zhf.w0;
    public float h = 1.0f;

    public l89(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        en enVar = this.b;
        Rect rect = this.c;
        if (enVar != null) {
            vm vmVar = enVar.k;
            if (vmVar != null) {
                vmVar.o0((int) (rect.width() * 0.1f));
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
            en enVar = this.b;
            if (enVar != null) {
                enVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        en enVar2 = this.b;
        if (enVar2 != null) {
            enVar2.o(this.f);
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

    public final void e(p99 p99Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, p99Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            en enVar = this.b;
            if (enVar != null) {
                enVar.o(this.f);
                this.b = null;
            }
            this.e = p99Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (p99Var.f != null) {
                blb blbVar = (blb) cw6.e0(this.d).r.get(p99Var.f);
                if (blbVar != null) {
                    imageReceiver.X(tq5.c(blbVar.select_animation), str, null, null, lr3.f(blbVar.select_animation, ave.g6, 0.2f, null), 0L, "tgs", p99Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            en enVar2 = new en(i, zhf.w0, p99Var.g);
            this.b = enVar2;
            if (this.g) {
                enVar2.b(this.f);
            }
            en enVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            enVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
