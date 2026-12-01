package defpackage;

import java.io.Serializable;
public abstract class j5f {
    public static okb a(okb okbVar) {
        if (!(okbVar instanceof qkb)) {
            if (okbVar instanceof pkb) {
                return okbVar;
            }
            if (okbVar instanceof Serializable) {
                return new pkb(okbVar);
            }
            return new qkb(okbVar);
        }
        return okbVar;
    }
}
