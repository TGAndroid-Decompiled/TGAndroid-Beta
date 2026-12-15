package defpackage;

import java.util.ArrayList;
public final class dz9 implements l0a {
    public final ez9 a;

    public dz9(ez9 ez9Var) {
        this.a = ez9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new du9(this, (byte) 6));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wy9(this, arrayList, (byte) 2));
    }
}
