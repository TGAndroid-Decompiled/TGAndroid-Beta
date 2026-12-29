package defpackage;
public final class k5g extends w6g {
    public final byte h;
    public final Object n;

    public k5g(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                l5g l5gVar = (l5g) ((wia) this.n).b;
                l5gVar.b.b("unlinkToDeath", new Object[0]);
                l5gVar.n.asBinder().unlinkToDeath(l5gVar.k, 0);
                l5gVar.n = null;
                l5gVar.g = false;
                return;
            default:
                synchronized (((l5g) this.n).f) {
                    if (((l5g) this.n).l.get() > 0 && ((l5g) this.n).l.decrementAndGet() > 0) {
                        ((l5g) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    l5g l5gVar2 = (l5g) this.n;
                    if (l5gVar2.n != null) {
                        l5gVar2.b.b("Unbind from service.", new Object[0]);
                        l5g l5gVar3 = (l5g) this.n;
                        l5gVar3.a.unbindService(l5gVar3.m);
                        l5gVar2 = (l5g) this.n;
                        l5gVar2.g = false;
                        l5gVar2.n = null;
                        l5gVar2.m = null;
                    }
                    l5gVar2.e();
                    return;
                }
        }
    }
}
