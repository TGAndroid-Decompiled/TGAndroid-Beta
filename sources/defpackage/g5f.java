package defpackage;

import java.io.Serializable;
public abstract class g5f {
    public static lkb a(lkb lkbVar) {
        if (!(lkbVar instanceof nkb)) {
            if (lkbVar instanceof mkb) {
                return lkbVar;
            }
            if (lkbVar instanceof Serializable) {
                return new mkb(lkbVar);
            }
            return new nkb(lkbVar);
        }
        return lkbVar;
    }
}
