package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class npd implements Runnable {
    public final byte a;
    public final dqd b;
    public final int c;

    public npd(dqd dqdVar, int i, byte b) {
        this.a = b;
        this.b = dqdVar;
        this.c = i;
    }

    private final void a() {
        dqd dqdVar = this.b;
        kqd kqdVar = dqdVar.c;
        kqdVar.y = -1;
        kqdVar.z = -1;
        kqdVar.u = null;
        kqdVar.v = null;
        kqdVar.w = 0.0d;
        kqdVar.j();
        kqdVar.x = false;
        kqdVar.A = null;
        kqd kqdVar2 = dqdVar.c;
        kqdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (kqdVar2.F) {
            for (tgd tgdVar : dqdVar.c.F) {
                pjd pjdVar = tgdVar.a.e;
                if (pjdVar != null) {
                    try {
                        ru2 ru2Var = new ru2(i, null, null);
                        ejd ejdVar = (ejd) pjdVar;
                        Parcel R = ejdVar.R();
                        srd.c(R, ru2Var);
                        ejdVar.V(R, 3);
                    } catch (RemoteException e) {
                        me1.m.a(e, "Unable to call %s on %s.", "onDisconnected", pjd.class.getSimpleName());
                    }
                }
            }
        }
        dqdVar.c.h();
        kqd kqdVar3 = dqdVar.c;
        vb6 vb6Var = zo3.C(kqdVar3.g, kqdVar3.l, "castDeviceControllerListenerKey").b;
        u2f.i(vb6Var, "Key must not be null");
        kqdVar3.c(vb6Var, 8415);
    }

    private final void b() {
        dqd dqdVar = this.b;
        int i = this.c;
        kqd kqdVar = dqdVar.c;
        if (i == 0) {
            kqdVar.G = (byte) 2;
            kqdVar.n = true;
            kqdVar.o = true;
            synchronized (kqdVar.F) {
                for (tgd tgdVar : dqdVar.c.F) {
                    tgdVar.a();
                }
            }
            return;
        }
        kqdVar.G = (byte) 1;
        synchronized (kqdVar.F) {
            for (tgd tgdVar2 : dqdVar.c.F) {
                pjd pjdVar = tgdVar2.a.e;
                if (pjdVar != null) {
                    try {
                        ru2 ru2Var = new ru2(i, null, null);
                        ejd ejdVar = (ejd) pjdVar;
                        Parcel R = ejdVar.R();
                        srd.c(R, ru2Var);
                        ejdVar.V(R, 3);
                    } catch (RemoteException e) {
                        me1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", pjd.class.getSimpleName());
                    }
                }
            }
        }
        dqdVar.c.h();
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
                dqd dqdVar = this.b;
                kqd kqdVar = dqdVar.c;
                kqdVar.G = (byte) 3;
                int i = this.c;
                synchronized (kqdVar.F) {
                    for (tgd tgdVar : dqdVar.c.F) {
                        pjd pjdVar = tgdVar.a.e;
                        if (pjdVar != null) {
                            try {
                                ejd ejdVar = (ejd) pjdVar;
                                Parcel R = ejdVar.R();
                                R.writeInt(i);
                                ejdVar.V(R, 2);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", pjd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
