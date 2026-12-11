package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class utf extends bkd {
    public final AtomicReference c;
    public final vg9 d;

    public utf(luf lufVar) {
        super((byte) 1);
        this.c = new AtomicReference(lufVar);
        this.d = new vg9(lufVar.i, (byte) 3);
    }

    @Override
    public final void T(us usVar, String str, String str2, boolean z) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        lufVar.F = usVar;
        lufVar.T = usVar.a;
        lufVar.U = str2;
        lufVar.L = str;
        synchronized (luf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((luf) this.c.get()) == null) {
            return;
        }
        synchronized (luf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        luf lufVar = (luf) this.c.get();
        if (lufVar != null) {
            lufVar.T = null;
            lufVar.U = null;
            lufVar.D(i);
            if (lufVar.H != null) {
                this.d.post(new og0(lufVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        lufVar.D(i);
    }

    @Override
    public final void Y(qid qidVar) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        luf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new jzd(lufVar, qidVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        lufVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((luf) this.c.get()) == null) {
            return;
        }
        luf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(cjd cjdVar) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        luf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new jzd(lufVar, cjdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        luf lufVar = null;
        luf lufVar2 = (luf) this.c.getAndSet(null);
        if (lufVar2 != null) {
            lufVar2.R = -1;
            lufVar2.S = -1;
            lufVar2.F = null;
            lufVar2.L = null;
            lufVar2.P = 0.0d;
            lufVar2.E();
            lufVar2.M = false;
            lufVar2.Q = null;
            lufVar = lufVar2;
        }
        if (lufVar != null) {
            luf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = lufVar.C.get();
                hpd hpdVar = lufVar.k;
                hpdVar.sendMessage(hpdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        lufVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        lufVar.C(i, j);
    }

    @Override
    public final void g0() {
        luf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        luf lufVar = (luf) this.c.get();
        if (lufVar == null) {
            return;
        }
        luf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(lufVar, str, str2, false, (byte) 10));
    }
}
