package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class t8g extends gzd {
    public final AtomicReference c;
    public final rq9 d;

    public t8g(k9g k9gVar) {
        super((byte) 1);
        this.c = new AtomicReference(k9gVar);
        this.d = new rq9(k9gVar.i, (byte) 3);
    }

    @Override
    public final void T(xt xtVar, String str, String str2, boolean z) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9gVar.F = xtVar;
        k9gVar.T = xtVar.a;
        k9gVar.U = str2;
        k9gVar.L = str;
        synchronized (k9g.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((k9g) this.c.get()) == null) {
            return;
        }
        synchronized (k9g.Y) {
        }
    }

    @Override
    public final void W(int i) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar != null) {
            k9gVar.T = null;
            k9gVar.U = null;
            k9gVar.D(i);
            if (k9gVar.H != null) {
                this.d.post(new bi0(k9gVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9gVar.D(i);
    }

    @Override
    public final void Y(yxd yxdVar) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9g.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new f25(k9gVar, yxdVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9gVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((k9g) this.c.get()) == null) {
            return;
        }
        k9g.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(kyd kydVar) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9g.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new f25(k9gVar, kydVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        k9g k9gVar = null;
        k9g k9gVar2 = (k9g) this.c.getAndSet(null);
        if (k9gVar2 != null) {
            k9gVar2.R = -1;
            k9gVar2.S = -1;
            k9gVar2.F = null;
            k9gVar2.L = null;
            k9gVar2.P = 0.0d;
            k9gVar2.E();
            k9gVar2.M = false;
            k9gVar2.Q = null;
            k9gVar = k9gVar2;
        }
        if (k9gVar != null) {
            k9g.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = k9gVar.C.get();
                i4e i4eVar = k9gVar.k;
                i4eVar.sendMessage(i4eVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9gVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9gVar.C(i, j);
    }

    @Override
    public final void g0() {
        k9g.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        k9g k9gVar = (k9g) this.c.get();
        if (k9gVar == null) {
            return;
        }
        k9g.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new x12(k9gVar, str, str2, false, (byte) 10));
    }
}
