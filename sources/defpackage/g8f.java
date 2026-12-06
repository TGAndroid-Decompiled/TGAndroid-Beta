package defpackage;

import java.io.Serializable;
public abstract class g8f {
    public static dnb a(dnb dnbVar) {
        if (!(dnbVar instanceof fnb)) {
            if (dnbVar instanceof enb) {
                return dnbVar;
            }
            if (dnbVar instanceof Serializable) {
                return new enb(dnbVar);
            }
            return new fnb(dnbVar);
        }
        return dnbVar;
    }
}
