package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class j5g extends w6g {
    public final IBinder h;
    public final wia n;

    public j5g(wia wiaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = wiaVar;
    }

    @Override
    public final void b() {
        l5g l5gVar = (l5g) this.n.b;
        l5gVar.n = (IInterface) l5gVar.i.a(this.h);
        u6g u6gVar = l5gVar.b;
        int i = 0;
        u6gVar.b("linkToDeath", new Object[0]);
        try {
            l5gVar.n.asBinder().linkToDeath(l5gVar.k, 0);
        } catch (RemoteException e) {
            u6gVar.a(e, "linkToDeath failed", new Object[0]);
        }
        l5gVar.g = false;
        ArrayList arrayList = l5gVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        l5gVar.d.clear();
    }
}
