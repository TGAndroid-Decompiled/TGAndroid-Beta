package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class lpd extends yqd {
    public final IBinder h;
    public final wpa n;

    public lpd(wpa wpaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = wpaVar;
    }

    @Override
    public final void b() {
        npd npdVar = (npd) this.n.b;
        npdVar.n = (IInterface) npdVar.i.a(this.h);
        wqd wqdVar = npdVar.b;
        int i = 0;
        wqdVar.b("linkToDeath", new Object[0]);
        try {
            npdVar.n.asBinder().linkToDeath(npdVar.k, 0);
        } catch (RemoteException e) {
            wqdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        npdVar.g = false;
        ArrayList arrayList = npdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        npdVar.d.clear();
    }
}
