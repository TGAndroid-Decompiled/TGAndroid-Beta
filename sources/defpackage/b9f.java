package defpackage;

import java.io.Serializable;
public abstract class b9f {
    public static znb a(znb znbVar) {
        if (!(znbVar instanceof bob)) {
            if (znbVar instanceof aob) {
                return znbVar;
            }
            if (znbVar instanceof Serializable) {
                return new aob(znbVar);
            }
            return new bob(znbVar);
        }
        return znbVar;
    }
}
