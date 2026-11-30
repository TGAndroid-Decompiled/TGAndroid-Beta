package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class rld implements Runnable {
    public final byte a;
    public final hmd b;
    public final int c;

    public rld(hmd hmdVar, int i, byte b) {
        this.a = b;
        this.b = hmdVar;
        this.c = i;
    }

    private final void a() {
        hmd hmdVar = this.b;
        omd omdVar = hmdVar.c;
        omdVar.y = -1;
        omdVar.z = -1;
        omdVar.u = null;
        omdVar.v = null;
        omdVar.w = 0.0d;
        omdVar.j();
        omdVar.x = false;
        omdVar.A = null;
        omd omdVar2 = hmdVar.c;
        omdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (omdVar2.F) {
            for (zcd zcdVar : hmdVar.c.F) {
                vfd vfdVar = zcdVar.a.e;
                if (vfdVar != null) {
                    try {
                        ft2 ft2Var = new ft2(i, null, null);
                        kfd kfdVar = (kfd) vfdVar;
                        Parcel R = kfdVar.R();
                        xnd.c(R, ft2Var);
                        kfdVar.V(R, 3);
                    } catch (RemoteException e) {
                        od1.m.a(e, "Unable to call %s on %s.", "onDisconnected", vfd.class.getSimpleName());
                    }
                }
            }
        }
        hmdVar.c.h();
        omd omdVar3 = hmdVar.c;
        b96 b96Var = jj3.T(omdVar3.g, omdVar3.l, "castDeviceControllerListenerKey").b;
        vye.i(b96Var, "Key must not be null");
        omdVar3.c(b96Var, 8415);
    }

    private final void b() {
        hmd hmdVar = this.b;
        int i = this.c;
        omd omdVar = hmdVar.c;
        if (i == 0) {
            omdVar.G = (byte) 2;
            omdVar.n = true;
            omdVar.o = true;
            synchronized (omdVar.F) {
                for (zcd zcdVar : hmdVar.c.F) {
                    zcdVar.a();
                }
            }
            return;
        }
        omdVar.G = (byte) 1;
        synchronized (omdVar.F) {
            for (zcd zcdVar2 : hmdVar.c.F) {
                vfd vfdVar = zcdVar2.a.e;
                if (vfdVar != null) {
                    try {
                        ft2 ft2Var = new ft2(i, null, null);
                        kfd kfdVar = (kfd) vfdVar;
                        Parcel R = kfdVar.R();
                        xnd.c(R, ft2Var);
                        kfdVar.V(R, 3);
                    } catch (RemoteException e) {
                        od1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", vfd.class.getSimpleName());
                    }
                }
            }
        }
        hmdVar.c.h();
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
                hmd hmdVar = this.b;
                omd omdVar = hmdVar.c;
                omdVar.G = (byte) 3;
                int i = this.c;
                synchronized (omdVar.F) {
                    for (zcd zcdVar : hmdVar.c.F) {
                        vfd vfdVar = zcdVar.a.e;
                        if (vfdVar != null) {
                            try {
                                kfd kfdVar = (kfd) vfdVar;
                                Parcel R = kfdVar.R();
                                R.writeInt(i);
                                kfdVar.V(R, 2);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", vfd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
