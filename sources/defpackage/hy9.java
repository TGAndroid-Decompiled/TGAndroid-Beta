package defpackage;

import java.util.ArrayList;
public final class hy9 implements jz9 {
    public final jy9 a;

    public hy9(jy9 jy9Var) {
        this.a = jy9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new ku9(this, (byte) 5));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wx9(this, arrayList, (byte) 3));
    }
}
