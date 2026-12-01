package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ood implements Runnable {
    public final byte a;
    public final epd b;
    public final int c;

    public ood(epd epdVar, int i, byte b) {
        this.a = b;
        this.b = epdVar;
        this.c = i;
    }

    private final void a() {
        epd epdVar = this.b;
        lpd lpdVar = epdVar.c;
        lpdVar.y = -1;
        lpdVar.z = -1;
        lpdVar.u = null;
        lpdVar.v = null;
        lpdVar.w = 0.0d;
        lpdVar.j();
        lpdVar.x = false;
        lpdVar.A = null;
        lpd lpdVar2 = epdVar.c;
        lpdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (lpdVar2.F) {
            for (vfd vfdVar : epdVar.c.F) {
                rid ridVar = vfdVar.a.e;
                if (ridVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        gid gidVar = (gid) ridVar;
                        Parcel R = gidVar.R();
                        tqd.c(R, zt2Var);
                        gidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onDisconnected", rid.class.getSimpleName());
                    }
                }
            }
        }
        epdVar.c.h();
        lpd lpdVar3 = epdVar.c;
        cb6 cb6Var = eo3.z(lpdVar3.g, lpdVar3.l, "castDeviceControllerListenerKey").b;
        x1f.i(cb6Var, "Key must not be null");
        lpdVar3.c(cb6Var, 8415);
    }

    private final void b() {
        epd epdVar = this.b;
        int i = this.c;
        lpd lpdVar = epdVar.c;
        if (i == 0) {
            lpdVar.G = (byte) 2;
            lpdVar.n = true;
            lpdVar.o = true;
            synchronized (lpdVar.F) {
                for (vfd vfdVar : epdVar.c.F) {
                    vfdVar.a();
                }
            }
            return;
        }
        lpdVar.G = (byte) 1;
        synchronized (lpdVar.F) {
            for (vfd vfdVar2 : epdVar.c.F) {
                rid ridVar = vfdVar2.a.e;
                if (ridVar != null) {
                    try {
                        zt2 zt2Var = new zt2(i, null, null);
                        gid gidVar = (gid) ridVar;
                        Parcel R = gidVar.R();
                        tqd.c(R, zt2Var);
                        gidVar.V(R, 3);
                    } catch (RemoteException e) {
                        ae1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", rid.class.getSimpleName());
                    }
                }
            }
        }
        epdVar.c.h();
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
                epd epdVar = this.b;
                lpd lpdVar = epdVar.c;
                lpdVar.G = (byte) 3;
                int i = this.c;
                synchronized (lpdVar.F) {
                    for (vfd vfdVar : epdVar.c.F) {
                        rid ridVar = vfdVar.a.e;
                        if (ridVar != null) {
                            try {
                                gid gidVar = (gid) ridVar;
                                Parcel R = gidVar.R();
                                R.writeInt(i);
                                gidVar.V(R, 2);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", rid.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
