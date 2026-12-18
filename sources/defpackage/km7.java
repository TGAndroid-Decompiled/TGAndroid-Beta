package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class km7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final r18 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public km7(r18 r18Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = r18Var;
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
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) r18Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((qo7) obj5) == null) {
                    int i = ep7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ek.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    ep7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                zw1 zw1Var = (zw1) r18Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                ug7 ug7Var = (ug7) obj3;
                bf2 bf2Var = (bf2) obj2;
                lx0 lx0Var = (lx0) obj;
                if (str.startsWith("video?")) {
                    zw1Var.s6(characterStyle, false, ug7Var, bf2Var);
                    return;
                } else if (z3 && !z2) {
                    lx0Var.run();
                    zw1Var.getParentActivity();
                    l21.p(str);
                    return;
                } else {
                    zw1Var.ca(ug7Var, false, false);
                    lx0Var.run();
                    zw1Var.sa(characterStyle, str, false, bf2Var, ug7Var);
                    return;
                }
        }
    }
}
