package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class unf extends bed {
    public final AtomicReference c;
    public final jb9 d;

    public unf(lof lofVar) {
        super((byte) 1);
        this.c = new AtomicReference(lofVar);
        this.d = new jb9(lofVar.i, (byte) 3);
    }

    @Override
    public final void T(wr wrVar, String str, String str2, boolean z) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lofVar.F = wrVar;
        lofVar.T = wrVar.a;
        lofVar.U = str2;
        lofVar.L = str;
        synchronized (lof.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((lof) this.c.get()) == null) {
            return;
        }
        synchronized (lof.Y) {
        }
    }

    @Override
    public final void W(int i) {
        lof lofVar = (lof) this.c.get();
        if (lofVar != null) {
            lofVar.T = null;
            lofVar.U = null;
            lofVar.D(i);
            if (lofVar.H != null) {
                this.d.post(new gf0(lofVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lofVar.D(i);
    }

    @Override
    public final void Y(qcd qcdVar) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lof.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new ftd(lofVar, qcdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lofVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((lof) this.c.get()) == null) {
            return;
        }
        lof.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(cdd cddVar) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lof.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new ftd(lofVar, cddVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        lof lofVar = null;
        lof lofVar2 = (lof) this.c.getAndSet(null);
        if (lofVar2 != null) {
            lofVar2.R = -1;
            lofVar2.S = -1;
            lofVar2.F = null;
            lofVar2.L = null;
            lofVar2.P = 0.0d;
            lofVar2.E();
            lofVar2.M = false;
            lofVar2.Q = null;
            lofVar = lofVar2;
        }
        if (lofVar != null) {
            lof.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = lofVar.C.get();
                fjd fjdVar = lofVar.k;
                fjdVar.sendMessage(fjdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lofVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lofVar.C(i, j);
    }

    @Override
    public final void g0() {
        lof.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        lof lofVar = (lof) this.c.get();
        if (lofVar == null) {
            return;
        }
        lof.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new xy1(lofVar, str, str2, false, (byte) 11));
    }
}
