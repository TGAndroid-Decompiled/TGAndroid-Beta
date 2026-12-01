package defpackage;

import java.lang.ref.WeakReference;
public final class rbd extends jbd {
    public final WeakReference c;

    public rbd(tbd tbdVar) {
        super((byte) 1);
        this.c = new WeakReference(tbdVar);
    }

    @Override
    public final void U(mdd mddVar) {
        tbd tbdVar = (tbd) this.c.get();
        if (tbdVar == null) {
            return;
        }
        pbd pbdVar = new pbd(this, tbdVar, tbdVar, mddVar);
        ubd ubdVar = tbdVar.a.e;
        ubdVar.sendMessage(ubdVar.obtainMessage(1, pbdVar));
    }
}
