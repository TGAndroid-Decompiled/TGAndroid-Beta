package defpackage;
public final class lie implements d8f {
    public final byte a;
    public final boolean b;
    public final String c;

    public lie(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yie yieVar = null;
        vie vieVar = null;
        String str = this.c;
        boolean z = this.b;
        qsf qsfVar = (qsf) obj;
        switch (b) {
            case 0:
                if (qsfVar != null && z && aje.vm.add(str)) {
                    zie zieVar = aje.I;
                    if (zieVar != null) {
                        yieVar = zieVar.i(false);
                    }
                    if (yieVar != null && str.equals(yieVar.o)) {
                        aje.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (qsfVar != null && z && aje.vm.add(str)) {
                    zie zieVar2 = aje.I;
                    if (zieVar2 != null) {
                        vieVar = zieVar2.m0;
                    }
                    if (vieVar != null && str.equals(vieVar.c)) {
                        aje.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
