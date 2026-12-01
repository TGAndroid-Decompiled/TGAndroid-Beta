package defpackage;
public final class q9d extends cbd {
    public final byte h;
    public final Object n;

    public q9d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                r9d r9dVar = (r9d) ((rda) this.n).b;
                r9dVar.b.b("unlinkToDeath", new Object[0]);
                r9dVar.n.asBinder().unlinkToDeath(r9dVar.k, 0);
                r9dVar.n = null;
                r9dVar.g = false;
                return;
            default:
                synchronized (((r9d) this.n).f) {
                    if (((r9d) this.n).l.get() > 0 && ((r9d) this.n).l.decrementAndGet() > 0) {
                        ((r9d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    r9d r9dVar2 = (r9d) this.n;
                    if (r9dVar2.n != null) {
                        r9dVar2.b.b("Unbind from service.", new Object[0]);
                        r9d r9dVar3 = (r9d) this.n;
                        r9dVar3.a.unbindService(r9dVar3.m);
                        r9dVar2 = (r9d) this.n;
                        r9dVar2.g = false;
                        r9dVar2.n = null;
                        r9dVar2.m = null;
                    }
                    r9dVar2.e();
                    return;
                }
        }
    }
}
