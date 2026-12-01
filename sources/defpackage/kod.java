package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class kod implements Runnable {
    public final byte a;
    public final apd b;
    public final int c;

    public kod(apd apdVar, int i, byte b) {
        this.a = b;
        this.b = apdVar;
        this.c = i;
    }

    private final void a() {
        apd apdVar = this.b;
        hpd hpdVar = apdVar.c;
        hpdVar.y = -1;
        hpdVar.z = -1;
        hpdVar.u = null;
        hpdVar.v = null;
        hpdVar.w = 0.0d;
        hpdVar.j();
        hpdVar.x = false;
        hpdVar.A = null;
        hpd hpdVar2 = apdVar.c;
        hpdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (hpdVar2.F) {
            for (rfd rfdVar : apdVar.c.F) {
                nid nidVar = rfdVar.a.e;
                if (nidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        cid cidVar = (cid) nidVar;
                        Parcel R = cidVar.R();
                        pqd.c(R, zt2Var);
                        cidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onDisconnected", nid.class.getSimpleName());
                    }
                }
            }
        }
        apdVar.c.h();
        hpd hpdVar3 = apdVar.c;
        cb6 cb6Var = eo3.z(hpdVar3.g, hpdVar3.l, "castDeviceControllerListenerKey").b;
        t1f.i(cb6Var, "Key must not be null");
        hpdVar3.c(cb6Var, 8415);
    }

    private final void b() {
        apd apdVar = this.b;
        int i = this.c;
        hpd hpdVar = apdVar.c;
        if (i == 0) {
            hpdVar.G = (byte) 2;
            hpdVar.n = true;
            hpdVar.o = true;
            synchronized (hpdVar.F) {
                for (rfd rfdVar : apdVar.c.F) {
                    rfdVar.a();
                }
            }
            return;
        }
        hpdVar.G = (byte) 1;
        synchronized (hpdVar.F) {
            for (rfd rfdVar2 : apdVar.c.F) {
                nid nidVar = rfdVar2.a.e;
                if (nidVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        cid cidVar = (cid) nidVar;
                        Parcel R = cidVar.R();
                        pqd.c(R, zt2Var);
                        cidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", nid.class.getSimpleName());
                    }
                }
            }
        }
        apdVar.c.h();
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
                apd apdVar = this.b;
                hpd hpdVar = apdVar.c;
                hpdVar.G = (byte) 3;
                int i = this.c;
                synchronized (hpdVar.F) {
                    for (rfd rfdVar : apdVar.c.F) {
                        nid nidVar = rfdVar.a.e;
                        if (nidVar != null) {
                            try {
                                cid cidVar = (cid) nidVar;
                                Parcel R = cidVar.R();
                                R.writeInt(i);
                                cidVar.V(R, 2);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", nid.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
