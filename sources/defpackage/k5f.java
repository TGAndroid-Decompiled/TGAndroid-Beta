package defpackage;

import java.io.Serializable;
public abstract class k5f {
    public static pkb a(pkb pkbVar) {
        if (!(pkbVar instanceof rkb)) {
            if (pkbVar instanceof qkb) {
                return pkbVar;
            }
            if (pkbVar instanceof Serializable) {
                return new qkb(pkbVar);
            }
            return new rkb(pkbVar);
        }
        return pkbVar;
    }
}
