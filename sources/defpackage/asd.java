package defpackage;
public final class asd extends mtd {
    public final byte h;
    public final Object n;

    public asd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                bsd bsdVar = (bsd) ((nra) this.n).b;
                bsdVar.b.b("unlinkToDeath", new Object[0]);
                bsdVar.n.asBinder().unlinkToDeath(bsdVar.k, 0);
                bsdVar.n = null;
                bsdVar.g = false;
                return;
            default:
                synchronized (((bsd) this.n).f) {
                    if (((bsd) this.n).l.get() > 0 && ((bsd) this.n).l.decrementAndGet() > 0) {
                        ((bsd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    bsd bsdVar2 = (bsd) this.n;
                    if (bsdVar2.n != null) {
                        bsdVar2.b.b("Unbind from service.", new Object[0]);
                        bsd bsdVar3 = (bsd) this.n;
                        bsdVar3.a.unbindService(bsdVar3.m);
                        bsdVar2 = (bsd) this.n;
                        bsdVar2.g = false;
                        bsdVar2.n = null;
                        bsdVar2.m = null;
                    }
                    bsdVar2.e();
                    return;
                }
        }
    }
}
