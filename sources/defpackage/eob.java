package defpackage;
public final class eob extends lob {
    public final String c;
    public final lob[] d;

    public eob(String str, lob[] lobVarArr) {
        this.c = str;
        this.d = lobVarArr;
    }

    @Override
    public final java.lang.Object c(defpackage.m25 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eob.c(m25):java.lang.Object");
    }

    public final Object i(m25 m25Var, int i) {
        lob[] lobVarArr = this.d;
        if (i < lobVarArr.length) {
            return lobVarArr[i].c(m25Var);
        }
        return null;
    }
}
