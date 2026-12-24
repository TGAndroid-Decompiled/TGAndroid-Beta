package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rn7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final f38 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public rn7(f38 f38Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = f38Var;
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
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) f38Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((bq7) obj5) == null) {
                    int i = pq7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    el.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    pq7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                yx1 yx1Var = (yx1) f38Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                fi7 fi7Var = (fi7) obj3;
                eg2 eg2Var = (eg2) obj2;
                ky0 ky0Var = (ky0) obj;
                if (str.startsWith("video?")) {
                    yx1Var.s6(characterStyle, false, fi7Var, eg2Var);
                    return;
                } else if (z3 && !z2) {
                    ky0Var.run();
                    yx1Var.getParentActivity();
                    m31.p(str);
                    return;
                } else {
                    yx1Var.fa(fi7Var, false, false);
                    ky0Var.run();
                    yx1Var.va(characterStyle, str, false, eg2Var, fi7Var);
                    return;
                }
        }
    }
}
