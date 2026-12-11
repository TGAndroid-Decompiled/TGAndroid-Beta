package defpackage;

import java.io.Serializable;
public abstract class s8f {
    public static vnb a(vnb vnbVar) {
        if (!(vnbVar instanceof xnb)) {
            if (vnbVar instanceof wnb) {
                return vnbVar;
            }
            if (vnbVar instanceof Serializable) {
                return new wnb(vnbVar);
            }
            return new xnb(vnbVar);
        }
        return vnbVar;
    }
}
