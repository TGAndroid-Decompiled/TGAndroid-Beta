package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class jzf extends qpd {
    public final AtomicReference c;
    public final yj9 d;

    public jzf(a0g a0gVar) {
        super((byte) 1);
        this.c = new AtomicReference(a0gVar);
        this.d = new yj9(a0gVar.i, (byte) 3);
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0gVar.F = vsVar;
        a0gVar.T = vsVar.a;
        a0gVar.U = str2;
        a0gVar.L = str;
        synchronized (a0g.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((a0g) this.c.get()) == null) {
            return;
        }
        synchronized (a0g.Y) {
        }
    }

    @Override
    public final void W(int i) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar != null) {
            a0gVar.T = null;
            a0gVar.U = null;
            a0gVar.D(i);
            if (a0gVar.H != null) {
                this.d.post(new pg0(a0gVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0gVar.D(i);
    }

    @Override
    public final void Y(fod fodVar) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0g.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new y4e(a0gVar, fodVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0gVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((a0g) this.c.get()) == null) {
            return;
        }
        a0g.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(rod rodVar) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0g.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new y4e(a0gVar, rodVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        a0g a0gVar = null;
        a0g a0gVar2 = (a0g) this.c.getAndSet(null);
        if (a0gVar2 != null) {
            a0gVar2.R = -1;
            a0gVar2.S = -1;
            a0gVar2.F = null;
            a0gVar2.L = null;
            a0gVar2.P = 0.0d;
            a0gVar2.E();
            a0gVar2.M = false;
            a0gVar2.Q = null;
            a0gVar = a0gVar2;
        }
        if (a0gVar != null) {
            a0g.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = a0gVar.C.get();
                vud vudVar = a0gVar.k;
                vudVar.sendMessage(vudVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0gVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0gVar.C(i, j);
    }

    @Override
    public final void g0() {
        a0g.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        a0g a0gVar = (a0g) this.c.get();
        if (a0gVar == null) {
            return;
        }
        a0g.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new uz1(a0gVar, str, str2, false, (byte) 10));
    }
}
