package defpackage;
public final class oad extends acd {
    public final byte h;
    public final Object n;

    public oad(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                pad padVar = (pad) ((fea) this.n).b;
                padVar.b.b("unlinkToDeath", new Object[0]);
                padVar.n.asBinder().unlinkToDeath(padVar.k, 0);
                padVar.n = null;
                padVar.g = false;
                return;
            default:
                synchronized (((pad) this.n).f) {
                    if (((pad) this.n).l.get() > 0 && ((pad) this.n).l.decrementAndGet() > 0) {
                        ((pad) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    pad padVar2 = (pad) this.n;
                    if (padVar2.n != null) {
                        padVar2.b.b("Unbind from service.", new Object[0]);
                        pad padVar3 = (pad) this.n;
                        padVar3.a.unbindService(padVar3.m);
                        padVar2 = (pad) this.n;
                        padVar2.g = false;
                        padVar2.n = null;
                        padVar2.m = null;
                    }
                    padVar2.e();
                    return;
                }
        }
    }
}
