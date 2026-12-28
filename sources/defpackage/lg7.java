package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lg7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final uv7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public lg7(uv7 uv7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = uv7Var;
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
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) uv7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                b9c b9cVar = (b9c) obj;
                if (((ti7) obj5) == null) {
                    int i = gj7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qk.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (b9cVar instanceof g9c)) {
                    gj7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                yv1 yv1Var = (yv1) uv7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                xa7 xa7Var = (xa7) obj3;
                od2 od2Var = (od2) obj2;
                fx0 fx0Var = (fx0) obj;
                if (str.startsWith("video?")) {
                    yv1Var.t6(characterStyle, false, xa7Var, od2Var);
                    return;
                } else if (z3 && !z2) {
                    fx0Var.run();
                    yv1Var.getParentActivity();
                    e21.p(str);
                    return;
                } else {
                    yv1Var.ja(xa7Var, false, false);
                    fx0Var.run();
                    yv1Var.za(characterStyle, str, false, od2Var, xa7Var);
                    return;
                }
        }
    }
}
