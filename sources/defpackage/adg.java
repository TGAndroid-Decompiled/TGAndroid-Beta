package defpackage;
public final class adg extends meg {
    public final byte h;
    public final Object n;

    public adg(Object obj, byte b) {
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void b() {
        switch (this.h) {
            case 0:
                bdg bdgVar = (bdg) ((pca) this.n).b;
                bdgVar.b.b("unlinkToDeath", new Object[0]);
                bdgVar.n.asBinder().unlinkToDeath(bdgVar.k, 0);
                bdgVar.n = null;
                bdgVar.g = false;
                return;
            default:
                synchronized (((bdg) this.n).f) {
                    if (((bdg) this.n).l.get() > 0 && ((bdg) this.n).l.decrementAndGet() > 0) {
                        ((bdg) this.n).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    bdg bdgVar2 = (bdg) this.n;
                    if (bdgVar2.n != null) {
                        bdgVar2.b.b("Unbind from service.", new Object[0]);
                        bdg bdgVar3 = (bdg) this.n;
                        bdgVar3.a.unbindService(bdgVar3.m);
                        bdgVar2 = (bdg) this.n;
                        bdgVar2.g = false;
                        bdgVar2.n = null;
                        bdgVar2.m = null;
                    }
                    bdgVar2.e();
                    return;
                }
        }
    }
}
