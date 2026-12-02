package defpackage;

import java.lang.ref.WeakReference;
public final class ucd extends laf {
    public final WeakReference a;

    public ucd(vcd vcdVar) {
        this.a = new WeakReference(vcdVar);
    }

    @Override
    public final void a() {
        vcd vcdVar = (vcd) this.a.get();
        if (vcdVar == null) {
            return;
        }
        vcdVar.h();
    }
}
