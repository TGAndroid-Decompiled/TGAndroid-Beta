package defpackage;

import android.graphics.drawable.Animatable;
public final class to extends fyf {
    public final byte a;
    public final Animatable b;

    public to(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                return;
            default:
                ((mp) this.b).start();
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                return;
            default:
                ((mp) this.b).stop();
                return;
        }
    }
}
