package defpackage;
public final class m9d extends yad {
    public final byte h;
    public final Object n;

    public m9d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                n9d n9dVar = (n9d) ((nda) this.n).b;
                n9dVar.b.b("unlinkToDeath", new Object[0]);
                n9dVar.n.asBinder().unlinkToDeath(n9dVar.k, 0);
                n9dVar.n = null;
                n9dVar.g = false;
                return;
            default:
                synchronized (((n9d) this.n).f) {
                    if (((n9d) this.n).l.get() > 0 && ((n9d) this.n).l.decrementAndGet() > 0) {
                        ((n9d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    n9d n9dVar2 = (n9d) this.n;
                    if (n9dVar2.n != null) {
                        n9dVar2.b.b("Unbind from service.", new Object[0]);
                        n9d n9dVar3 = (n9d) this.n;
                        n9dVar3.a.unbindService(n9dVar3.m);
                        n9dVar2 = (n9d) this.n;
                        n9dVar2.g = false;
                        n9dVar2.n = null;
                        n9dVar2.m = null;
                    }
                    n9dVar2.e();
                    return;
                }
        }
    }
}
