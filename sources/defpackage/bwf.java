package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class bwf extends imd {
    public final AtomicReference c;
    public final di9 d;

    public bwf(swf swfVar) {
        super((byte) 1);
        this.c = new AtomicReference(swfVar);
        this.d = new di9(swfVar.i, (byte) 3);
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swfVar.F = vsVar;
        swfVar.T = vsVar.a;
        swfVar.U = str2;
        swfVar.L = str;
        synchronized (swf.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((swf) this.c.get()) == null) {
            return;
        }
        synchronized (swf.Y) {
        }
    }

    @Override
    public final void W(int i) {
        swf swfVar = (swf) this.c.get();
        if (swfVar != null) {
            swfVar.T = null;
            swfVar.U = null;
            swfVar.D(i);
            if (swfVar.H != null) {
                this.d.post(new pg0(swfVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swfVar.D(i);
    }

    @Override
    public final void Y(xkd xkdVar) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new p1e(swfVar, xkdVar, (byte) 22));
    }

    @Override
    public final void Z(int i) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swfVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((swf) this.c.get()) == null) {
            return;
        }
        swf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(jld jldVar) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new p1e(swfVar, jldVar, (byte) 21));
    }

    @Override
    public final void d0(int i) {
        swf swfVar = null;
        swf swfVar2 = (swf) this.c.getAndSet(null);
        if (swfVar2 != null) {
            swfVar2.R = -1;
            swfVar2.S = -1;
            swfVar2.F = null;
            swfVar2.L = null;
            swfVar2.P = 0.0d;
            swfVar2.E();
            swfVar2.M = false;
            swfVar2.Q = null;
            swfVar = swfVar2;
        }
        if (swfVar != null) {
            swf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = swfVar.C.get();
                nrd nrdVar = swfVar.k;
                nrdVar.sendMessage(nrdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swfVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swfVar.C(i, j);
    }

    @Override
    public final void g0() {
        swf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        swf swfVar = (swf) this.c.get();
        if (swfVar == null) {
            return;
        }
        swf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(swfVar, str, str2, false, (byte) 10));
    }
}
