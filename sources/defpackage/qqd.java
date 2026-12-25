package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class qqd extends dsd {
    public final IBinder h;
    public final nqa n;

    public qqd(nqa nqaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nqaVar;
    }

    @Override
    public final void b() {
        sqd sqdVar = (sqd) this.n.b;
        sqdVar.n = (IInterface) sqdVar.i.a(this.h);
        bsd bsdVar = sqdVar.b;
        int i = 0;
        bsdVar.b("linkToDeath", new Object[0]);
        try {
            sqdVar.n.asBinder().linkToDeath(sqdVar.k, 0);
        } catch (RemoteException e) {
            bsdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        sqdVar.g = false;
        ArrayList arrayList = sqdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        sqdVar.d.clear();
    }
}
