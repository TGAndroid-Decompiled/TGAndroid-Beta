package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class l9d extends yad {
    public final IBinder h;
    public final nda n;

    public l9d(nda ndaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = ndaVar;
    }

    @Override
    public final void b() {
        n9d n9dVar = (n9d) this.n.b;
        n9dVar.n = (IInterface) n9dVar.i.a(this.h);
        wad wadVar = n9dVar.b;
        int i = 0;
        wadVar.b("linkToDeath", new Object[0]);
        try {
            n9dVar.n.asBinder().linkToDeath(n9dVar.k, 0);
        } catch (RemoteException e) {
            wadVar.a(e, "linkToDeath failed", new Object[0]);
        }
        n9dVar.g = false;
        ArrayList arrayList = n9dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        n9dVar.d.clear();
    }
}
