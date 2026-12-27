package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class fbf extends scf {
    public final IBinder h;
    public final fra n;

    public fbf(fra fraVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = fraVar;
    }

    @Override
    public final void b() {
        hbf hbfVar = (hbf) this.n.b;
        hbfVar.n = (IInterface) hbfVar.i.a(this.h);
        qcf qcfVar = hbfVar.b;
        int i = 0;
        qcfVar.b("linkToDeath", new Object[0]);
        try {
            hbfVar.n.asBinder().linkToDeath(hbfVar.k, 0);
        } catch (RemoteException e) {
            qcfVar.a(e, "linkToDeath failed", new Object[0]);
        }
        hbfVar.g = false;
        ArrayList arrayList = hbfVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        hbfVar.d.clear();
    }
}
