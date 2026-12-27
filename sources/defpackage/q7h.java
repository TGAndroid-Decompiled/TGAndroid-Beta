package defpackage;

import java.io.Serializable;
public abstract class q7h {
    public static ozb a(ozb ozbVar) {
        if (!(ozbVar instanceof qzb)) {
            if (ozbVar instanceof pzb) {
                return ozbVar;
            }
            if (ozbVar instanceof Serializable) {
                return new pzb(ozbVar);
            }
            return new qzb(ozbVar);
        }
        return ozbVar;
    }
}
