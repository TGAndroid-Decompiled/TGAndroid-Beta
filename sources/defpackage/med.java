package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class med extends zfd {
    public final IBinder h;
    public final tha n;

    public med(tha thaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = thaVar;
    }

    @Override
    public final void b() {
        oed oedVar = (oed) this.n.b;
        oedVar.n = (IInterface) oedVar.i.a(this.h);
        xfd xfdVar = oedVar.b;
        int i = 0;
        xfdVar.b("linkToDeath", new Object[0]);
        try {
            oedVar.n.asBinder().linkToDeath(oedVar.k, 0);
        } catch (RemoteException e) {
            xfdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        oedVar.g = false;
        ArrayList arrayList = oedVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        oedVar.d.clear();
    }
}
