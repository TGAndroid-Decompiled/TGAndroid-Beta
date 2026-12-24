package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class jid extends wjd {
    public final IBinder h;
    public final vja n;

    public jid(vja vjaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = vjaVar;
    }

    @Override
    public final void b() {
        lid lidVar = (lid) this.n.b;
        lidVar.n = (IInterface) lidVar.i.a(this.h);
        ujd ujdVar = lidVar.b;
        int i = 0;
        ujdVar.b("linkToDeath", new Object[0]);
        try {
            lidVar.n.asBinder().linkToDeath(lidVar.k, 0);
        } catch (RemoteException e) {
            ujdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        lidVar.g = false;
        ArrayList arrayList = lidVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        lidVar.d.clear();
    }
}
