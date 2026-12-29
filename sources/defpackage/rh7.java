package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final ax7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public rh7(ax7 ax7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ax7Var;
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
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) ax7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                sbc sbcVar = (sbc) obj;
                if (((yj7) obj5) == null) {
                    int i = mk7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qk.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (sbcVar instanceof xbc)) {
                    mk7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                yv1 yv1Var = (yv1) ax7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                dc7 dc7Var = (dc7) obj3;
                pd2 pd2Var = (pd2) obj2;
                kw0 kw0Var = (kw0) obj;
                if (str.startsWith("video?")) {
                    yv1Var.t6(characterStyle, false, dc7Var, pd2Var);
                    return;
                } else if (z3 && !z2) {
                    kw0Var.run();
                    yv1Var.getParentActivity();
                    f21.p(str);
                    return;
                } else {
                    yv1Var.ja(dc7Var, false, false);
                    kw0Var.run();
                    yv1Var.za(characterStyle, str, false, pd2Var, dc7Var);
                    return;
                }
        }
    }
}
