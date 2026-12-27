package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ash extends nif {
    public final AtomicReference c;
    public final lq9 d;

    public ash(rsh rshVar) {
        super((byte) 1);
        this.c = new AtomicReference(rshVar);
        this.d = new lq9(rshVar.i, (byte) 3);
    }

    @Override
    public final void T(vt vtVar, String str, String str2, boolean z) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rshVar.F = vtVar;
        rshVar.T = vtVar.a;
        rshVar.U = str2;
        rshVar.L = str;
        synchronized (rsh.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((rsh) this.c.get()) == null) {
            return;
        }
        synchronized (rsh.Y) {
        }
    }

    @Override
    public final void W(int i) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar != null) {
            rshVar.T = null;
            rshVar.U = null;
            rshVar.D(i);
            if (rshVar.H != null) {
                this.d.post(new yh0(rshVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rshVar.D(i);
    }

    @Override
    public final void Y(fhf fhfVar) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rsh.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new z15(rshVar, fhfVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rshVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((rsh) this.c.get()) == null) {
            return;
        }
        rsh.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(rhf rhfVar) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rsh.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new z15(rshVar, rhfVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        rsh rshVar = null;
        rsh rshVar2 = (rsh) this.c.getAndSet(null);
        if (rshVar2 != null) {
            rshVar2.R = -1;
            rshVar2.S = -1;
            rshVar2.F = null;
            rshVar2.L = null;
            rshVar2.P = 0.0d;
            rshVar2.E();
            rshVar2.M = false;
            rshVar2.Q = null;
            rshVar = rshVar2;
        }
        if (rshVar != null) {
            rsh.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = rshVar.C.get();
                pnf pnfVar = rshVar.k;
                pnfVar.sendMessage(pnfVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rshVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rshVar.C(i, j);
    }

    @Override
    public final void g0() {
        rsh.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        rsh rshVar = (rsh) this.c.get();
        if (rshVar == null) {
            return;
        }
        rsh.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new q12(rshVar, str, str2, false, (byte) 10));
    }
}
