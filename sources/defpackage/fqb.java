package defpackage;
public final class fqb extends mqb {
    public final String c;
    public final mqb[] d;

    public fqb(String str, mqb[] mqbVarArr) {
        this.c = str;
        this.d = mqbVarArr;
    }

    @Override
    public final java.lang.Object c(defpackage.r15 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fqb.c(r15):java.lang.Object");
    }

    public final Object i(r15 r15Var, int i) {
        mqb[] mqbVarArr = this.d;
        if (i < mqbVarArr.length) {
            return mqbVarArr[i].c(r15Var);
        }
        return null;
    }
}
