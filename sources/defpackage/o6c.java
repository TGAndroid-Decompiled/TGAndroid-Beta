package defpackage;
public final class o6c implements cxc {
    public final byte a;
    public final boolean b;
    public final String c;

    public o6c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b7c b7cVar = null;
        y6c y6cVar = null;
        String str = this.c;
        boolean z = this.b;
        ohd ohdVar = (ohd) obj;
        switch (b) {
            case 0:
                if (ohdVar != null && z && d7c.vm.add(str)) {
                    c7c c7cVar = d7c.I;
                    if (c7cVar != null) {
                        b7cVar = c7cVar.i(false);
                    }
                    if (b7cVar != null && str.equals(b7cVar.o)) {
                        d7c.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (ohdVar != null && z && d7c.vm.add(str)) {
                    c7c c7cVar2 = d7c.I;
                    if (c7cVar2 != null) {
                        y6cVar = c7cVar2.m0;
                    }
                    if (y6cVar != null && str.equals(y6cVar.c)) {
                        d7c.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
