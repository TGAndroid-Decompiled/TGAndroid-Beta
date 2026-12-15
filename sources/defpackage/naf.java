package defpackage;

import java.io.Serializable;
public abstract class naf {
    public static gpb a(gpb gpbVar) {
        if (!(gpbVar instanceof ipb)) {
            if (gpbVar instanceof hpb) {
                return gpbVar;
            }
            if (gpbVar instanceof Serializable) {
                return new hpb(gpbVar);
            }
            return new ipb(gpbVar);
        }
        return gpbVar;
    }
}
