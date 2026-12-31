package defpackage;

import java.lang.ref.WeakReference;
public final class bfg extends teg {
    public final WeakReference c;

    public bfg(dfg dfgVar) {
        super((byte) 1);
        this.c = new WeakReference(dfgVar);
    }

    @Override
    public final void U(xgg xggVar) {
        dfg dfgVar = (dfg) this.c.get();
        if (dfgVar == null) {
            return;
        }
        zeg zegVar = new zeg(this, dfgVar, dfgVar, xggVar);
        efg efgVar = dfgVar.a.e;
        efgVar.sendMessage(efgVar.obtainMessage(1, zegVar));
    }
}
