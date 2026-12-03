package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fe7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final zr7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fe7(zr7 zr7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = zr7Var;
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
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) zr7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((kg7) obj5) == null) {
                    int i = yg7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qj.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    yg7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                bw1 bw1Var = (bw1) zr7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                s87 s87Var = (s87) obj3;
                ld2 ld2Var = (ld2) obj2;
                rv0 rv0Var = (rv0) obj;
                if (str.startsWith("video?")) {
                    bw1Var.m6(characterStyle, false, s87Var, ld2Var);
                    return;
                } else if (z3 && !z2) {
                    rv0Var.run();
                    bw1Var.getParentActivity();
                    k11.p(str);
                    return;
                } else {
                    bw1Var.Y9(s87Var, false, false);
                    rv0Var.run();
                    bw1Var.oa(characterStyle, str, false, ld2Var, s87Var);
                    return;
                }
        }
    }
}
