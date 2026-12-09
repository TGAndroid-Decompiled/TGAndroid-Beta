package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class bdd extends oed {
    public final IBinder h;
    public final tga n;

    public bdd(tga tgaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = tgaVar;
    }

    @Override
    public final void b() {
        ddd dddVar = (ddd) this.n.b;
        dddVar.n = (IInterface) dddVar.i.a(this.h);
        med medVar = dddVar.b;
        int i = 0;
        medVar.b("linkToDeath", new Object[0]);
        try {
            dddVar.n.asBinder().linkToDeath(dddVar.k, 0);
        } catch (RemoteException e) {
            medVar.a(e, "linkToDeath failed", new Object[0]);
        }
        dddVar.g = false;
        ArrayList arrayList = dddVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        dddVar.d.clear();
    }
}
