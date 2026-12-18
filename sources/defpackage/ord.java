package defpackage;

import java.lang.ref.WeakReference;
public final class ord extends frd {
    public final WeakReference c;

    public ord(qrd qrdVar) {
        super((byte) 1);
        this.c = new WeakReference(qrdVar);
    }

    @Override
    public final void U(jtd jtdVar) {
        qrd qrdVar = (qrd) this.c.get();
        if (qrdVar == null) {
            return;
        }
        mrd mrdVar = new mrd(this, qrdVar, qrdVar, jtdVar);
        rrd rrdVar = qrdVar.a.e;
        rrdVar.sendMessage(rrdVar.obtainMessage(1, mrdVar));
    }
}
