package defpackage;

import java.lang.ref.WeakReference;
public final class ffg extends jfi {
    public final WeakReference a;

    public ffg(gfg gfgVar) {
        this.a = new WeakReference(gfgVar);
    }

    @Override
    public final void a() {
        gfg gfgVar = (gfg) this.a.get();
        if (gfgVar == null) {
            return;
        }
        gfgVar.g();
    }
}
