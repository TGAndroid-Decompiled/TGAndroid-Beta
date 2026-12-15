package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class nvf extends vld {
    public final AtomicReference c;
    public final xh9 d;

    public nvf(ewf ewfVar) {
        super((byte) 1);
        this.c = new AtomicReference(ewfVar);
        this.d = new xh9(ewfVar.i, (byte) 3);
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewfVar.F = vsVar;
        ewfVar.T = vsVar.a;
        ewfVar.U = str2;
        ewfVar.L = str;
        synchronized (ewf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((ewf) this.c.get()) == null) {
            return;
        }
        synchronized (ewf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar != null) {
            ewfVar.T = null;
            ewfVar.U = null;
            ewfVar.D(i);
            if (ewfVar.H != null) {
                this.d.post(new pg0(ewfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewfVar.D(i);
    }

    @Override
    public final void Y(kkd kkdVar) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new b1e(ewfVar, kkdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((ewf) this.c.get()) == null) {
            return;
        }
        ewf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(wkd wkdVar) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new b1e(ewfVar, wkdVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        ewf ewfVar = null;
        ewf ewfVar2 = (ewf) this.c.getAndSet(null);
        if (ewfVar2 != null) {
            ewfVar2.R = -1;
            ewfVar2.S = -1;
            ewfVar2.F = null;
            ewfVar2.L = null;
            ewfVar2.P = 0.0d;
            ewfVar2.E();
            ewfVar2.M = false;
            ewfVar2.Q = null;
            ewfVar = ewfVar2;
        }
        if (ewfVar != null) {
            ewf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = ewfVar.C.get();
                zqd zqdVar = ewfVar.k;
                zqdVar.sendMessage(zqdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewfVar.C(i, j);
    }

    @Override
    public final void g0() {
        ewf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        ewf ewfVar = (ewf) this.c.get();
        if (ewfVar == null) {
            return;
        }
        ewf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(ewfVar, str, str2, false, (byte) 10));
    }
}
