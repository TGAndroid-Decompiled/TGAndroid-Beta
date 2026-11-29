package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class dmd implements Runnable {
    public final byte a;
    public final tmd b;
    public final int c;

    public dmd(tmd tmdVar, int i, byte b) {
        this.a = b;
        this.b = tmdVar;
        this.c = i;
    }

    private final void a() {
        tmd tmdVar = this.b;
        and andVar = tmdVar.c;
        andVar.y = -1;
        andVar.z = -1;
        andVar.u = null;
        andVar.v = null;
        andVar.w = 0.0d;
        andVar.j();
        andVar.x = false;
        andVar.A = null;
        and andVar2 = tmdVar.c;
        andVar2.G = (byte) 1;
        int i = this.c;
        synchronized (andVar2.F) {
            for (ldd lddVar : tmdVar.c.F) {
                hgd hgdVar = lddVar.a.e;
                if (hgdVar != null) {
                    try {
                        cu2 cu2Var = new cu2(i, null, null);
                        wfd wfdVar = (wfd) hgdVar;
                        Parcel R = wfdVar.R();
                        jod.c(R, cu2Var);
                        wfdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onDisconnected", hgd.class.getSimpleName());
                    }
                }
            }
        }
        tmdVar.c.h();
        and andVar3 = tmdVar.c;
        w96 w96Var = a54.I(andVar3.g, andVar3.l, "castDeviceControllerListenerKey").b;
        hze.i(w96Var, "Key must not be null");
        andVar3.c(w96Var, 8415);
    }

    private final void b() {
        tmd tmdVar = this.b;
        int i = this.c;
        and andVar = tmdVar.c;
        if (i == 0) {
            andVar.G = (byte) 2;
            andVar.n = true;
            andVar.o = true;
            synchronized (andVar.F) {
                for (ldd lddVar : tmdVar.c.F) {
                    lddVar.a();
                }
            }
            return;
        }
        andVar.G = (byte) 1;
        synchronized (andVar.F) {
            for (ldd lddVar2 : tmdVar.c.F) {
                hgd hgdVar = lddVar2.a.e;
                if (hgdVar != null) {
                    try {
                        cu2 cu2Var = new cu2(i, null, null);
                        wfd wfdVar = (wfd) hgdVar;
                        Parcel R = wfdVar.R();
                        jod.c(R, cu2Var);
                        wfdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", hgd.class.getSimpleName());
                    }
                }
            }
        }
        tmdVar.c.h();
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
                tmd tmdVar = this.b;
                and andVar = tmdVar.c;
                andVar.G = (byte) 3;
                int i = this.c;
                synchronized (andVar.F) {
                    for (ldd lddVar : tmdVar.c.F) {
                        hgd hgdVar = lddVar.a.e;
                        if (hgdVar != null) {
                            try {
                                wfd wfdVar = (wfd) hgdVar;
                                Parcel R = wfdVar.R();
                                R.writeInt(i);
                                wfdVar.V(R, 2);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", hgd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
