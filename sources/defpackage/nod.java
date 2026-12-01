package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class nod implements Runnable {
    public final byte a;
    public final dpd b;
    public final int c;

    public nod(dpd dpdVar, int i, byte b) {
        this.a = b;
        this.b = dpdVar;
        this.c = i;
    }

    private final void a() {
        dpd dpdVar = this.b;
        kpd kpdVar = dpdVar.c;
        kpdVar.y = -1;
        kpdVar.z = -1;
        kpdVar.u = null;
        kpdVar.v = null;
        kpdVar.w = 0.0d;
        kpdVar.j();
        kpdVar.x = false;
        kpdVar.A = null;
        kpd kpdVar2 = dpdVar.c;
        kpdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (kpdVar2.F) {
            for (ufd ufdVar : dpdVar.c.F) {
                qid qidVar = ufdVar.a.e;
                if (qidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        fid fidVar = (fid) qidVar;
                        Parcel R = fidVar.R();
                        sqd.c(R, zt2Var);
                        fidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onDisconnected", qid.class.getSimpleName());
                    }
                }
            }
        }
        dpdVar.c.h();
        kpd kpdVar3 = dpdVar.c;
        cb6 cb6Var = fo3.z(kpdVar3.g, kpdVar3.l, "castDeviceControllerListenerKey").b;
        w1f.i(cb6Var, "Key must not be null");
        kpdVar3.c(cb6Var, 8415);
    }

    private final void b() {
        dpd dpdVar = this.b;
        int i = this.c;
        kpd kpdVar = dpdVar.c;
        if (i == 0) {
            kpdVar.G = (byte) 2;
            kpdVar.n = true;
            kpdVar.o = true;
            synchronized (kpdVar.F) {
                for (ufd ufdVar : dpdVar.c.F) {
                    ufdVar.a();
                }
            }
            return;
        }
        kpdVar.G = (byte) 1;
        synchronized (kpdVar.F) {
            for (ufd ufdVar2 : dpdVar.c.F) {
                qid qidVar = ufdVar2.a.e;
                if (qidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        fid fidVar = (fid) qidVar;
                        Parcel R = fidVar.R();
                        sqd.c(R, zt2Var);
                        fidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", qid.class.getSimpleName());
                    }
                }
            }
        }
        dpdVar.c.h();
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            case 2:
                this.b.c.E.b(this.c);
                return;
            default:
                dpd dpdVar = this.b;
                kpd kpdVar = dpdVar.c;
                kpdVar.G = (byte) 3;
                int i = this.c;
                synchronized (kpdVar.F) {
                    for (ufd ufdVar : dpdVar.c.F) {
                        qid qidVar = ufdVar.a.e;
                        if (qidVar != null) {
                            try {
                                fid fidVar = (fid) qidVar;
                                Parcel R = fidVar.R();
                                R.writeInt(i);
                                fidVar.V(R, 2);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", qid.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
