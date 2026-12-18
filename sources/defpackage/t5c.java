package defpackage;
public final class t5c implements yvc {
    public final byte a;
    public final boolean b;
    public final String c;

    public t5c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h6c h6cVar = null;
        e6c e6cVar = null;
        String str = this.c;
        boolean z = this.b;
        jgd jgdVar = (jgd) obj;
        switch (b) {
            case 0:
                if (jgdVar != null && z && j6c.vm.add(str)) {
                    i6c i6cVar = j6c.I;
                    if (i6cVar != null) {
                        h6cVar = i6cVar.i(false);
                    }
                    if (h6cVar != null && str.equals(h6cVar.o)) {
                        j6c.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (jgdVar != null && z && j6c.vm.add(str)) {
                    i6c i6cVar2 = j6c.I;
                    if (i6cVar2 != null) {
                        e6cVar = i6cVar2.m0;
                    }
                    if (e6cVar != null && str.equals(e6cVar.c)) {
                        j6c.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
