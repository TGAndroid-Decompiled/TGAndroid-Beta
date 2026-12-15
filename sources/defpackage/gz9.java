package defpackage;

import java.util.ArrayList;
public final class gz9 implements i0a {
    public final iz9 a;

    public gz9(iz9 iz9Var) {
        this.a = iz9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new iv9(this, (byte) 6));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 4));
    }
}
