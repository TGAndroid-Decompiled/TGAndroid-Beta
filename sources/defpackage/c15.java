package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class c15 implements nbf {
    public final byte a;
    public final ubf b;

    public c15(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    ubfVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    ubfVar.a(null);
                    return;
                }
            case 1:
                Float f = (Float) obj2;
                int i = LocalTranslate.a;
                ubfVar.a((String) obj);
                return;
            default:
                ved vedVar = (ved) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (vedVar instanceof wed) {
                    ubfVar.a(((wed) vedVar).sets);
                    return;
                } else {
                    ubfVar.a(new ArrayList());
                    return;
                }
        }
    }
}
