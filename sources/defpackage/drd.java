package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class drd implements Runnable {
    public final byte a;
    public final trd b;
    public final int c;

    public drd(trd trdVar, int i, byte b) {
        this.a = b;
        this.b = trdVar;
        this.c = i;
    }

    private final void a() {
        trd trdVar = this.b;
        asd asdVar = trdVar.c;
        asdVar.y = -1;
        asdVar.z = -1;
        asdVar.u = null;
        asdVar.v = null;
        asdVar.w = 0.0d;
        asdVar.j();
        asdVar.x = false;
        asdVar.A = null;
        asd asdVar2 = trdVar.c;
        asdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (asdVar2.F) {
            for (iid iidVar : trdVar.c.F) {
                fld fldVar = iidVar.a.e;
                if (fldVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ukd ukdVar = (ukd) fldVar;
                        Parcel R = ukdVar.R();
                        itd.c(R, su2Var);
                        ukdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onDisconnected", fld.class.getSimpleName());
                    }
                }
            }
        }
        trdVar.c.h();
        asd asdVar3 = trdVar.c;
        hc6 hc6Var = ap3.u(asdVar3.g, asdVar3.l, "castDeviceControllerListenerKey").b;
        n4f.i(hc6Var, "Key must not be null");
        asdVar3.c(hc6Var, 8415);
    }

    private final void b() {
        trd trdVar = this.b;
        int i = this.c;
        asd asdVar = trdVar.c;
        if (i == 0) {
            asdVar.G = (byte) 2;
            asdVar.n = true;
            asdVar.o = true;
            synchronized (asdVar.F) {
                for (iid iidVar : trdVar.c.F) {
                    iidVar.a();
                }
            }
            return;
        }
        asdVar.G = (byte) 1;
        synchronized (asdVar.F) {
            for (iid iidVar2 : trdVar.c.F) {
                fld fldVar = iidVar2.a.e;
                if (fldVar != null) {
                    try {
                        su2 su2Var = new su2(i, null, null);
                        ukd ukdVar = (ukd) fldVar;
                        Parcel R = ukdVar.R();
                        itd.c(R, su2Var);
                        ukdVar.V(R, 3);
                    } catch (RemoteException e) {
                        ne1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", fld.class.getSimpleName());
                    }
                }
            }
        }
        trdVar.c.h();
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
                trd trdVar = this.b;
                asd asdVar = trdVar.c;
                asdVar.G = (byte) 3;
                int i = this.c;
                synchronized (asdVar.F) {
                    for (iid iidVar : trdVar.c.F) {
                        fld fldVar = iidVar.a.e;
                        if (fldVar != null) {
                            try {
                                ukd ukdVar = (ukd) fldVar;
                                Parcel R = ukdVar.R();
                                R.writeInt(i);
                                ukdVar.V(R, 2);
                            } catch (RemoteException e) {
                                ne1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", fld.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
