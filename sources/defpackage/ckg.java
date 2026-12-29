package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ckg implements Runnable {
    public final byte a;
    public final skg b;
    public final int c;

    public ckg(skg skgVar, int i, byte b) {
        this.a = b;
        this.b = skgVar;
        this.c = i;
    }

    private final void a() {
        skg skgVar = this.b;
        alg algVar = skgVar.c;
        algVar.y = -1;
        algVar.z = -1;
        algVar.u = null;
        algVar.v = null;
        algVar.w = 0.0d;
        algVar.j();
        algVar.x = false;
        algVar.A = null;
        alg algVar2 = skgVar.c;
        algVar2.G = (byte) 1;
        int i = this.c;
        synchronized (algVar2.F) {
            for (obg obgVar : skgVar.c.F) {
                ieg iegVar = obgVar.a.e;
                if (iegVar != null) {
                    try {
                        wu2 wu2Var = new wu2(i, null, null);
                        xdg xdgVar = (xdg) iegVar;
                        Parcel R = xdgVar.R();
                        jmg.c(R, wu2Var);
                        xdgVar.V(R, 3);
                    } catch (RemoteException e) {
                        df1.m.a(e, "Unable to call %s on %s.", "onDisconnected", ieg.class.getSimpleName());
                    }
                }
            }
        }
        skgVar.c.h();
        alg algVar3 = skgVar.c;
        xe6 xe6Var = zd3.q0(algVar3.g, algVar3.l, "castDeviceControllerListenerKey").b;
        ryh.i(xe6Var, "Key must not be null");
        algVar3.c(xe6Var, 8415);
    }

    private final void b() {
        skg skgVar = this.b;
        int i = this.c;
        alg algVar = skgVar.c;
        if (i == 0) {
            algVar.G = (byte) 2;
            algVar.n = true;
            algVar.o = true;
            synchronized (algVar.F) {
                for (obg obgVar : skgVar.c.F) {
                    obgVar.a();
                }
            }
            return;
        }
        algVar.G = (byte) 1;
        synchronized (algVar.F) {
            for (obg obgVar2 : skgVar.c.F) {
                ieg iegVar = obgVar2.a.e;
                if (iegVar != null) {
                    try {
                        wu2 wu2Var = new wu2(i, null, null);
                        xdg xdgVar = (xdg) iegVar;
                        Parcel R = xdgVar.R();
                        jmg.c(R, wu2Var);
                        xdgVar.V(R, 3);
                    } catch (RemoteException e) {
                        df1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", ieg.class.getSimpleName());
                    }
                }
            }
        }
        skgVar.c.h();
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
                skg skgVar = this.b;
                alg algVar = skgVar.c;
                algVar.G = (byte) 3;
                int i = this.c;
                synchronized (algVar.F) {
                    for (obg obgVar : skgVar.c.F) {
                        ieg iegVar = obgVar.a.e;
                        if (iegVar != null) {
                            try {
                                xdg xdgVar = (xdg) iegVar;
                                Parcel R = xdgVar.R();
                                R.writeInt(i);
                                xdgVar.V(R, 2);
                            } catch (RemoteException e) {
                                df1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", ieg.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
