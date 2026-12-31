package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ed7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final ss7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ed7(ss7 ss7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ss7Var;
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
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) ss7Var;
                jxb jxbVar = (jxb) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                w7c w7cVar = (w7c) obj;
                if (((sf7) obj5) == null) {
                    int i = gg7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sk.c0(i, jxbVar, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (w7cVar instanceof b8c)) {
                    gg7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                wu1 wu1Var = (wu1) ss7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                z77 z77Var = (z77) obj3;
                hc2 hc2Var = (hc2) obj2;
                zv0 zv0Var = (zv0) obj;
                if (str.startsWith("video?")) {
                    wu1Var.t6(characterStyle, false, z77Var, hc2Var);
                    return;
                } else if (z3 && !z2) {
                    zv0Var.run();
                    wu1Var.getParentActivity();
                    j4h.p(str);
                    return;
                } else {
                    wu1Var.ja(z77Var, false, false);
                    zv0Var.run();
                    wu1Var.za(characterStyle, str, false, hc2Var, z77Var);
                    return;
                }
        }
    }
}
