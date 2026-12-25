package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class l5e implements Runnable {
    public final byte a;
    public final b6e b;
    public final int c;

    public l5e(b6e b6eVar, int i, byte b) {
        this.a = b;
        this.b = b6eVar;
        this.c = i;
    }

    private final void a() {
        b6e b6eVar = this.b;
        i6e i6eVar = b6eVar.c;
        i6eVar.y = -1;
        i6eVar.z = -1;
        i6eVar.u = null;
        i6eVar.v = null;
        i6eVar.w = 0.0d;
        i6eVar.j();
        i6eVar.x = false;
        i6eVar.A = null;
        i6e i6eVar2 = b6eVar.c;
        i6eVar2.G = (byte) 1;
        int i = this.c;
        synchronized (i6eVar2.F) {
            for (ywd ywdVar : b6eVar.c.F) {
                rzd rzdVar = ywdVar.a.e;
                if (rzdVar != null) {
                    try {
                        tx2 tx2Var = new tx2(i, null, null);
                        gzd gzdVar = (gzd) rzdVar;
                        Parcel R = gzdVar.R();
                        r7e.c(R, tx2Var);
                        gzdVar.V(R, 3);
                    } catch (RemoteException e) {
                        pg1.m.a(e, "Unable to call %s on %s.", "onDisconnected", rzd.class.getSimpleName());
                    }
                }
            }
        }
        b6eVar.c.h();
        i6e i6eVar3 = b6eVar.c;
        cl6 cl6Var = mo4.m(i6eVar3.g, i6eVar3.l, "castDeviceControllerListenerKey").b;
        rjf.i(cl6Var, "Key must not be null");
        i6eVar3.c(cl6Var, 8415);
    }

    private final void b() {
        b6e b6eVar = this.b;
        int i = this.c;
        i6e i6eVar = b6eVar.c;
        if (i == 0) {
            i6eVar.G = (byte) 2;
            i6eVar.n = true;
            i6eVar.o = true;
            synchronized (i6eVar.F) {
                for (ywd ywdVar : b6eVar.c.F) {
                    ywdVar.a();
                }
            }
            return;
        }
        i6eVar.G = (byte) 1;
        synchronized (i6eVar.F) {
            for (ywd ywdVar2 : b6eVar.c.F) {
                rzd rzdVar = ywdVar2.a.e;
                if (rzdVar != null) {
                    try {
                        tx2 tx2Var = new tx2(i, null, null);
                        gzd gzdVar = (gzd) rzdVar;
                        Parcel R = gzdVar.R();
                        r7e.c(R, tx2Var);
                        gzdVar.V(R, 3);
                    } catch (RemoteException e) {
                        pg1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", rzd.class.getSimpleName());
                    }
                }
            }
        }
        b6eVar.c.h();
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
                b6e b6eVar = this.b;
                i6e i6eVar = b6eVar.c;
                i6eVar.G = (byte) 3;
                int i = this.c;
                synchronized (i6eVar.F) {
                    for (ywd ywdVar : b6eVar.c.F) {
                        rzd rzdVar = ywdVar.a.e;
                        if (rzdVar != null) {
                            try {
                                gzd gzdVar = (gzd) rzdVar;
                                Parcel R = gzdVar.R();
                                R.writeInt(i);
                                gzdVar.V(R, 2);
                            } catch (RemoteException e) {
                                pg1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", rzd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
