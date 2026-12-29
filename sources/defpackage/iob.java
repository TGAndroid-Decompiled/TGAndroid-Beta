package defpackage;
public final class iob extends lob {
    public final lob c;
    public final Object[][] d;
    public final lob[] e;
    public final lob f;

    public iob(lob lobVar, Object[][] objArr, lob[] lobVarArr, lob lobVar2) {
        this.c = lobVar;
        this.d = objArr;
        this.e = lobVarArr;
        this.f = lobVar2;
    }

    @Override
    public final Object c(m25 m25Var) {
        Object c = this.c.c(m25Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (lob.b(c, obj)) {
                        return this.e[i].c(m25Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(m25Var);
    }
}
