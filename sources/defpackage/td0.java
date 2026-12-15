package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class td0 implements nd6, qh3 {
    public final ImageReceiver a;
    public final ad0 b;
    public long c;
    public boolean d;
    public final ud0 e;

    public td0(ud0 ud0Var, View view) {
        this.e = ud0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(ud0Var.e / 2);
        ad0 ad0Var = new ad0((rxb) null);
        this.b = ad0Var;
        ad0Var.s(bm.M(22.0f));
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
        if (!(obj instanceof td0) || this.c != ((td0) obj).c) {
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
