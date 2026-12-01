package defpackage;

import java.util.ArrayList;
public final class su9 implements cw9 {
    public final tu9 a;

    public su9(tu9 tu9Var) {
        this.a = tu9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new r89(this, (byte) 24));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new fq9(this, arrayList, (byte) 12));
    }
}
