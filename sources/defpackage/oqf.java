package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class oqf extends wgd {
    public final AtomicReference c;
    public final ud9 d;

    public oqf(frf frfVar) {
        super((byte) 1);
        this.c = new AtomicReference(frfVar);
        this.d = new ud9(frfVar.i, (byte) 3);
    }

    @Override
    public final void T(vr vrVar, String str, String str2, boolean z) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frfVar.F = vrVar;
        frfVar.T = vrVar.a;
        frfVar.U = str2;
        frfVar.L = str;
        synchronized (frf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((frf) this.c.get()) == null) {
            return;
        }
        synchronized (frf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        frf frfVar = (frf) this.c.get();
        if (frfVar != null) {
            frfVar.T = null;
            frfVar.U = null;
            frfVar.D(i);
            if (frfVar.H != null) {
                this.d.post(new qf0(frfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frfVar.D(i);
    }

    @Override
    public final void Y(lfd lfdVar) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new dwd(frfVar, lfdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((frf) this.c.get()) == null) {
            return;
        }
        frf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(xfd xfdVar) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new dwd(frfVar, xfdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        frf frfVar = null;
        frf frfVar2 = (frf) this.c.getAndSet(null);
        if (frfVar2 != null) {
            frfVar2.R = -1;
            frfVar2.S = -1;
            frfVar2.F = null;
            frfVar2.L = null;
            frfVar2.P = 0.0d;
            frfVar2.E();
            frfVar2.M = false;
            frfVar2.Q = null;
            frfVar = frfVar2;
        }
        if (frfVar != null) {
            frf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = frfVar.C.get();
                amd amdVar = frfVar.k;
                amdVar.sendMessage(amdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frfVar.C(i, j);
    }

    @Override
    public final void g0() {
        frf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        frf frfVar = (frf) this.c.get();
        if (frfVar == null) {
            return;
        }
        frf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new jz1(frfVar, str, str2, false, (byte) 10));
    }
}
