package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class igg implements Runnable {
    public final byte a;
    public final ygg b;
    public final int c;

    public igg(ygg yggVar, int i, byte b) {
        this.a = b;
        this.b = yggVar;
        this.c = i;
    }

    private final void a() {
        ygg yggVar = this.b;
        ghg ghgVar = yggVar.c;
        ghgVar.y = -1;
        ghgVar.z = -1;
        ghgVar.u = null;
        ghgVar.v = null;
        ghgVar.w = 0.0d;
        ghgVar.j();
        ghgVar.x = false;
        ghgVar.A = null;
        ghg ghgVar2 = yggVar.c;
        ghgVar2.G = (byte) 1;
        int i = this.c;
        synchronized (ghgVar2.F) {
            for (u7g u7gVar : yggVar.c.F) {
                oag oagVar = u7gVar.a.e;
                if (oagVar != null) {
                    try {
                        vu2 vu2Var = new vu2(i, null, null);
                        dag dagVar = (dag) oagVar;
                        Parcel R = dagVar.R();
                        pig.c(R, vu2Var);
                        dagVar.V(R, 3);
                    } catch (RemoteException e) {
                        cf1.m.a(e, "Unable to call %s on %s.", "onDisconnected", oag.class.getSimpleName());
                    }
                }
            }
        }
        yggVar.c.h();
        ghg ghgVar3 = yggVar.c;
        te6 te6Var = yd3.s0(ghgVar3.g, ghgVar3.l, "castDeviceControllerListenerKey").b;
        dvh.i(te6Var, "Key must not be null");
        ghgVar3.c(te6Var, 8415);
    }

    private final void b() {
        ygg yggVar = this.b;
        int i = this.c;
        ghg ghgVar = yggVar.c;
        if (i == 0) {
            ghgVar.G = (byte) 2;
            ghgVar.n = true;
            ghgVar.o = true;
            synchronized (ghgVar.F) {
                for (u7g u7gVar : yggVar.c.F) {
                    u7gVar.a();
                }
            }
            return;
        }
        ghgVar.G = (byte) 1;
        synchronized (ghgVar.F) {
            for (u7g u7gVar2 : yggVar.c.F) {
                oag oagVar = u7gVar2.a.e;
                if (oagVar != null) {
                    try {
                        vu2 vu2Var = new vu2(i, null, null);
                        dag dagVar = (dag) oagVar;
                        Parcel R = dagVar.R();
                        pig.c(R, vu2Var);
                        dagVar.V(R, 3);
                    } catch (RemoteException e) {
                        cf1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", oag.class.getSimpleName());
                    }
                }
            }
        }
        yggVar.c.h();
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
                ygg yggVar = this.b;
                ghg ghgVar = yggVar.c;
                ghgVar.G = (byte) 3;
                int i = this.c;
                synchronized (ghgVar.F) {
                    for (u7g u7gVar : yggVar.c.F) {
                        oag oagVar = u7gVar.a.e;
                        if (oagVar != null) {
                            try {
                                dag dagVar = (dag) oagVar;
                                Parcel R = dagVar.R();
                                R.writeInt(i);
                                dagVar.V(R, 2);
                            } catch (RemoteException e) {
                                cf1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", oag.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
