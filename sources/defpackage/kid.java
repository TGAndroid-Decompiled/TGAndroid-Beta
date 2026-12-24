package defpackage;
public final class kid extends wjd {
    public final byte h;
    public final Object n;

    public kid(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                lid lidVar = (lid) ((vja) this.n).b;
                lidVar.b.b("unlinkToDeath", new Object[0]);
                lidVar.n.asBinder().unlinkToDeath(lidVar.k, 0);
                lidVar.n = null;
                lidVar.g = false;
                return;
            default:
                synchronized (((lid) this.n).f) {
                    if (((lid) this.n).l.get() > 0 && ((lid) this.n).l.decrementAndGet() > 0) {
                        ((lid) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    lid lidVar2 = (lid) this.n;
                    if (lidVar2.n != null) {
                        lidVar2.b.b("Unbind from service.", new Object[0]);
                        lid lidVar3 = (lid) this.n;
                        lidVar3.a.unbindService(lidVar3.m);
                        lidVar2 = (lid) this.n;
                        lidVar2.g = false;
                        lidVar2.n = null;
                        lidVar2.m = null;
                    }
                    lidVar2.e();
                    return;
                }
        }
    }
}
