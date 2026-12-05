package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class ccd extends pdd {
    public final IBinder h;
    public final nfa n;

    public ccd(nfa nfaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nfaVar;
    }

    @Override
    public final void b() {
        ecd ecdVar = (ecd) this.n.b;
        ecdVar.n = (IInterface) ecdVar.i.a(this.h);
        ndd nddVar = ecdVar.b;
        int i = 0;
        nddVar.b("linkToDeath", new Object[0]);
        try {
            ecdVar.n.asBinder().linkToDeath(ecdVar.k, 0);
        } catch (RemoteException e) {
            nddVar.a(e, "linkToDeath failed", new Object[0]);
        }
        ecdVar.g = false;
        ArrayList arrayList = ecdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ecdVar.d.clear();
    }
}
