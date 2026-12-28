package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class hii extends u8g {
    public final AtomicReference c;
    public final gh9 d;

    public hii(yii yiiVar) {
        super((byte) 1);
        this.c = new AtomicReference(yiiVar);
        this.d = new gh9(yiiVar.i, (byte) 3);
    }

    @Override
    public final void T(ht htVar, String str, String str2, boolean z) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yiiVar.F = htVar;
        yiiVar.T = htVar.a;
        yiiVar.U = str2;
        yiiVar.L = str;
        synchronized (yii.Y) {
        }
    }

    @Override
    public final void V(int i) {
        if (((yii) this.c.get()) == null) {
            return;
        }
        synchronized (yii.Y) {
        }
    }

    @Override
    public final void W(int i) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar != null) {
            yiiVar.T = null;
            yiiVar.U = null;
            yiiVar.D(i);
            if (yiiVar.H != null) {
                this.d.post(new fh0(yiiVar, i, (byte) 6));
            }
        }
    }

    @Override
    public final void X(int i) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yiiVar.D(i);
    }

    @Override
    public final void Y(l7g l7gVar) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yii.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new zx4(yiiVar, l7gVar, (byte) 25));
    }

    @Override
    public final void Z(int i) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yiiVar.D(i);
    }

    @Override
    public final void a0(String str, byte[] bArr) {
        if (((yii) this.c.get()) == null) {
            return;
        }
        yii.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override
    public final void c0(x7g x7gVar) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yii.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new zx4(yiiVar, x7gVar, (byte) 24));
    }

    @Override
    public final void d0(int i) {
        yii yiiVar = null;
        yii yiiVar2 = (yii) this.c.getAndSet(null);
        if (yiiVar2 != null) {
            yiiVar2.R = -1;
            yiiVar2.S = -1;
            yiiVar2.F = null;
            yiiVar2.L = null;
            yiiVar2.P = 0.0d;
            yiiVar2.E();
            yiiVar2.M = false;
            yiiVar2.Q = null;
            yiiVar = yiiVar2;
        }
        if (yiiVar != null) {
            yii.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = yiiVar.C.get();
                xdg xdgVar = yiiVar.k;
                xdgVar.sendMessage(xdgVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override
    public final void e0(long j) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yiiVar.C(0, j);
    }

    @Override
    public final void f0(int i, long j) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yiiVar.C(i, j);
    }

    @Override
    public final void g0() {
        yii.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override
    public final void i0(String str, String str2) {
        yii yiiVar = (yii) this.c.get();
        if (yiiVar == null) {
            return;
        }
        yii.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new vz1(yiiVar, str, str2, false, (byte) 10));
    }
}
