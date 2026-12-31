package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class mti extends dkg {
    public final AtomicReference c;
    public final od9 d;

    public mti(dui duiVar) {
        super((byte) 1);
        this.c = new AtomicReference(duiVar);
        this.d = new od9(duiVar.i, (byte) 3);
    }

    @Override
    public final void T(kt ktVar, String str, String str2, boolean z) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        duiVar.F = ktVar;
        duiVar.T = ktVar.a;
        duiVar.U = str2;
        duiVar.L = str;
        synchronized (dui.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((dui) this.c.get()) == null) {
            return;
        }
        synchronized (dui.Y) {
        }
    }

    @Override
    public final void W(int i) {
        dui duiVar = (dui) this.c.get();
        if (duiVar != null) {
            duiVar.T = null;
            duiVar.U = null;
            duiVar.D(i);
            if (duiVar.H != null) {
                this.d.post(new zg0(duiVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        duiVar.D(i);
    }

    @Override
    public final void Y(vig vigVar) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        dui.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new kv4(duiVar, vigVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        duiVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((dui) this.c.get()) == null) {
            return;
        }
        dui.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(hjg hjgVar) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        dui.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new kv4(duiVar, hjgVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        dui duiVar = null;
        dui duiVar2 = (dui) this.c.getAndSet(null);
        if (duiVar2 != null) {
            duiVar2.R = -1;
            duiVar2.S = -1;
            duiVar2.F = null;
            duiVar2.L = null;
            duiVar2.P = 0.0d;
            duiVar2.E();
            duiVar2.M = false;
            duiVar2.Q = null;
            duiVar = duiVar2;
        }
        if (duiVar != null) {
            dui.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = duiVar.C.get();
                gpg gpgVar = duiVar.k;
                gpgVar.sendMessage(gpgVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        duiVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        duiVar.C(i, j);
    }

    @Override
    public final void g0() {
        dui.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        dui duiVar = (dui) this.c.get();
        if (duiVar == null) {
            return;
        }
        dui.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new ty1(duiVar, str, str2, false, (byte) 10));
    }
}
