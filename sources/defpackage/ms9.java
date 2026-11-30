package defpackage;

import java.util.ArrayList;
public final class ms9 implements ut9 {
    public final ns9 a;

    public ms9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new d89(this, (byte) 20));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ep9(this, arrayList, (byte) 11));
    }
}
