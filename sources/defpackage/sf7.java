package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sf7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final nu7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sf7(nu7 nu7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = nu7Var;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) nu7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((wh7) obj5) == null) {
                    int i = li7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ck.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    li7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                hw1 hw1Var = (hw1) nu7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                ca7 ca7Var = (ca7) obj3;
                td2 td2Var = (td2) obj2;
                xw0 xw0Var = (xw0) obj;
                if (str.startsWith("video?")) {
                    hw1Var.n6(characterStyle, false, ca7Var, td2Var);
                    return;
                } else if (z3 && !z2) {
                    xw0Var.run();
                    hw1Var.getParentActivity();
                    v11.p(str);
                    return;
                } else {
                    hw1Var.Z9(ca7Var, false, false);
                    xw0Var.run();
                    hw1Var.pa(characterStyle, str, false, td2Var, ca7Var);
                    return;
                }
        }
    }
}
