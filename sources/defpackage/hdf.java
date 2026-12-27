package defpackage;

import java.lang.ref.WeakReference;
public final class hdf extends zcf {
    public final WeakReference c;

    public hdf(jdf jdfVar) {
        super((byte) 1);
        this.c = new WeakReference(jdfVar);
    }

    @Override
    public final void U(cff cffVar) {
        jdf jdfVar = (jdf) this.c.get();
        if (jdfVar == null) {
            return;
        }
        fdf fdfVar = new fdf(this, jdfVar, jdfVar, cffVar);
        kdf kdfVar = jdfVar.a.e;
        kdfVar.sendMessage(kdfVar.obtainMessage(1, fdfVar));
    }
}
