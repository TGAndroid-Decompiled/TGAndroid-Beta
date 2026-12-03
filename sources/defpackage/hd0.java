package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class hd0 implements wa6, ug3 {
    public final ImageReceiver a;
    public final oc0 b;
    public long c;
    public boolean d;
    public final id0 e;

    public hd0(id0 id0Var, View view) {
        this.e = id0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(id0Var.e / 2);
        oc0 oc0Var = new oc0((rtb) null);
        this.b = oc0Var;
        oc0Var.s(ol.M(22.0f));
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
        if (!(obj instanceof hd0) || this.c != ((hd0) obj).c) {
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
