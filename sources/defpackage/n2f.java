package defpackage;

import java.io.Serializable;
public abstract class n2f {
    public static cib a(cib cibVar) {
        if (!(cibVar instanceof eib)) {
            if (cibVar instanceof dib) {
                return cibVar;
            }
            if (cibVar instanceof Serializable) {
                return new dib(cibVar);
            }
            return new eib(cibVar);
        }
        return cibVar;
    }
}
