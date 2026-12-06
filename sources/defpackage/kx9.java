package defpackage;

import java.util.ArrayList;
public final class kx9 implements oy9 {
    public final nx9 a;

    public kx9(nx9 nx9Var) {
        this.a = nx9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ul.e3(new u79(this, (byte) 29));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ul.e3(new si9(this, arrayList, (byte) 25));
    }
}
