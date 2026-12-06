package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ird implements Runnable {
    public final byte a;
    public final yrd b;
    public final int c;

    public ird(yrd yrdVar, int i, byte b) {
        this.a = b;
        this.b = yrdVar;
        this.c = i;
    }

    private final void a() {
        yrd yrdVar = this.b;
        fsd fsdVar = yrdVar.c;
        fsdVar.y = -1;
        fsdVar.z = -1;
        fsdVar.u = null;
        fsdVar.v = null;
        fsdVar.w = 0.0d;
        fsdVar.j();
        fsdVar.x = false;
        fsdVar.A = null;
        fsd fsdVar2 = yrdVar.c;
        fsdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (fsdVar2.F) {
            for (oid oidVar : yrdVar.c.F) {
                kld kldVar = oidVar.a.e;
                if (kldVar != null) {
                    try {
                        wu2 wu2Var = new wu2(i, null, null);
                        zkd zkdVar = (zkd) kldVar;
                        Parcel R = zkdVar.R();
                        ntd.c(R, wu2Var);
                        zkdVar.V(R, 3);
                    } catch (RemoteException e) {
                        se1.m.a(e, "Unable to call %s on %s.", "onDisconnected", kld.class.getSimpleName());
                    }
                }
            }
        }
        yrdVar.c.h();
        fsd fsdVar3 = yrdVar.c;
        mc6 mc6Var = pm4.R(fsdVar3.g, fsdVar3.l, "castDeviceControllerListenerKey").b;
        r4f.i(mc6Var, "Key must not be null");
        fsdVar3.c(mc6Var, 8415);
    }

    private final void b() {
        yrd yrdVar = this.b;
        int i = this.c;
        fsd fsdVar = yrdVar.c;
        if (i == 0) {
            fsdVar.G = (byte) 2;
            fsdVar.n = true;
            fsdVar.o = true;
            synchronized (fsdVar.F) {
                for (oid oidVar : yrdVar.c.F) {
                    oidVar.a();
                }
            }
            return;
        }
        fsdVar.G = (byte) 1;
        synchronized (fsdVar.F) {
            for (oid oidVar2 : yrdVar.c.F) {
                kld kldVar = oidVar2.a.e;
                if (kldVar != null) {
                    try {
                        wu2 wu2Var = new wu2(i, null, null);
                        zkd zkdVar = (zkd) kldVar;
                        Parcel R = zkdVar.R();
                        ntd.c(R, wu2Var);
                        zkdVar.V(R, 3);
                    } catch (RemoteException e) {
                        se1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", kld.class.getSimpleName());
                    }
                }
            }
        }
        yrdVar.c.h();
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
                yrd yrdVar = this.b;
                fsd fsdVar = yrdVar.c;
                fsdVar.G = (byte) 3;
                int i = this.c;
                synchronized (fsdVar.F) {
                    for (oid oidVar : yrdVar.c.F) {
                        kld kldVar = oidVar.a.e;
                        if (kldVar != null) {
                            try {
                                zkd zkdVar = (zkd) kldVar;
                                Parcel R = zkdVar.R();
                                R.writeInt(i);
                                zkdVar.V(R, 2);
                            } catch (RemoteException e) {
                                se1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", kld.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
