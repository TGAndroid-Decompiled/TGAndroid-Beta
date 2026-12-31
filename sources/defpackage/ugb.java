package defpackage;
public final class ugb extends bhb {
    public final String c;
    public final bhb[] d;

    public ugb(String str, bhb[] bhbVarArr) {
        this.c = str;
        this.d = bhbVarArr;
    }

    @Override
    public final java.lang.Object c(defpackage.wz4 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.c(wz4):java.lang.Object");
    }

    public final Object i(wz4 wz4Var, int i) {
        bhb[] bhbVarArr = this.d;
        if (i < bhbVarArr.length) {
            return bhbVarArr[i].c(wz4Var);
        }
        return null;
    }
}
