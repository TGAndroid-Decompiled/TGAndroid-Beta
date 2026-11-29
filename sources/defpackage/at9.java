package defpackage;

import java.util.ArrayList;
public final class at9 implements eu9 {
    public final ct9 a;

    public at9(ct9 ct9Var) {
        this.a = ct9Var;
    }

    @Override
    public final void onRejoinRequested() {
        hm.c3(new j89(this, (byte) 22));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        hm.c3(new op9(this, arrayList, (byte) 11));
    }
}
