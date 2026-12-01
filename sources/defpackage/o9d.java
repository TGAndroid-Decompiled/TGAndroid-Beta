package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class o9d extends bbd {
    public final IBinder h;
    public final qda n;

    public o9d(qda qdaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = qdaVar;
    }

    @Override
    public final void b() {
        q9d q9dVar = (q9d) this.n.b;
        q9dVar.n = (IInterface) q9dVar.i.a(this.h);
        zad zadVar = q9dVar.b;
        int i = 0;
        zadVar.b("linkToDeath", new Object[0]);
        try {
            q9dVar.n.asBinder().linkToDeath(q9dVar.k, 0);
        } catch (RemoteException e) {
            zadVar.a(e, "linkToDeath failed", new Object[0]);
        }
        q9dVar.g = false;
        ArrayList arrayList = q9dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        q9dVar.d.clear();
    }
}
