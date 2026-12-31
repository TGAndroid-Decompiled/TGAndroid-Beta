package defpackage;

import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class my4 implements rjf {
    public final byte a;
    public final yjf b;

    public my4(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                krd krdVar = (krd) obj;
                jxb jxbVar = (jxb) obj2;
                if (krdVar != null) {
                    yjfVar.a(krdVar.attributes);
                    return;
                } else {
                    yjfVar.a(null);
                    return;
                }
            case 1:
                Float f = (Float) obj2;
                int i = LocalTranslate.a;
                yjfVar.a((String) obj);
                return;
            default:
                cnd cndVar = (cnd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (cndVar instanceof dnd) {
                    yjfVar.a(((dnd) cndVar).sets);
                    return;
                } else {
                    yjfVar.a(new ArrayList());
                    return;
                }
        }
    }
}
