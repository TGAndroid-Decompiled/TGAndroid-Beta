package defpackage;

import java.util.ArrayList;
public final class ss9 implements ut9 {
    public final us9 a;

    public ss9(us9 us9Var) {
        this.a = us9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new d89(this, (byte) 21));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ep9(this, arrayList, (byte) 13));
    }
}
