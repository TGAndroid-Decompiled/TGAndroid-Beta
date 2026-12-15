package defpackage;
public final class rxb implements cnc {
    public final byte a;
    public final boolean b;
    public final String c;

    public rxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        eyb eybVar = null;
        byb bybVar = null;
        String str = this.c;
        boolean z = this.b;
        b6d b6dVar = (b6d) obj;
        switch (b) {
            case 0:
                if (b6dVar != null && z && gyb.vm.add(str)) {
                    fyb fybVar = gyb.I;
                    if (fybVar != null) {
                        eybVar = fybVar.i(false);
                    }
                    if (eybVar != null && str.equals(eybVar.o)) {
                        gyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (b6dVar != null && z && gyb.vm.add(str)) {
                    fyb fybVar2 = gyb.I;
                    if (fybVar2 != null) {
                        bybVar = fybVar2.j0;
                    }
                    if (bybVar != null && str.equals(bybVar.c)) {
                        gyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
