package defpackage;

import java.util.ArrayList;
public final class by9 implements jz9 {
    public final cy9 a;

    public by9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new ku9(this, (byte) 4));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wx9(this, arrayList, (byte) 1));
    }
}
