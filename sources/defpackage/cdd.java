package defpackage;
public final class cdd extends oed {
    public final byte h;
    public final Object n;

    public cdd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                ddd dddVar = (ddd) ((tga) this.n).b;
                dddVar.b.b("unlinkToDeath", new Object[0]);
                dddVar.n.asBinder().unlinkToDeath(dddVar.k, 0);
                dddVar.n = null;
                dddVar.g = false;
                return;
            default:
                synchronized (((ddd) this.n).f) {
                    if (((ddd) this.n).l.get() > 0 && ((ddd) this.n).l.decrementAndGet() > 0) {
                        ((ddd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    ddd dddVar2 = (ddd) this.n;
                    if (dddVar2.n != null) {
                        dddVar2.b.b("Unbind from service.", new Object[0]);
                        ddd dddVar3 = (ddd) this.n;
                        dddVar3.a.unbindService(dddVar3.m);
                        dddVar2 = (ddd) this.n;
                        dddVar2.g = false;
                        dddVar2.n = null;
                        dddVar2.m = null;
                    }
                    dddVar2.e();
                    return;
                }
        }
    }
}
