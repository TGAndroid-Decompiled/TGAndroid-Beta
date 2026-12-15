package defpackage;

import java.util.ArrayList;
public final class jz9 implements l0a {
    public final lz9 a;

    public jz9(lz9 lz9Var) {
        this.a = lz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new du9(this, (byte) 7));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wy9(this, arrayList, (byte) 4));
    }
}
