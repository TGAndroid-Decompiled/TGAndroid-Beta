package defpackage;

import java.util.ArrayList;
public final class az9 implements i0a {
    public final bz9 a;

    public az9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new iv9(this, (byte) 5));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 2));
    }
}
