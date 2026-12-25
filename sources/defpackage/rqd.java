package defpackage;
public final class rqd extends dsd {
    public final byte h;
    public final Object n;

    public rqd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                sqd sqdVar = (sqd) ((nqa) this.n).b;
                sqdVar.b.b("unlinkToDeath", new Object[0]);
                sqdVar.n.asBinder().unlinkToDeath(sqdVar.k, 0);
                sqdVar.n = null;
                sqdVar.g = false;
                return;
            default:
                synchronized (((sqd) this.n).f) {
                    if (((sqd) this.n).l.get() > 0 && ((sqd) this.n).l.decrementAndGet() > 0) {
                        ((sqd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    sqd sqdVar2 = (sqd) this.n;
                    if (sqdVar2.n != null) {
                        sqdVar2.b.b("Unbind from service.", new Object[0]);
                        sqd sqdVar3 = (sqd) this.n;
                        sqdVar3.a.unbindService(sqdVar3.m);
                        sqdVar2 = (sqd) this.n;
                        sqdVar2.g = false;
                        sqdVar2.n = null;
                        sqdVar2.m = null;
                    }
                    sqdVar2.e();
                    return;
                }
        }
    }
}
