package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class opd implements Runnable {
    public final byte a;
    public final eqd b;
    public final int c;

    public opd(eqd eqdVar, int i, byte b) {
        this.a = b;
        this.b = eqdVar;
        this.c = i;
    }

    private final void a() {
        eqd eqdVar = this.b;
        lqd lqdVar = eqdVar.c;
        lqdVar.y = -1;
        lqdVar.z = -1;
        lqdVar.u = null;
        lqdVar.v = null;
        lqdVar.w = 0.0d;
        lqdVar.j();
        lqdVar.x = false;
        lqdVar.A = null;
        lqd lqdVar2 = eqdVar.c;
        lqdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (lqdVar2.F) {
            for (ugd ugdVar : eqdVar.c.F) {
                qjd qjdVar = ugdVar.a.e;
                if (qjdVar != null) {
                    try {
                        ru2 ru2Var = new ru2(i, null, null);
                        fjd fjdVar = (fjd) qjdVar;
                        Parcel R = fjdVar.R();
                        trd.c(R, ru2Var);
                        fjdVar.V(R, 3);
                    } catch (RemoteException e) {
                        me1.m.a(e, "Unable to call %s on %s.", "onDisconnected", qjd.class.getSimpleName());
                    }
                }
            }
        }
        eqdVar.c.h();
        lqd lqdVar3 = eqdVar.c;
        wb6 wb6Var = zo3.C(lqdVar3.g, lqdVar3.l, "castDeviceControllerListenerKey").b;
        v2f.i(wb6Var, "Key must not be null");
        lqdVar3.c(wb6Var, 8415);
    }

    private final void b() {
        eqd eqdVar = this.b;
        int i = this.c;
        lqd lqdVar = eqdVar.c;
        if (i == 0) {
            lqdVar.G = (byte) 2;
            lqdVar.n = true;
            lqdVar.o = true;
            synchronized (lqdVar.F) {
                for (ugd ugdVar : eqdVar.c.F) {
                    ugdVar.a();
                }
            }
            return;
        }
        lqdVar.G = (byte) 1;
        synchronized (lqdVar.F) {
            for (ugd ugdVar2 : eqdVar.c.F) {
                qjd qjdVar = ugdVar2.a.e;
                if (qjdVar != null) {
                    try {
                        ru2 ru2Var = new ru2(i, null, null);
                        fjd fjdVar = (fjd) qjdVar;
                        Parcel R = fjdVar.R();
                        trd.c(R, ru2Var);
                        fjdVar.V(R, 3);
                    } catch (RemoteException e) {
                        me1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", qjd.class.getSimpleName());
                    }
                }
            }
        }
        eqdVar.c.h();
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
                eqd eqdVar = this.b;
                lqd lqdVar = eqdVar.c;
                lqdVar.G = (byte) 3;
                int i = this.c;
                synchronized (lqdVar.F) {
                    for (ugd ugdVar : eqdVar.c.F) {
                        qjd qjdVar = ugdVar.a.e;
                        if (qjdVar != null) {
                            try {
                                fjd fjdVar = (fjd) qjdVar;
                                Parcel R = fjdVar.R();
                                R.writeInt(i);
                                fjdVar.V(R, 2);
                            } catch (RemoteException e) {
                                me1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", qjd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
