package defpackage;
public final class cwb extends fwb {
    public final fwb c;
    public final Object[][] d;
    public final fwb[] e;
    public final fwb f;

    public cwb(fwb fwbVar, Object[][] objArr, fwb[] fwbVarArr, fwb fwbVar2) {
        this.c = fwbVar;
        this.d = objArr;
        this.e = fwbVarArr;
        this.f = fwbVar2;
    }

    @Override
    public final Object c(l55 l55Var) {
        Object c = this.c.c(l55Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (fwb.b(c, obj)) {
                        return this.e[i].c(l55Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(l55Var);
    }
}
