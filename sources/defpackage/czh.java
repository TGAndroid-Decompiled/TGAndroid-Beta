package defpackage;

import java.io.Serializable;
public abstract class czh {
    public static qnb a(qnb qnbVar) {
        if (!(qnbVar instanceof snb)) {
            if (qnbVar instanceof rnb) {
                return qnbVar;
            }
            if (qnbVar instanceof Serializable) {
                return new rnb(qnbVar);
            }
            return new snb(qnbVar);
        }
        return qnbVar;
    }
}
