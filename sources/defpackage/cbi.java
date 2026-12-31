package defpackage;

import java.io.Serializable;
public abstract class cbi {
    public static nib a(nib nibVar) {
        if (!(nibVar instanceof pib)) {
            if (nibVar instanceof oib) {
                return nibVar;
            }
            if (nibVar instanceof Serializable) {
                return new oib(nibVar);
            }
            return new pib(nibVar);
        }
        return nibVar;
    }
}
