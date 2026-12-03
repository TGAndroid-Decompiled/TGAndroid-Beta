package defpackage;

import java.io.Serializable;
public abstract class i6f {
    public static hlb a(hlb hlbVar) {
        if (!(hlbVar instanceof jlb)) {
            if (hlbVar instanceof ilb) {
                return hlbVar;
            }
            if (hlbVar instanceof Serializable) {
                return new ilb(hlbVar);
            }
            return new jlb(hlbVar);
        }
        return hlbVar;
    }
}
