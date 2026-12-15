package defpackage;

import java.util.ArrayList;
public final class dz9 implements f0a {
    public final fz9 a;

    public dz9(fz9 fz9Var) {
        this.a = fz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new fv9(this, (byte) 6));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 3));
    }
}
