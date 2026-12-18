package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ee0 implements wi6, fk3 {
    public final ImageReceiver a;
    public final ld0 b;
    public long c;
    public boolean d;
    public final fe0 e;

    public ee0(fe0 fe0Var, View view) {
        this.e = fe0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.p0(fe0Var.e / 2);
        ld0 ld0Var = new ld0((f6c) null);
        this.b = ld0Var;
        ld0Var.s(cm.M(22.0f));
    }

    @Override
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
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
        if (!(obj instanceof ee0) || this.c != ((ee0) obj).c) {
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
