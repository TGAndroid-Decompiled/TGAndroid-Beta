package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class ucd extends hed {
    public final IBinder h;
    public final lga n;

    public ucd(lga lgaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = lgaVar;
    }

    @Override
    public final void b() {
        wcd wcdVar = (wcd) this.n.b;
        wcdVar.n = (IInterface) wcdVar.i.a(this.h);
        fed fedVar = wcdVar.b;
        int i = 0;
        fedVar.b("linkToDeath", new Object[0]);
        try {
            wcdVar.n.asBinder().linkToDeath(wcdVar.k, 0);
        } catch (RemoteException e) {
            fedVar.a(e, "linkToDeath failed", new Object[0]);
        }
        wcdVar.g = false;
        ArrayList arrayList = wcdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        wcdVar.d.clear();
    }
}
