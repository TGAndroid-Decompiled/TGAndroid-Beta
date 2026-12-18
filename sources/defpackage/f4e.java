package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class f4e implements Runnable {
    public final byte a;
    public final v4e b;
    public final int c;

    public f4e(v4e v4eVar, int i, byte b) {
        this.a = b;
        this.b = v4eVar;
        this.c = i;
    }

    private final void a() {
        v4e v4eVar = this.b;
        c5e c5eVar = v4eVar.c;
        c5eVar.y = -1;
        c5eVar.z = -1;
        c5eVar.u = null;
        c5eVar.v = null;
        c5eVar.w = 0.0d;
        c5eVar.j();
        c5eVar.x = false;
        c5eVar.A = null;
        c5e c5eVar2 = v4eVar.c;
        c5eVar2.G = (byte) 1;
        int i = this.c;
        synchronized (c5eVar2.F) {
            for (tvd tvdVar : v4eVar.c.F) {
                myd mydVar = tvdVar.a.e;
                if (mydVar != null) {
                    try {
                        sw2 sw2Var = new sw2(i, null, null);
                        byd bydVar = (byd) mydVar;
                        Parcel R = bydVar.R();
                        l6e.c(R, sw2Var);
                        bydVar.V(R, 3);
                    } catch (RemoteException e) {
                        rf1.m.a(e, "Unable to call %s on %s.", "onDisconnected", myd.class.getSimpleName());
                    }
                }
            }
        }
        v4eVar.c.h();
        c5e c5eVar3 = v4eVar.c;
        vj6 vj6Var = kn4.o(c5eVar3.g, c5eVar3.l, "castDeviceControllerListenerKey").b;
        mif.i(vj6Var, "Key must not be null");
        c5eVar3.c(vj6Var, 8415);
    }

    private final void b() {
        v4e v4eVar = this.b;
        int i = this.c;
        c5e c5eVar = v4eVar.c;
        if (i == 0) {
            c5eVar.G = (byte) 2;
            c5eVar.n = true;
            c5eVar.o = true;
            synchronized (c5eVar.F) {
                for (tvd tvdVar : v4eVar.c.F) {
                    tvdVar.a();
                }
            }
            return;
        }
        c5eVar.G = (byte) 1;
        synchronized (c5eVar.F) {
            for (tvd tvdVar2 : v4eVar.c.F) {
                myd mydVar = tvdVar2.a.e;
                if (mydVar != null) {
                    try {
                        sw2 sw2Var = new sw2(i, null, null);
                        byd bydVar = (byd) mydVar;
                        Parcel R = bydVar.R();
                        l6e.c(R, sw2Var);
                        bydVar.V(R, 3);
                    } catch (RemoteException e) {
                        rf1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", myd.class.getSimpleName());
                    }
                }
            }
        }
        v4eVar.c.h();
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
                v4e v4eVar = this.b;
                c5e c5eVar = v4eVar.c;
                c5eVar.G = (byte) 3;
                int i = this.c;
                synchronized (c5eVar.F) {
                    for (tvd tvdVar : v4eVar.c.F) {
                        myd mydVar = tvdVar.a.e;
                        if (mydVar != null) {
                            try {
                                byd bydVar = (byd) mydVar;
                                Parcel R = bydVar.R();
                                R.writeInt(i);
                                bydVar.V(R, 2);
                            } catch (RemoteException e) {
                                rf1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", myd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
