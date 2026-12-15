package defpackage;

import java.util.ArrayList;
public final class bz9 implements j0a {
    public final cz9 a;

    public bz9(cz9 cz9Var) {
        this.a = cz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new jv9(this, (byte) 5));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new uy9(this, arrayList, (byte) 2));
    }
}
