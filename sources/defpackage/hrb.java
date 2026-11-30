package defpackage;
public final class hrb implements ngc {
    public final byte a;
    public final boolean b;
    public final String c;

    public hrb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vrb vrbVar = null;
        srb srbVar = null;
        String str = this.c;
        boolean z = this.b;
        nzc nzcVar = (nzc) obj;
        switch (b) {
            case 0:
                if (nzcVar != null && z && xrb.Dm.add(str)) {
                    wrb wrbVar = xrb.I;
                    if (wrbVar != null) {
                        vrbVar = wrbVar.i(false);
                    }
                    if (vrbVar != null && str.equals(vrbVar.o)) {
                        xrb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (nzcVar != null && z && xrb.Dm.add(str)) {
                    wrb wrbVar2 = xrb.I;
                    if (wrbVar2 != null) {
                        srbVar = wrbVar2.j0;
                    }
                    if (srbVar != null && str.equals(srbVar.c)) {
                        xrb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
