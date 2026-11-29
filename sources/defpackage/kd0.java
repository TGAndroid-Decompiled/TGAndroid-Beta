package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class kd0 implements x86, eg3 {
    public final ImageReceiver a;
    public final rc0 b;
    public long c;
    public boolean d;
    public final ld0 e;

    public kd0(ld0 ld0Var, View view) {
        this.e = ld0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(ld0Var.e / 2);
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        rc0Var.s(hm.L(22.0f));
    }

    @Override
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kd0) || this.c != ((kd0) obj).c) {
            return false;
        }
        return true;
    }

    @Override
    public final int getHeight() {
        return this.e.e;
    }

    @Override
    public final int getWidth() {
        return this.e.e;
    }
}
