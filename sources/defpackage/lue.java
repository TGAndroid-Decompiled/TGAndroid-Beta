package defpackage;
public final class lue implements yjf {
    public final byte a;
    public final boolean b;
    public final String c;

    public lue(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yue yueVar = null;
        vue vueVar = null;
        String str = this.c;
        boolean z = this.b;
        e4g e4gVar = (e4g) obj;
        switch (b) {
            case 0:
                if (e4gVar != null && z && ave.vm.add(str)) {
                    zue zueVar = ave.I;
                    if (zueVar != null) {
                        yueVar = zueVar.i(false);
                    }
                    if (yueVar != null && str.equals(yueVar.o)) {
                        ave.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (e4gVar != null && z && ave.vm.add(str)) {
                    zue zueVar2 = ave.I;
                    if (zueVar2 != null) {
                        vueVar = zueVar2.m0;
                    }
                    if (vueVar != null && str.equals(vueVar.c)) {
                        ave.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
