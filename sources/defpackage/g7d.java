package defpackage;
public final class g7d extends s8d {
    public final byte h;
    public final Object n;

    public g7d(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                h7d h7dVar = (h7d) ((mba) this.n).b;
                h7dVar.b.b("unlinkToDeath", new Object[0]);
                h7dVar.n.asBinder().unlinkToDeath(h7dVar.k, 0);
                h7dVar.n = null;
                h7dVar.g = false;
                return;
            default:
                synchronized (((h7d) this.n).f) {
                    if (((h7d) this.n).l.get() > 0 && ((h7d) this.n).l.decrementAndGet() > 0) {
                        ((h7d) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    h7d h7dVar2 = (h7d) this.n;
                    if (h7dVar2.n != null) {
                        h7dVar2.b.b("Unbind from service.", new Object[0]);
                        h7d h7dVar3 = (h7d) this.n;
                        h7dVar3.a.unbindService(h7dVar3.m);
                        h7dVar2 = (h7d) this.n;
                        h7dVar2.g = false;
                        h7dVar2.n = null;
                        h7dVar2.m = null;
                    }
                    h7dVar2.e();
                    return;
                }
        }
    }
}
