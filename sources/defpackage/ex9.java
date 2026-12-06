package defpackage;

import java.util.ArrayList;
public final class ex9 implements oy9 {
    public final fx9 a;

    public ex9(fx9 fx9Var) {
        this.a = fx9Var;
    }

    @Override
    public final void onRejoinRequested() {
        ul.e3(new u79(this, (byte) 28));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        ul.e3(new si9(this, arrayList, (byte) 23));
    }
}
