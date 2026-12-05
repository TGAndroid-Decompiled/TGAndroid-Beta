package defpackage;

import java.util.ArrayList;
public final class tw9 implements dy9 {
    public final uw9 a;

    public tw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new l79(this, (byte) 28));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new hi9(this, arrayList, (byte) 23));
    }
}
