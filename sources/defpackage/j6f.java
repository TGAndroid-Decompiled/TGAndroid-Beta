package defpackage;

import java.io.Serializable;
public abstract class j6f {
    public static ilb a(ilb ilbVar) {
        if (!(ilbVar instanceof klb)) {
            if (ilbVar instanceof jlb) {
                return ilbVar;
            }
            if (ilbVar instanceof Serializable) {
                return new jlb(ilbVar);
            }
            return new klb(ilbVar);
        }
        return ilbVar;
    }
}
