package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ixd implements Runnable {
    public final byte a;
    public final yxd b;
    public final int c;

    public ixd(yxd yxdVar, int i, byte b) {
        this.a = b;
        this.b = yxdVar;
        this.c = i;
    }

    private final void a() {
        yxd yxdVar = this.b;
        fyd fydVar = yxdVar.c;
        fydVar.y = -1;
        fydVar.z = -1;
        fydVar.u = null;
        fydVar.v = null;
        fydVar.w = 0.0d;
        fydVar.j();
        fydVar.x = false;
        fydVar.A = null;
        fyd fydVar2 = yxdVar.c;
        fydVar2.G = (byte) 1;
        int i = this.c;
        synchronized (fydVar2.F) {
            for (ood oodVar : yxdVar.c.F) {
                krd krdVar = oodVar.a.e;
                if (krdVar != null) {
                    try {
                        kv2 kv2Var = new kv2(i, null, null);
                        zqd zqdVar = (zqd) krdVar;
                        Parcel R = zqdVar.R();
                        ozd.c(R, kv2Var);
                        zqdVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onDisconnected", krd.class.getSimpleName());
                    }
                }
            }
        }
        yxdVar.c.h();
        fyd fydVar3 = yxdVar.c;
        df6 df6Var = zd3.B0(fydVar3.g, fydVar3.l, "castDeviceControllerListenerKey").b;
        saf.i(df6Var, "Key must not be null");
        fydVar3.c(df6Var, 8415);
    }

    private final void b() {
        yxd yxdVar = this.b;
        int i = this.c;
        fyd fydVar = yxdVar.c;
        if (i == 0) {
            fydVar.G = (byte) 2;
            fydVar.n = true;
            fydVar.o = true;
            synchronized (fydVar.F) {
                for (ood oodVar : yxdVar.c.F) {
                    oodVar.a();
                }
            }
            return;
        }
        fydVar.G = (byte) 1;
        synchronized (fydVar.F) {
            for (ood oodVar2 : yxdVar.c.F) {
                krd krdVar = oodVar2.a.e;
                if (krdVar != null) {
                    try {
                        kv2 kv2Var = new kv2(i, null, null);
                        zqd zqdVar = (zqd) krdVar;
                        Parcel R = zqdVar.R();
                        ozd.c(R, kv2Var);
                        zqdVar.V(R, 3);
                    } catch (RemoteException e) {
                        we1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", krd.class.getSimpleName());
                    }
                }
            }
        }
        yxdVar.c.h();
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
                yxd yxdVar = this.b;
                fyd fydVar = yxdVar.c;
                fydVar.G = (byte) 3;
                int i = this.c;
                synchronized (fydVar.F) {
                    for (ood oodVar : yxdVar.c.F) {
                        krd krdVar = oodVar.a.e;
                        if (krdVar != null) {
                            try {
                                zqd zqdVar = (zqd) krdVar;
                                Parcel R = zqdVar.R();
                                R.writeInt(i);
                                zqdVar.V(R, 2);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", krd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
