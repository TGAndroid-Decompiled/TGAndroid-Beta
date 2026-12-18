package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class h6g extends swd {
    public final AtomicReference c;
    public final yo9 d;

    public h6g(y6g y6gVar) {
        super((byte) 1);
        this.c = new AtomicReference(y6gVar);
        this.d = new yo9(y6gVar.i, (byte) 3);
    }

    @Override
    public final void T(ws wsVar, String str, String str2, boolean z) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6gVar.F = wsVar;
        y6gVar.T = wsVar.a;
        y6gVar.U = str2;
        y6gVar.L = str;
        synchronized (y6g.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((y6g) this.c.get()) == null) {
            return;
        }
        synchronized (y6g.Y) {
        }
    }

    @Override
    public final void W(int i) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar != null) {
            y6gVar.T = null;
            y6gVar.U = null;
            y6gVar.D(i);
            if (y6gVar.H != null) {
                this.d.post(new ah0(y6gVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6gVar.D(i);
    }

    @Override
    public final void Y(kvd kvdVar) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6g.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new a15(y6gVar, kvdVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6gVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((y6g) this.c.get()) == null) {
            return;
        }
        y6g.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(wvd wvdVar) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6g.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new a15(y6gVar, wvdVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        y6g y6gVar = null;
        y6g y6gVar2 = (y6g) this.c.getAndSet(null);
        if (y6gVar2 != null) {
            y6gVar2.R = -1;
            y6gVar2.S = -1;
            y6gVar2.F = null;
            y6gVar2.L = null;
            y6gVar2.P = 0.0d;
            y6gVar2.E();
            y6gVar2.M = false;
            y6gVar2.Q = null;
            y6gVar = y6gVar2;
        }
        if (y6gVar != null) {
            y6g.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = y6gVar.C.get();
                u1e u1eVar = y6gVar.k;
                u1eVar.sendMessage(u1eVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6gVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6gVar.C(i, j);
    }

    @Override
    public final void g0() {
        y6g.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        y6g y6gVar = (y6g) this.c.get();
        if (y6gVar == null) {
            return;
        }
        y6g.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new z02(y6gVar, str, str2, false, (byte) 10));
    }
}
