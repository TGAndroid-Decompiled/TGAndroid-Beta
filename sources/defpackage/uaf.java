package defpackage;
public abstract class uaf {
    public static final Object a(l1a l1aVar, l1a l1aVar2, ov4 ov4Var) {
        Object tr2Var;
        Object C;
        try {
            nfc.a(2, ov4Var);
            tr2Var = ov4Var.invoke(l1aVar2, l1aVar);
        } catch (Throwable th) {
            tr2Var = new tr2(th, false);
        }
        xz2 xz2Var = xz2.a;
        if (tr2Var != xz2Var && (C = l1aVar.C(tr2Var)) != qnd.b) {
            if (!(C instanceof tr2)) {
                return qnd.a(C);
            }
            throw ((tr2) C).a;
        }
        return xz2Var;
    }
}
