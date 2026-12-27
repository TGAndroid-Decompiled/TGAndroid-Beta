package defpackage;
public final class sxb extends zxb {
    public final String c;
    public final zxb[] d;

    public sxb(String str, zxb[] zxbVarArr) {
        this.c = str;
        this.d = zxbVarArr;
    }

    @Override
    public final java.lang.Object c(defpackage.m65 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxb.c(m65):java.lang.Object");
    }

    public final Object i(m65 m65Var, int i) {
        zxb[] zxbVarArr = this.d;
        if (i < zxbVarArr.length) {
            return zxbVarArr[i].c(m65Var);
        }
        return null;
    }
}
