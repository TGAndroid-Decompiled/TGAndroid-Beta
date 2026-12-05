package defpackage;

import java.io.Serializable;
public abstract class b8f {
    public static vmb a(vmb vmbVar) {
        if (!(vmbVar instanceof xmb)) {
            if (vmbVar instanceof wmb) {
                return vmbVar;
            }
            if (vmbVar instanceof Serializable) {
                return new wmb(vmbVar);
            }
            return new xmb(vmbVar);
        }
        return vmbVar;
    }
}
