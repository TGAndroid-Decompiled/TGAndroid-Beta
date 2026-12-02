package defpackage;

import java.util.ArrayList;
public final class sv9 implements vw9 {
    public final uv9 a;

    public sv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ol.d3(new ua9(this, (byte) 24));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ol.d3(new ap9(this, arrayList, (byte) 15));
    }
}
