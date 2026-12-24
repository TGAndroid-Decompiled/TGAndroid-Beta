package defpackage;

import java.io.Serializable;
public abstract class hef {
    public static zrb a(zrb zrbVar) {
        if (!(zrbVar instanceof bsb)) {
            if (zrbVar instanceof asb) {
                return zrbVar;
            }
            if (zrbVar instanceof Serializable) {
                return new asb(zrbVar);
            }
            return new bsb(zrbVar);
        }
        return zrbVar;
    }
}
