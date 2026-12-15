package defpackage;

import java.util.ArrayList;
public final class hz9 implements j0a {
    public final jz9 a;

    public hz9(jz9 jz9Var) {
        this.a = jz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new jv9(this, (byte) 6));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new uy9(this, arrayList, (byte) 4));
    }
}
