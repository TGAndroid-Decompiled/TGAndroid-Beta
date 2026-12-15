package defpackage;

import java.io.Serializable;
public abstract class bbf {
    public static tpb a(tpb tpbVar) {
        if (!(tpbVar instanceof vpb)) {
            if (tpbVar instanceof upb) {
                return tpbVar;
            }
            if (tpbVar instanceof Serializable) {
                return new upb(tpbVar);
            }
            return new vpb(tpbVar);
        }
        return tpbVar;
    }
}
