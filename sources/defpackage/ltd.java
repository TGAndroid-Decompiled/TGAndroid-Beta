package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ltd implements Runnable {
    public final byte a;
    public final bud b;
    public final int c;

    public ltd(bud budVar, int i, byte b) {
        this.a = b;
        this.b = budVar;
        this.c = i;
    }

    private final void a() {
        bud budVar = this.b;
        iud iudVar = budVar.c;
        iudVar.y = -1;
        iudVar.z = -1;
        iudVar.u = null;
        iudVar.v = null;
        iudVar.w = 0.0d;
        iudVar.j();
        iudVar.x = false;
        iudVar.A = null;
        iud iudVar2 = budVar.c;
        iudVar2.G = (byte) 1;
        int i = this.c;
        synchronized (iudVar2.F) {
            for (tkd tkdVar : budVar.c.F) {
                pnd pndVar = tkdVar.a.e;
                if (pndVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        end endVar = (end) pndVar;
                        Parcel R = endVar.R();
                        qvd.c(R, mv2Var);
                        endVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onDisconnected", pnd.class.getSimpleName());
                    }
                }
            }
        }
        budVar.c.h();
        iud iudVar3 = budVar.c;
        me6 me6Var = t64.j0(iudVar3.g, iudVar3.l, "castDeviceControllerListenerKey").b;
        z6f.i(me6Var, "Key must not be null");
        iudVar3.c(me6Var, 8415);
    }

    private final void b() {
        bud budVar = this.b;
        int i = this.c;
        iud iudVar = budVar.c;
        if (i == 0) {
            iudVar.G = (byte) 2;
            iudVar.n = true;
            iudVar.o = true;
            synchronized (iudVar.F) {
                for (tkd tkdVar : budVar.c.F) {
                    tkdVar.a();
                }
            }
            return;
        }
        iudVar.G = (byte) 1;
        synchronized (iudVar.F) {
            for (tkd tkdVar2 : budVar.c.F) {
                pnd pndVar = tkdVar2.a.e;
                if (pndVar != null) {
                    try {
                        mv2 mv2Var = new mv2(i, null, null);
                        end endVar = (end) pndVar;
                        Parcel R = endVar.R();
                        qvd.c(R, mv2Var);
                        endVar.V(R, 3);
                    } catch (RemoteException e) {
                        af1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", pnd.class.getSimpleName());
                    }
                }
            }
        }
        budVar.c.h();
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
                bud budVar = this.b;
                iud iudVar = budVar.c;
                iudVar.G = (byte) 3;
                int i = this.c;
                synchronized (iudVar.F) {
                    for (tkd tkdVar : budVar.c.F) {
                        pnd pndVar = tkdVar.a.e;
                        if (pndVar != null) {
                            try {
                                end endVar = (end) pndVar;
                                Parcel R = endVar.R();
                                R.writeInt(i);
                                endVar.V(R, 2);
                            } catch (RemoteException e) {
                                af1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", pnd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
