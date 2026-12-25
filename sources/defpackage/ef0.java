package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ef0 implements dk6, il3 {
    public final ImageReceiver a;
    public final le0 b;
    public long c;
    public boolean d;
    public final ff0 e;

    public ef0(ff0 ff0Var, View view) {
        this.e = ff0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.p0(ff0Var.e / 2);
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        le0Var.s(cn.M(22.0f));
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
        if (!(obj instanceof ef0) || this.c != ((ef0) obj).c) {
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
