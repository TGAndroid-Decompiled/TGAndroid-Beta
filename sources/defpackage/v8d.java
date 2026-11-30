package defpackage;

import java.lang.ref.WeakReference;
public final class v8d extends n8d {
    public final WeakReference c;

    public v8d(x8d x8dVar) {
        super((byte) 1);
        this.c = new WeakReference(x8dVar);
    }

    @Override
    public final void U(qad qadVar) {
        x8d x8dVar = (x8d) this.c.get();
        if (x8dVar == null) {
            return;
        }
        t8d t8dVar = new t8d(this, x8dVar, x8dVar, qadVar);
        y8d y8dVar = x8dVar.a.e;
        y8dVar.sendMessage(y8dVar.obtainMessage(1, t8dVar));
    }
}
