package defpackage;
public final class jcd extends vdd {
    public final byte h;
    public final Object n;

    public jcd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                kcd kcdVar = (kcd) ((yfa) this.n).b;
                kcdVar.b.b("unlinkToDeath", new Object[0]);
                kcdVar.n.asBinder().unlinkToDeath(kcdVar.k, 0);
                kcdVar.n = null;
                kcdVar.g = false;
                return;
            default:
                synchronized (((kcd) this.n).f) {
                    if (((kcd) this.n).l.get() > 0 && ((kcd) this.n).l.decrementAndGet() > 0) {
                        ((kcd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    kcd kcdVar2 = (kcd) this.n;
                    if (kcdVar2.n != null) {
                        kcdVar2.b.b("Unbind from service.", new Object[0]);
                        kcd kcdVar3 = (kcd) this.n;
                        kcdVar3.a.unbindService(kcdVar3.m);
                        kcdVar2 = (kcd) this.n;
                        kcdVar2.g = false;
                        kcdVar2.n = null;
                        kcdVar2.m = null;
                    }
                    kcdVar2.e();
                    return;
                }
        }
    }
}
