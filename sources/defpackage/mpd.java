package defpackage;
public final class mpd extends yqd {
    public final byte h;
    public final Object n;

    public mpd(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                npd npdVar = (npd) ((wpa) this.n).b;
                npdVar.b.b("unlinkToDeath", new Object[0]);
                npdVar.n.asBinder().unlinkToDeath(npdVar.k, 0);
                npdVar.n = null;
                npdVar.g = false;
                return;
            default:
                synchronized (((npd) this.n).f) {
                    if (((npd) this.n).l.get() > 0 && ((npd) this.n).l.decrementAndGet() > 0) {
                        ((npd) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    npd npdVar2 = (npd) this.n;
                    if (npdVar2.n != null) {
                        npdVar2.b.b("Unbind from service.", new Object[0]);
                        npd npdVar3 = (npd) this.n;
                        npdVar3.a.unbindService(npdVar3.m);
                        npdVar2 = (npd) this.n;
                        npdVar2.g = false;
                        npdVar2.n = null;
                        npdVar2.m = null;
                    }
                    npdVar2.e();
                    return;
                }
        }
    }
}
