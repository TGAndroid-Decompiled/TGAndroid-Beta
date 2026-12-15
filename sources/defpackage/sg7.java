package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final nv7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sg7(nv7 nv7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = nv7Var;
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
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) nv7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((wi7) obj5) == null) {
                    int i = lj7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dk.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    lj7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                gw1 gw1Var = (gw1) nv7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                ab7 ab7Var = (ab7) obj3;
                yd2 yd2Var = (yd2) obj2;
                xw0 xw0Var = (xw0) obj;
                if (str.startsWith("video?")) {
                    gw1Var.l6(characterStyle, false, ab7Var, yd2Var);
                    return;
                } else if (z3 && !z2) {
                    xw0Var.run();
                    gw1Var.getParentActivity();
                    v11.p(str);
                    return;
                } else {
                    gw1Var.V9(ab7Var, false, false);
                    xw0Var.run();
                    gw1Var.la(characterStyle, str, false, yd2Var, ab7Var);
                    return;
                }
        }
    }
}
