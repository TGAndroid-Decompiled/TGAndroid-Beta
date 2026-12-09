package defpackage;

import java.lang.ref.WeakReference;
public final class dfd extends ved {
    public final WeakReference c;

    public dfd(ffd ffdVar) {
        super((byte) 1);
        this.c = new WeakReference(ffdVar);
    }

    @Override
    public final void U(ygd ygdVar) {
        ffd ffdVar = (ffd) this.c.get();
        if (ffdVar == null) {
            return;
        }
        bfd bfdVar = new bfd(this, ffdVar, ffdVar, ygdVar);
        gfd gfdVar = ffdVar.a.e;
        gfdVar.sendMessage(gfdVar.obtainMessage(1, bfdVar));
    }
}
