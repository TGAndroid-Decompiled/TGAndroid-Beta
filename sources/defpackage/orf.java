package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class orf extends vhd {
    public final AtomicReference c;
    public final ke9 d;

    public orf(fsf fsfVar) {
        super((byte) 1);
        this.c = new AtomicReference(fsfVar);
        this.d = new ke9(fsfVar.i, (byte) 3);
    }

    @Override
    public final void T(is isVar, String str, String str2, boolean z) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsfVar.F = isVar;
        fsfVar.T = isVar.a;
        fsfVar.U = str2;
        fsfVar.L = str;
        synchronized (fsf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((fsf) this.c.get()) == null) {
            return;
        }
        synchronized (fsf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar != null) {
            fsfVar.T = null;
            fsfVar.U = null;
            fsfVar.D(i);
            if (fsfVar.H != null) {
                this.d.post(new dg0(fsfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsfVar.D(i);
    }

    @Override
    public final void Y(kgd kgdVar) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new cxd(fsfVar, kgdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((fsf) this.c.get()) == null) {
            return;
        }
        fsf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(wgd wgdVar) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new cxd(fsfVar, wgdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        fsf fsfVar = null;
        fsf fsfVar2 = (fsf) this.c.getAndSet(null);
        if (fsfVar2 != null) {
            fsfVar2.R = -1;
            fsfVar2.S = -1;
            fsfVar2.F = null;
            fsfVar2.L = null;
            fsfVar2.P = 0.0d;
            fsfVar2.E();
            fsfVar2.M = false;
            fsfVar2.Q = null;
            fsfVar = fsfVar2;
        }
        if (fsfVar != null) {
            fsf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = fsfVar.C.get();
                and andVar = fsfVar.k;
                andVar.sendMessage(andVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsfVar.C(i, j);
    }

    @Override
    public final void g0() {
        fsf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        fsf fsfVar = (fsf) this.c.get();
        if (fsfVar == null) {
            return;
        }
        fsf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new wz1(fsfVar, str, str2, false, (byte) 10));
    }
}
