package defpackage;

import java.util.ArrayList;
public final class mv9 implements vw9 {
    public final nv9 a;

    public mv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new n99(this, (byte) 24));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new zo9(this, arrayList, (byte) 13));
    }
}
