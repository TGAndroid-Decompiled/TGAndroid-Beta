package defpackage;

import java.util.ArrayList;
public final class bv9 implements fw9 {
    public final dv9 a;

    public bv9(dv9 dv9Var) {
        this.a = dv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new ba9(this, (byte) 23));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new iq9(this, arrayList, (byte) 14));
    }
}
