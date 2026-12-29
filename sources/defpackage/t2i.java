package defpackage;

import java.io.Serializable;
public abstract class t2i {
    public static ypb a(ypb ypbVar) {
        if (!(ypbVar instanceof aqb)) {
            if (ypbVar instanceof zpb) {
                return ypbVar;
            }
            if (ypbVar instanceof Serializable) {
                return new zpb(ypbVar);
            }
            return new aqb(ypbVar);
        }
        return ypbVar;
    }
}
