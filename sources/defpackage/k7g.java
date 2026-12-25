package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class k7g extends xxd {
    public final AtomicReference c;
    public final rp9 d;

    public k7g(b8g b8gVar) {
        super((byte) 1);
        this.c = new AtomicReference(b8gVar);
        this.d = new rp9(b8gVar.i, (byte) 3);
    }

    @Override
    public final void T(xt xtVar, String str, String str2, boolean z) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8gVar.F = xtVar;
        b8gVar.T = xtVar.a;
        b8gVar.U = str2;
        b8gVar.L = str;
        synchronized (b8g.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((b8g) this.c.get()) == null) {
            return;
        }
        synchronized (b8g.Y) {
        }
    }

    @Override
    public final void W(int i) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar != null) {
            b8gVar.T = null;
            b8gVar.U = null;
            b8gVar.D(i);
            if (b8gVar.H != null) {
                this.d.post(new bi0(b8gVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8gVar.D(i);
    }

    @Override
    public final void Y(pwd pwdVar) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8g.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new d25(b8gVar, pwdVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8gVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((b8g) this.c.get()) == null) {
            return;
        }
        b8g.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(bxd bxdVar) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8g.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new d25(b8gVar, bxdVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        b8g b8gVar = null;
        b8g b8gVar2 = (b8g) this.c.getAndSet(null);
        if (b8gVar2 != null) {
            b8gVar2.R = -1;
            b8gVar2.S = -1;
            b8gVar2.F = null;
            b8gVar2.L = null;
            b8gVar2.P = 0.0d;
            b8gVar2.E();
            b8gVar2.M = false;
            b8gVar2.Q = null;
            b8gVar = b8gVar2;
        }
        if (b8gVar != null) {
            b8g.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = b8gVar.C.get();
                z2e z2eVar = b8gVar.k;
                z2eVar.sendMessage(z2eVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8gVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8gVar.C(i, j);
    }

    @Override
    public final void g0() {
        b8g.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        b8g b8gVar = (b8g) this.c.get();
        if (b8gVar == null) {
            return;
        }
        b8g.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new v12(b8gVar, str, str2, false, (byte) 10));
    }
}
