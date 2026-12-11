package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class urd implements Runnable {
    public final byte a;
    public final ksd b;
    public final int c;

    public urd(ksd ksdVar, int i, byte b) {
        this.a = b;
        this.b = ksdVar;
        this.c = i;
    }

    private final void a() {
        ksd ksdVar = this.b;
        rsd rsdVar = ksdVar.c;
        rsdVar.y = -1;
        rsdVar.z = -1;
        rsdVar.u = null;
        rsdVar.v = null;
        rsdVar.w = 0.0d;
        rsdVar.j();
        rsdVar.x = false;
        rsdVar.A = null;
        rsd rsdVar2 = ksdVar.c;
        rsdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (rsdVar2.F) {
            for (zid zidVar : ksdVar.c.F) {
                wld wldVar = zidVar.a.e;
                if (wldVar != null) {
                    try {
                        av2 av2Var = new av2(i, null, null);
                        lld lldVar = (lld) wldVar;
                        Parcel R = lldVar.R();
                        ztd.c(R, av2Var);
                        lldVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onDisconnected", wld.class.getSimpleName());
                    }
                }
            }
        }
        ksdVar.c.h();
        rsd rsdVar3 = ksdVar.c;
        qd6 qd6Var = av4.R(rsdVar3.g, rsdVar3.l, "castDeviceControllerListenerKey").b;
        f5f.i(qd6Var, "Key must not be null");
        rsdVar3.c(qd6Var, 8415);
    }

    private final void b() {
        ksd ksdVar = this.b;
        int i = this.c;
        rsd rsdVar = ksdVar.c;
        if (i == 0) {
            rsdVar.G = (byte) 2;
            rsdVar.n = true;
            rsdVar.o = true;
            synchronized (rsdVar.F) {
                for (zid zidVar : ksdVar.c.F) {
                    zidVar.a();
                }
            }
            return;
        }
        rsdVar.G = (byte) 1;
        synchronized (rsdVar.F) {
            for (zid zidVar2 : ksdVar.c.F) {
                wld wldVar = zidVar2.a.e;
                if (wldVar != null) {
                    try {
                        av2 av2Var = new av2(i, null, null);
                        lld lldVar = (lld) wldVar;
                        Parcel R = lldVar.R();
                        ztd.c(R, av2Var);
                        lldVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", wld.class.getSimpleName());
                    }
                }
            }
        }
        ksdVar.c.h();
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
                ksd ksdVar = this.b;
                rsd rsdVar = ksdVar.c;
                rsdVar.G = (byte) 3;
                int i = this.c;
                synchronized (rsdVar.F) {
                    for (zid zidVar : ksdVar.c.F) {
                        wld wldVar = zidVar.a.e;
                        if (wldVar != null) {
                            try {
                                lld lldVar = (lld) wldVar;
                                Parcel R = lldVar.R();
                                R.writeInt(i);
                                lldVar.V(R, 2);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", wld.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
