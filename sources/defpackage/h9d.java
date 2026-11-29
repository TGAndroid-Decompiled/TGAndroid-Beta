package defpackage;

import java.lang.ref.WeakReference;
public final class h9d extends z8d {
    public final WeakReference c;

    public h9d(j9d j9dVar) {
        super((byte) 1);
        this.c = new WeakReference(j9dVar);
    }

    @Override
    public final void U(cbd cbdVar) {
        j9d j9dVar = (j9d) this.c.get();
        if (j9dVar == null) {
            return;
        }
        f9d f9dVar = new f9d(this, j9dVar, j9dVar, cbdVar);
        k9d k9dVar = j9dVar.a.e;
        k9dVar.sendMessage(k9dVar.obtainMessage(1, f9dVar));
    }
}
