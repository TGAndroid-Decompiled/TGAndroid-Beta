package defpackage;
public final class gbf extends scf {
    public final byte h;
    public final Object n;

    public gbf(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                hbf hbfVar = (hbf) ((fra) this.n).b;
                hbfVar.b.b("unlinkToDeath", new Object[0]);
                hbfVar.n.asBinder().unlinkToDeath(hbfVar.k, 0);
                hbfVar.n = null;
                hbfVar.g = false;
                return;
            default:
                synchronized (((hbf) this.n).f) {
                    if (((hbf) this.n).l.get() > 0 && ((hbf) this.n).l.decrementAndGet() > 0) {
                        ((hbf) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    hbf hbfVar2 = (hbf) this.n;
                    if (hbfVar2.n != null) {
                        hbfVar2.b.b("Unbind from service.", new Object[0]);
                        hbf hbfVar3 = (hbf) this.n;
                        hbfVar3.a.unbindService(hbfVar3.m);
                        hbfVar2 = (hbf) this.n;
                        hbfVar2.g = false;
                        hbfVar2.n = null;
                        hbfVar2.m = null;
                    }
                    hbfVar2.e();
                    return;
                }
        }
    }
}
