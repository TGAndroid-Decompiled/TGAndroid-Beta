package defpackage;
public final class dcd extends pdd {
    public final byte h;
    public final Object n;

    public dcd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                ecd ecdVar = (ecd) ((nfa) this.n).b;
                ecdVar.b.b("unlinkToDeath", new Object[0]);
                ecdVar.n.asBinder().unlinkToDeath(ecdVar.k, 0);
                ecdVar.n = null;
                ecdVar.g = false;
                return;
            default:
                synchronized (((ecd) this.n).f) {
                    if (((ecd) this.n).l.get() > 0 && ((ecd) this.n).l.decrementAndGet() > 0) {
                        ((ecd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    ecd ecdVar2 = (ecd) this.n;
                    if (ecdVar2.n != null) {
                        ecdVar2.b.b("Unbind from service.", new Object[0]);
                        ecd ecdVar3 = (ecd) this.n;
                        ecdVar3.a.unbindService(ecdVar3.m);
                        ecdVar2 = (ecd) this.n;
                        ecdVar2.g = false;
                        ecdVar2.n = null;
                        ecdVar2.m = null;
                    }
                    ecdVar2.e();
                    return;
                }
        }
    }
}
