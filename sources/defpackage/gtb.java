package defpackage;
public final class gtb implements pic {
    public final byte a;
    public final boolean b;
    public final String c;

    public gtb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        utb utbVar = null;
        qtb qtbVar = null;
        String str = this.c;
        boolean z = this.b;
        l1d l1dVar = (l1d) obj;
        switch (b) {
            case 0:
                if (l1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar = wtb.I;
                    if (vtbVar != null) {
                        utbVar = vtbVar.i(false);
                    }
                    if (utbVar != null && str.equals(utbVar.o)) {
                        wtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (l1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar2 = wtb.I;
                    if (vtbVar2 != null) {
                        qtbVar = vtbVar2.j0;
                    }
                    if (qtbVar != null && str.equals(qtbVar.c)) {
                        wtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
