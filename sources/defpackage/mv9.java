package defpackage;

import java.util.ArrayList;
public final class mv9 implements vw9 {
    public final nv9 a;

    public mv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ol.d3(new ua9(this, (byte) 23));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new ap9(this, arrayList, (byte) 13));
    }
}
