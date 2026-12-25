package defpackage;

import java.lang.ref.WeakReference;
public final class ssd extends ksd {
    public final WeakReference c;

    public ssd(usd usdVar) {
        super((byte) 1);
        this.c = new WeakReference(usdVar);
    }

    @Override
    public final void U(nud nudVar) {
        usd usdVar = (usd) this.c.get();
        if (usdVar == null) {
            return;
        }
        qsd qsdVar = new qsd(this, usdVar, usdVar, nudVar);
        vsd vsdVar = usdVar.a.e;
        vsdVar.sendMessage(vsdVar.obtainMessage(1, qsdVar));
    }
}
