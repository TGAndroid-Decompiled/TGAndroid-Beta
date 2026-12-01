package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class lqf extends tgd {
    public final AtomicReference c;
    public final rd9 d;

    public lqf(crf crfVar) {
        super((byte) 1);
        this.c = new AtomicReference(crfVar);
        this.d = new rd9(crfVar.i, (byte) 3);
    }

    @Override
    public final void T(vr vrVar, String str, String str2, boolean z) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crfVar.F = vrVar;
        crfVar.T = vrVar.a;
        crfVar.U = str2;
        crfVar.L = str;
        synchronized (crf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((crf) this.c.get()) == null) {
            return;
        }
        synchronized (crf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        crf crfVar = (crf) this.c.get();
        if (crfVar != null) {
            crfVar.T = null;
            crfVar.U = null;
            crfVar.D(i);
            if (crfVar.H != null) {
                this.d.post(new qf0(crfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crfVar.D(i);
    }

    @Override
    public final void Y(ifd ifdVar) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new awd(crfVar, ifdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((crf) this.c.get()) == null) {
            return;
        }
        crf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(ufd ufdVar) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new awd(crfVar, ufdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        crf crfVar = null;
        crf crfVar2 = (crf) this.c.getAndSet(null);
        if (crfVar2 != null) {
            crfVar2.R = -1;
            crfVar2.S = -1;
            crfVar2.F = null;
            crfVar2.L = null;
            crfVar2.P = 0.0d;
            crfVar2.E();
            crfVar2.M = false;
            crfVar2.Q = null;
            crfVar = crfVar2;
        }
        if (crfVar != null) {
            crf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = crfVar.C.get();
                xld xldVar = crfVar.k;
                xldVar.sendMessage(xldVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crfVar.C(i, j);
    }

    @Override
    public final void g0() {
        crf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        crf crfVar = (crf) this.c.get();
        if (crfVar == null) {
            return;
        }
        crf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new jz1(crfVar, str, str2, false, (byte) 10));
    }
}
