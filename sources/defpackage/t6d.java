package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class t6d extends g8d {
    public final IBinder h;
    public final gba n;

    public t6d(gba gbaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = gbaVar;
    }

    @Override
    public final void b() {
        v6d v6dVar = (v6d) this.n.b;
        v6dVar.n = (IInterface) v6dVar.i.a(this.h);
        e8d e8dVar = v6dVar.b;
        int i = 0;
        e8dVar.b("linkToDeath", new Object[0]);
        try {
            v6dVar.n.asBinder().linkToDeath(v6dVar.k, 0);
        } catch (RemoteException e) {
            e8dVar.a(e, "linkToDeath failed", new Object[0]);
        }
        v6dVar.g = false;
        ArrayList arrayList = v6dVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        v6dVar.d.clear();
    }
}
