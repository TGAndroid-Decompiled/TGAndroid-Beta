package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class be7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final as7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public be7(as7 as7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = as7Var;
        this.e = obj;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.b = z;
        this.c = z2;
        this.r = obj5;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        Object obj = this.r;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) as7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((mg7) obj5) == null) {
                    int i = ah7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rj.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    ah7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                cw1 cw1Var = (cw1) as7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                u87 u87Var = (u87) obj3;
                md2 md2Var = (md2) obj2;
                sv0 sv0Var = (sv0) obj;
                if (str.startsWith("video?")) {
                    cw1Var.m6(characterStyle, false, u87Var, md2Var);
                    return;
                } else if (z3 && !z2) {
                    sv0Var.run();
                    cw1Var.getParentActivity();
                    l11.p(str);
                    return;
                } else {
                    cw1Var.Y9(u87Var, false, false);
                    sv0Var.run();
                    cw1Var.oa(characterStyle, str, false, md2Var, u87Var);
                    return;
                }
        }
    }
}
