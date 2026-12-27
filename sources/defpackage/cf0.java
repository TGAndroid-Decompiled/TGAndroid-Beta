package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class cf0 implements zj6, dl3 {
    public final ImageReceiver a;
    public final je0 b;
    public long c;
    public boolean d;
    public final df0 e;

    public cf0(df0 df0Var, View view) {
        this.e = df0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.p0(df0Var.e / 2);
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        je0Var.s(an.M(22.0f));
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
        if (!(obj instanceof cf0) || this.c != ((cf0) obj).c) {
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
