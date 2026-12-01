package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nd7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final kr7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public nd7(kr7 kr7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = kr7Var;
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
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) kr7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((rf7) obj5) == null) {
                    int i = fg7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ij.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    fg7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                ov1 ov1Var = (ov1) kr7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                z77 z77Var = (z77) obj3;
                yc2 yc2Var = (yc2) obj2;
                fv0 fv0Var = (fv0) obj;
                if (str.startsWith("video?")) {
                    ov1Var.m6(characterStyle, false, z77Var, yc2Var);
                    return;
                } else if (z3 && !z2) {
                    fv0Var.run();
                    ov1Var.getParentActivity();
                    y01.p(str);
                    return;
                } else {
                    ov1Var.Y9(z77Var, false, false);
                    fv0Var.run();
                    ov1Var.oa(characterStyle, str, false, yc2Var, z77Var);
                    return;
                }
        }
    }
}
