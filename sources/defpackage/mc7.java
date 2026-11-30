package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final hq7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mc7(hq7 hq7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = hq7Var;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) hq7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((qe7) obj5) == null) {
                    int i = ef7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jj.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    ef7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                cv1 cv1Var = (cv1) hq7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                a77 a77Var = (a77) obj3;
                fc2 fc2Var = (fc2) obj2;
                tu0 tu0Var = (tu0) obj;
                if (str.startsWith("video?")) {
                    cv1Var.l6(characterStyle, false, a77Var, fc2Var);
                    return;
                } else if (z3 && !z2) {
                    tu0Var.run();
                    cv1Var.getParentActivity();
                    n01.p(str);
                    return;
                } else {
                    cv1Var.X9(a77Var, false, false);
                    tu0Var.run();
                    cv1Var.na(characterStyle, str, false, fc2Var, a77Var);
                    return;
                }
        }
    }
}
