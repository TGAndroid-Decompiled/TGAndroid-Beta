package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class prf extends whd {
    public final AtomicReference c;
    public final le9 d;

    public prf(gsf gsfVar) {
        super((byte) 1);
        this.c = new AtomicReference(gsfVar);
        this.d = new le9(gsfVar.i, (byte) 3);
    }

    @Override
    public final void T(is isVar, String str, String str2, boolean z) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsfVar.F = isVar;
        gsfVar.T = isVar.a;
        gsfVar.U = str2;
        gsfVar.L = str;
        synchronized (gsf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((gsf) this.c.get()) == null) {
            return;
        }
        synchronized (gsf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar != null) {
            gsfVar.T = null;
            gsfVar.U = null;
            gsfVar.D(i);
            if (gsfVar.H != null) {
                this.d.post(new dg0(gsfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsfVar.D(i);
    }

    @Override
    public final void Y(lgd lgdVar) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new dxd(gsfVar, lgdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((gsf) this.c.get()) == null) {
            return;
        }
        gsf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(xgd xgdVar) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new dxd(gsfVar, xgdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        gsf gsfVar = null;
        gsf gsfVar2 = (gsf) this.c.getAndSet(null);
        if (gsfVar2 != null) {
            gsfVar2.R = -1;
            gsfVar2.S = -1;
            gsfVar2.F = null;
            gsfVar2.L = null;
            gsfVar2.P = 0.0d;
            gsfVar2.E();
            gsfVar2.M = false;
            gsfVar2.Q = null;
            gsfVar = gsfVar2;
        }
        if (gsfVar != null) {
            gsf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = gsfVar.C.get();
                bnd bndVar = gsfVar.k;
                bndVar.sendMessage(bndVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsfVar.C(i, j);
    }

    @Override
    public final void g0() {
        gsf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        gsf gsfVar = (gsf) this.c.get();
        if (gsfVar == null) {
            return;
        }
        gsf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new wz1(gsfVar, str, str2, false, (byte) 10));
    }
}
