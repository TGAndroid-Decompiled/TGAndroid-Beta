package defpackage;

import java.io.Serializable;
public abstract class rlf {
    public static sxb a(sxb sxbVar) {
        if (!(sxbVar instanceof uxb)) {
            if (sxbVar instanceof txb) {
                return sxbVar;
            }
            if (sxbVar instanceof Serializable) {
                return new txb(sxbVar);
            }
            return new uxb(sxbVar);
        }
        return sxbVar;
    }
}
