package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class p1g extends c3g {
    public final IBinder h;
    public final cha n;

    public p1g(cha chaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = chaVar;
    }

    @Override
    public final void b() {
        r1g r1gVar = (r1g) this.n.b;
        r1gVar.n = (IInterface) r1gVar.i.a(this.h);
        a3g a3gVar = r1gVar.b;
        int i = 0;
        a3gVar.b("linkToDeath", new Object[0]);
        try {
            r1gVar.n.asBinder().linkToDeath(r1gVar.k, 0);
        } catch (RemoteException e) {
            a3gVar.a(e, "linkToDeath failed", new Object[0]);
        }
        r1gVar.g = false;
        ArrayList arrayList = r1gVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        r1gVar.d.clear();
    }
}
