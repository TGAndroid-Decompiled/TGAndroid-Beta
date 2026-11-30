package defpackage;

import java.io.Serializable;
public abstract class g4f {
    public static jjb a(jjb jjbVar) {
        if (!(jjbVar instanceof ljb)) {
            if (jjbVar instanceof kjb) {
                return jjbVar;
            }
            if (jjbVar instanceof Serializable) {
                return new kjb(jjbVar);
            }
            return new ljb(jjbVar);
        }
        return jjbVar;
    }
}
