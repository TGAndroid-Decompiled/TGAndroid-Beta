package defpackage;

import android.view.ViewGroup;
public final class iw3 extends a0f {
    public final byte a;
    public final ViewGroup b;

    public iw3(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((mw3) viewGroup).j3 = false;
                return;
            case 1:
                ((x19) viewGroup).w = false;
                return;
            default:
                ((y3a) viewGroup).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((mw3) viewGroup).j3 = true;
                return;
            case 1:
            default:
                return;
            case 2:
                ((y3a) viewGroup).y1 = true;
                return;
        }
    }
}
