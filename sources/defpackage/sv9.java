package defpackage;

import java.util.ArrayList;
public final class sv9 implements vw9 {
    public final uv9 a;

    public sv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new n99(this, (byte) 25));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new zo9(this, arrayList, (byte) 15));
    }
}
