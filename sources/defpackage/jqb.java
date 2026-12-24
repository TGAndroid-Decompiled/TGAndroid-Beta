package defpackage;
public final class jqb extends mqb {
    public final mqb c;
    public final Object[][] d;
    public final mqb[] e;
    public final mqb f;

    public jqb(mqb mqbVar, Object[][] objArr, mqb[] mqbVarArr, mqb mqbVar2) {
        this.c = mqbVar;
        this.d = objArr;
        this.e = mqbVarArr;
        this.f = mqbVar2;
    }

    @Override
    public final Object c(r15 r15Var) {
        Object c = this.c.c(r15Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (mqb.b(c, obj)) {
                        return this.e[i].c(r15Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(r15Var);
    }
}
