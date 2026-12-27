package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final a38 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public tn7(a38 a38Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = a38Var;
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
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) a38Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((wp7) obj5) == null) {
                    int i = kq7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dl.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    kq7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                rx1 rx1Var = (rx1) a38Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                vh7 vh7Var = (vh7) obj3;
                wf2 wf2Var = (wf2) obj2;
                fy0 fy0Var = (fy0) obj;
                if (str.startsWith("video?")) {
                    rx1Var.t6(characterStyle, false, vh7Var, wf2Var);
                    return;
                } else if (z3 && !z2) {
                    fy0Var.run();
                    rx1Var.getParentActivity();
                    g31.p(str);
                    return;
                } else {
                    rx1Var.ja(vh7Var, false, false);
                    fy0Var.run();
                    rx1Var.za(characterStyle, str, false, wf2Var, vh7Var);
                    return;
                }
        }
    }
}
