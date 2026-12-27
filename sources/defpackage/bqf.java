package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class bqf implements Runnable {
    public final byte a;
    public final rqf b;
    public final int c;

    public bqf(rqf rqfVar, int i, byte b) {
        this.a = b;
        this.b = rqfVar;
        this.c = i;
    }

    private final void a() {
        rqf rqfVar = this.b;
        yqf yqfVar = rqfVar.c;
        yqfVar.y = -1;
        yqfVar.z = -1;
        yqfVar.u = null;
        yqfVar.v = null;
        yqfVar.w = 0.0d;
        yqfVar.j();
        yqfVar.x = false;
        yqfVar.A = null;
        yqf yqfVar2 = rqfVar.c;
        yqfVar2.G = (byte) 1;
        int i = this.c;
        synchronized (yqfVar2.F) {
            for (ohf ohfVar : rqfVar.c.F) {
                hkf hkfVar = ohfVar.a.e;
                if (hkfVar != null) {
                    try {
                        nx2 nx2Var = new nx2(i, null, null);
                        wjf wjfVar = (wjf) hkfVar;
                        Parcel R = wjfVar.R();
                        hsf.c(R, nx2Var);
                        wjfVar.V(R, 3);
                    } catch (RemoteException e) {
                        lg1.m.a(e, "Unable to call %s on %s.", "onDisconnected", hkf.class.getSimpleName());
                    }
                }
            }
        }
        rqfVar.c.h();
        yqf yqfVar3 = rqfVar.c;
        yk6 yk6Var = hk3.z(yqfVar3.g, yqfVar3.l, "castDeviceControllerListenerKey").b;
        g4h.i(yk6Var, "Key must not be null");
        yqfVar3.c(yk6Var, 8415);
    }

    private final void b() {
        rqf rqfVar = this.b;
        int i = this.c;
        yqf yqfVar = rqfVar.c;
        if (i == 0) {
            yqfVar.G = (byte) 2;
            yqfVar.n = true;
            yqfVar.o = true;
            synchronized (yqfVar.F) {
                for (ohf ohfVar : rqfVar.c.F) {
                    ohfVar.a();
                }
            }
            return;
        }
        yqfVar.G = (byte) 1;
        synchronized (yqfVar.F) {
            for (ohf ohfVar2 : rqfVar.c.F) {
                hkf hkfVar = ohfVar2.a.e;
                if (hkfVar != null) {
                    try {
                        nx2 nx2Var = new nx2(i, null, null);
                        wjf wjfVar = (wjf) hkfVar;
                        Parcel R = wjfVar.R();
                        hsf.c(R, nx2Var);
                        wjfVar.V(R, 3);
                    } catch (RemoteException e) {
                        lg1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", hkf.class.getSimpleName());
                    }
                }
            }
        }
        rqfVar.c.h();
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
                rqf rqfVar = this.b;
                yqf yqfVar = rqfVar.c;
                yqfVar.G = (byte) 3;
                int i = this.c;
                synchronized (yqfVar.F) {
                    for (ohf ohfVar : rqfVar.c.F) {
                        hkf hkfVar = ohfVar.a.e;
                        if (hkfVar != null) {
                            try {
                                wjf wjfVar = (wjf) hkfVar;
                                Parcel R = wjfVar.R();
                                R.writeInt(i);
                                wjfVar.V(R, 2);
                            } catch (RemoteException e) {
                                lg1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", hkf.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
