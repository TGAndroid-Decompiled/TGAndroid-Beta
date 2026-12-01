package defpackage;

import java.util.ArrayList;
public final class cv9 implements gw9 {
    public final ev9 a;

    public cv9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new v89(this, (byte) 25));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ko9(this, arrayList, (byte) 15));
    }
}
