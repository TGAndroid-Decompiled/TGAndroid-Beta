package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class asd implements Runnable {
    public final byte a;
    public final qsd b;
    public final int c;

    public asd(qsd qsdVar, int i, byte b) {
        this.a = b;
        this.b = qsdVar;
        this.c = i;
    }

    private final void a() {
        qsd qsdVar = this.b;
        xsd xsdVar = qsdVar.c;
        xsdVar.y = -1;
        xsdVar.z = -1;
        xsdVar.u = null;
        xsdVar.v = null;
        xsdVar.w = 0.0d;
        xsdVar.j();
        xsdVar.x = false;
        xsdVar.A = null;
        xsd xsdVar2 = qsdVar.c;
        xsdVar2.G = (byte) 1;
        int i = this.c;
        synchronized (xsdVar2.F) {
            for (hjd hjdVar : qsdVar.c.F) {
                dmd dmdVar = hjdVar.a.e;
                if (dmdVar != null) {
                    try {
                        bv2 bv2Var = new bv2(i, null, null);
                        sld sldVar = (sld) dmdVar;
                        Parcel R = sldVar.R();
                        fud.c(R, bv2Var);
                        sldVar.V(R, 3);
                    } catch (RemoteException e) {
                        xe1.m.a(e, "Unable to call %s on %s.", "onDisconnected", dmd.class.getSimpleName());
                    }
                }
            }
        }
        qsdVar.c.h();
        xsd xsdVar3 = qsdVar.c;
        rd6 rd6Var = cv4.Z(xsdVar3.g, xsdVar3.l, "castDeviceControllerListenerKey").b;
        o5f.i(rd6Var, "Key must not be null");
        xsdVar3.c(rd6Var, 8415);
    }

    private final void b() {
        qsd qsdVar = this.b;
        int i = this.c;
        xsd xsdVar = qsdVar.c;
        if (i == 0) {
            xsdVar.G = (byte) 2;
            xsdVar.n = true;
            xsdVar.o = true;
            synchronized (xsdVar.F) {
                for (hjd hjdVar : qsdVar.c.F) {
                    hjdVar.a();
                }
            }
            return;
        }
        xsdVar.G = (byte) 1;
        synchronized (xsdVar.F) {
            for (hjd hjdVar2 : qsdVar.c.F) {
                dmd dmdVar = hjdVar2.a.e;
                if (dmdVar != null) {
                    try {
                        bv2 bv2Var = new bv2(i, null, null);
                        sld sldVar = (sld) dmdVar;
                        Parcel R = sldVar.R();
                        fud.c(R, bv2Var);
                        sldVar.V(R, 3);
                    } catch (RemoteException e) {
                        xe1.m.a(e, "Unable to call %s on %s.", "onConnectionFailed", dmd.class.getSimpleName());
                    }
                }
            }
        }
        qsdVar.c.h();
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
                qsd qsdVar = this.b;
                xsd xsdVar = qsdVar.c;
                xsdVar.G = (byte) 3;
                int i = this.c;
                synchronized (xsdVar.F) {
                    for (hjd hjdVar : qsdVar.c.F) {
                        dmd dmdVar = hjdVar.a.e;
                        if (dmdVar != null) {
                            try {
                                sld sldVar = (sld) dmdVar;
                                Parcel R = sldVar.R();
                                R.writeInt(i);
                                sldVar.V(R, 2);
                            } catch (RemoteException e) {
                                xe1.m.a(e, "Unable to call %s on %s.", "onConnectionSuspended", dmd.class.getSimpleName());
                            }
                        }
                    }
                }
                return;
        }
    }
}
