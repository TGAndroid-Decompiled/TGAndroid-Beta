package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final r28 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public cn7(r28 r28Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = r28Var;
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
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) r28Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((op7) obj5) == null) {
                    int i = cq7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    el.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cq7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                wx1 wx1Var = (wx1) r28Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                qh7 qh7Var = (qh7) obj3;
                dg2 dg2Var = (dg2) obj2;
                jy0 jy0Var = (jy0) obj;
                if (str.startsWith("video?")) {
                    wx1Var.s6(characterStyle, false, qh7Var, dg2Var);
                    return;
                } else if (z3 && !z2) {
                    jy0Var.run();
                    wx1Var.getParentActivity();
                    k31.p(str);
                    return;
                } else {
                    wx1Var.ga(qh7Var, false, false);
                    jy0Var.run();
                    wx1Var.wa(characterStyle, str, false, dg2Var, qh7Var);
                    return;
                }
        }
    }
}
