package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class mpf extends tfd {
    public final AtomicReference c;
    public final qc9 d;

    public mpf(dqf dqfVar) {
        super((byte) 1);
        this.c = new AtomicReference(dqfVar);
        this.d = new qc9(dqfVar.i, (byte) 3);
    }

    @Override
    public final void T(wr wrVar, String str, String str2, boolean z) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqfVar.F = wrVar;
        dqfVar.T = wrVar.a;
        dqfVar.U = str2;
        dqfVar.L = str;
        synchronized (dqf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((dqf) this.c.get()) == null) {
            return;
        }
        synchronized (dqf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar != null) {
            dqfVar.T = null;
            dqfVar.U = null;
            dqfVar.D(i);
            if (dqfVar.H != null) {
                this.d.post(new gf0(dqfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqfVar.D(i);
    }

    @Override
    public final void Y(ied iedVar) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new avd(dqfVar, iedVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((dqf) this.c.get()) == null) {
            return;
        }
        dqf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(ued uedVar) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new avd(dqfVar, uedVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        dqf dqfVar = null;
        dqf dqfVar2 = (dqf) this.c.getAndSet(null);
        if (dqfVar2 != null) {
            dqfVar2.R = -1;
            dqfVar2.S = -1;
            dqfVar2.F = null;
            dqfVar2.L = null;
            dqfVar2.P = 0.0d;
            dqfVar2.E();
            dqfVar2.M = false;
            dqfVar2.Q = null;
            dqfVar = dqfVar2;
        }
        if (dqfVar != null) {
            dqf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = dqfVar.C.get();
                xkd xkdVar = dqfVar.k;
                xkdVar.sendMessage(xkdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqfVar.C(i, j);
    }

    @Override
    public final void g0() {
        dqf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        dqf dqfVar = (dqf) this.c.get();
        if (dqfVar == null) {
            return;
        }
        dqf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new xy1(dqfVar, str, str2, false, (byte) 11));
    }
}
