package defpackage;
public final class ned extends zfd {
    public final byte h;
    public final Object n;

    public ned(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                oed oedVar = (oed) ((tha) this.n).b;
                oedVar.b.b("unlinkToDeath", new Object[0]);
                oedVar.n.asBinder().unlinkToDeath(oedVar.k, 0);
                oedVar.n = null;
                oedVar.g = false;
                return;
            default:
                synchronized (((oed) this.n).f) {
                    if (((oed) this.n).l.get() > 0 && ((oed) this.n).l.decrementAndGet() > 0) {
                        ((oed) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    oed oedVar2 = (oed) this.n;
                    if (oedVar2.n != null) {
                        oedVar2.b.b("Unbind from service.", new Object[0]);
                        oed oedVar3 = (oed) this.n;
                        oedVar3.a.unbindService(oedVar3.m);
                        oedVar2 = (oed) this.n;
                        oedVar2.g = false;
                        oedVar2.n = null;
                        oedVar2.m = null;
                    }
                    oedVar2.e();
                    return;
                }
        }
    }
}
