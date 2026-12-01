package defpackage;
public final class p9d extends bbd {
    public final byte h;
    public final Object n;

    public p9d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                q9d q9dVar = (q9d) ((qda) this.n).b;
                q9dVar.b.b("unlinkToDeath", new Object[0]);
                q9dVar.n.asBinder().unlinkToDeath(q9dVar.k, 0);
                q9dVar.n = null;
                q9dVar.g = false;
                return;
            default:
                synchronized (((q9d) this.n).f) {
                    if (((q9d) this.n).l.get() > 0 && ((q9d) this.n).l.decrementAndGet() > 0) {
                        ((q9d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    q9d q9dVar2 = (q9d) this.n;
                    if (q9dVar2.n != null) {
                        q9dVar2.b.b("Unbind from service.", new Object[0]);
                        q9d q9dVar3 = (q9d) this.n;
                        q9dVar3.a.unbindService(q9dVar3.m);
                        q9dVar2 = (q9d) this.n;
                        q9dVar2.g = false;
                        q9dVar2.n = null;
                        q9dVar2.m = null;
                    }
                    q9dVar2.e();
                    return;
                }
        }
    }
}
