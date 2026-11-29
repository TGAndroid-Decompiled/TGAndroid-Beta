package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class f7d extends s8d {
    public final IBinder h;
    public final mba n;

    public f7d(mba mbaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = mbaVar;
    }

    @Override
    public final void b() {
        h7d h7dVar = (h7d) this.n.b;
        h7dVar.n = (IInterface) h7dVar.i.a(this.h);
        q8d q8dVar = h7dVar.b;
        int i = 0;
        q8dVar.b("linkToDeath", new Object[0]);
        try {
            h7dVar.n.asBinder().linkToDeath(h7dVar.k, 0);
        } catch (RemoteException e) {
            q8dVar.a(e, "linkToDeath failed", new Object[0]);
        }
        h7dVar.g = false;
        ArrayList arrayList = h7dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        h7dVar.d.clear();
    }
}
