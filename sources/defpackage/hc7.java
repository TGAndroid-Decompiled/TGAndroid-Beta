package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hc7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final kp7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public hc7(kp7 kp7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = kp7Var;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) kp7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((ke7) obj5) == null) {
                    int i = ye7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jk.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    ye7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                zv1 zv1Var = (zv1) kp7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                s67 s67Var = (s67) obj3;
                bd2 bd2Var = (bd2) obj2;
                tv0 tv0Var = (tv0) obj;
                if (str.startsWith("video?")) {
                    zv1Var.m6(characterStyle, false, s67Var, bd2Var);
                    return;
                } else if (z3 && !z2) {
                    tv0Var.run();
                    zv1Var.getParentActivity();
                    m11.p(str);
                    return;
                } else {
                    zv1Var.Z9(s67Var, false, false);
                    tv0Var.run();
                    zv1Var.pa(characterStyle, str, false, bd2Var, s67Var);
                    return;
                }
        }
    }
}
