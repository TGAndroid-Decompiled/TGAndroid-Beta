package defpackage;
public final class m8d extends y9d {
    public final byte h;
    public final Object n;

    public m8d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                n8d n8dVar = (n8d) ((mca) this.n).b;
                n8dVar.b.b("unlinkToDeath", new Object[0]);
                n8dVar.n.asBinder().unlinkToDeath(n8dVar.k, 0);
                n8dVar.n = null;
                n8dVar.g = false;
                return;
            default:
                synchronized (((n8d) this.n).f) {
                    if (((n8d) this.n).l.get() > 0 && ((n8d) this.n).l.decrementAndGet() > 0) {
                        ((n8d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    n8d n8dVar2 = (n8d) this.n;
                    if (n8dVar2.n != null) {
                        n8dVar2.b.b("Unbind from service.", new Object[0]);
                        n8d n8dVar3 = (n8d) this.n;
                        n8dVar3.a.unbindService(n8dVar3.m);
                        n8dVar2 = (n8d) this.n;
                        n8dVar2.g = false;
                        n8dVar2.n = null;
                        n8dVar2.m = null;
                    }
                    n8dVar2.e();
                    return;
                }
        }
    }
}
