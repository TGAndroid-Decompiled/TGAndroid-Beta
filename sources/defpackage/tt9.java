package defpackage;

import java.util.ArrayList;
public final class tt9 implements dv9 {
    public final ut9 a;

    public tt9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override
    public final void onRejoinRequested() {
        hl.d3(new j99(this, (byte) 20));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        hl.d3(new fp9(this, arrayList, (byte) 12));
    }
}
