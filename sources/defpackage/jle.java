package defpackage;
public final class jle implements ubf {
    public final byte a;
    public final boolean b;
    public final String c;

    public jle(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wle wleVar = null;
        tle tleVar = null;
        String str = this.c;
        boolean z = this.b;
        kwf kwfVar = (kwf) obj;
        switch (b) {
            case 0:
                if (kwfVar != null && z && yle.vm.add(str)) {
                    xle xleVar = yle.I;
                    if (xleVar != null) {
                        wleVar = xleVar.i(false);
                    }
                    if (wleVar != null && str.equals(wleVar.o)) {
                        yle.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (kwfVar != null && z && yle.vm.add(str)) {
                    xle xleVar2 = yle.I;
                    if (xleVar2 != null) {
                        tleVar = xleVar2.m0;
                    }
                    if (tleVar != null && str.equals(tleVar.c)) {
                        yle.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
