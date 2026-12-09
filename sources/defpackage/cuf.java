package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class cuf extends jkd {
    public final AtomicReference c;
    public final eh9 d;

    public cuf(tuf tufVar) {
        super((byte) 1);
        this.c = new AtomicReference(tufVar);
        this.d = new eh9(tufVar.i, (byte) 3);
    }

    @Override
    public final void T(us usVar, String str, String str2, boolean z) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tufVar.F = usVar;
        tufVar.T = usVar.a;
        tufVar.U = str2;
        tufVar.L = str;
        synchronized (tuf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((tuf) this.c.get()) == null) {
            return;
        }
        synchronized (tuf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar != null) {
            tufVar.T = null;
            tufVar.U = null;
            tufVar.D(i);
            if (tufVar.H != null) {
                this.d.post(new og0(tufVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tufVar.D(i);
    }

    @Override
    public final void Y(yid yidVar) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tuf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new qzd(tufVar, yidVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tufVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((tuf) this.c.get()) == null) {
            return;
        }
        tuf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(kjd kjdVar) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tuf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new qzd(tufVar, kjdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        tuf tufVar = null;
        tuf tufVar2 = (tuf) this.c.getAndSet(null);
        if (tufVar2 != null) {
            tufVar2.R = -1;
            tufVar2.S = -1;
            tufVar2.F = null;
            tufVar2.L = null;
            tufVar2.P = 0.0d;
            tufVar2.E();
            tufVar2.M = false;
            tufVar2.Q = null;
            tufVar = tufVar2;
        }
        if (tufVar != null) {
            tuf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = tufVar.C.get();
                opd opdVar = tufVar.k;
                opdVar.sendMessage(opdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tufVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tufVar.C(i, j);
    }

    @Override
    public final void g0() {
        tuf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        tuf tufVar = (tuf) this.c.get();
        if (tufVar == null) {
            return;
        }
        tuf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new f02(tufVar, str, str2, false, (byte) 10));
    }
}
