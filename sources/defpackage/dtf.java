package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class dtf extends kjd {
    public final AtomicReference c;
    public final qf9 d;

    public dtf(utf utfVar) {
        super((byte) 1);
        this.c = new AtomicReference(utfVar);
        this.d = new qf9(utfVar.i, (byte) 3);
    }

    @Override
    public final void T(js jsVar, String str, String str2, boolean z) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utfVar.F = jsVar;
        utfVar.T = jsVar.a;
        utfVar.U = str2;
        utfVar.L = str;
        synchronized (utf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((utf) this.c.get()) == null) {
            return;
        }
        synchronized (utf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        utf utfVar = (utf) this.c.get();
        if (utfVar != null) {
            utfVar.T = null;
            utfVar.U = null;
            utfVar.D(i);
            if (utfVar.H != null) {
                this.d.post(new eg0(utfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utfVar.D(i);
    }

    @Override
    public final void Y(zhd zhdVar) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new syd(utfVar, zhdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((utf) this.c.get()) == null) {
            return;
        }
        utf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(lid lidVar) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new syd(utfVar, lidVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        utf utfVar = null;
        utf utfVar2 = (utf) this.c.getAndSet(null);
        if (utfVar2 != null) {
            utfVar2.R = -1;
            utfVar2.S = -1;
            utfVar2.F = null;
            utfVar2.L = null;
            utfVar2.P = 0.0d;
            utfVar2.E();
            utfVar2.M = false;
            utfVar2.Q = null;
            utfVar = utfVar2;
        }
        if (utfVar != null) {
            utf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = utfVar.C.get();
                qod qodVar = utfVar.k;
                qodVar.sendMessage(qodVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utfVar.C(i, j);
    }

    @Override
    public final void g0() {
        utf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        utf utfVar = (utf) this.c.get();
        if (utfVar == null) {
            return;
        }
        utf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new wz1(utfVar, str, str2, false, (byte) 10));
    }
}
