package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qh7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final tw7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public qh7(tw7 tw7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = tw7Var;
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
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) tw7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((bk7) obj5) == null) {
                    int i = pk7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dk.c0(i, tL_error, eVar, tLMethod, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    pk7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                zv1 zv1Var = (zv1) tw7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                fc7 fc7Var = (fc7) obj3;
                yd2 yd2Var = (yd2) obj2;
                tw0 tw0Var = (tw0) obj;
                if (str.startsWith("video?")) {
                    zv1Var.l6(characterStyle, false, fc7Var, yd2Var);
                    return;
                } else if (z3 && !z2) {
                    tw0Var.run();
                    zv1Var.getParentActivity();
                    s11.p(str);
                    return;
                } else {
                    zv1Var.X9(fc7Var, false, false);
                    tw0Var.run();
                    zv1Var.na(characterStyle, str, false, yd2Var, fc7Var);
                    return;
                }
        }
    }
}
