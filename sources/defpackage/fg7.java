package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final zu7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fg7(zu7 zu7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = zu7Var;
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
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) zu7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((ji7) obj5) == null) {
                    int i = xi7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dk.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    xi7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                kw1 kw1Var = (kw1) zu7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                pa7 pa7Var = (pa7) obj3;
                vd2 vd2Var = (vd2) obj2;
                cw0 cw0Var = (cw0) obj;
                if (str.startsWith("video?")) {
                    kw1Var.m6(characterStyle, false, pa7Var, vd2Var);
                    return;
                } else if (z3 && !z2) {
                    cw0Var.run();
                    kw1Var.getParentActivity();
                    v11.p(str);
                    return;
                } else {
                    kw1Var.Y9(pa7Var, false, false);
                    cw0Var.run();
                    kw1Var.oa(characterStyle, str, false, vd2Var, pa7Var);
                    return;
                }
        }
    }
}
