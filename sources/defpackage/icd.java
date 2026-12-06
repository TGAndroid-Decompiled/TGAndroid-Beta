package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class icd extends vdd {
    public final IBinder h;
    public final yfa n;

    public icd(yfa yfaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = yfaVar;
    }

    @Override
    public final void b() {
        kcd kcdVar = (kcd) this.n.b;
        kcdVar.n = (IInterface) kcdVar.i.a(this.h);
        tdd tddVar = kcdVar.b;
        int i = 0;
        tddVar.b("linkToDeath", new Object[0]);
        try {
            kcdVar.n.asBinder().linkToDeath(kcdVar.k, 0);
        } catch (RemoteException e) {
            tddVar.a(e, "linkToDeath failed", new Object[0]);
        }
        kcdVar.g = false;
        ArrayList arrayList = kcdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        kcdVar.d.clear();
    }
}
