package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kb7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final ap7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public kb7(ap7 ap7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ap7Var;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ce7 ce7Var = (ce7) ap7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((od7) obj5) == null) {
                    int i = ce7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ij.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    ce7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                cv1 cv1Var = (cv1) ap7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                y57 y57Var = (y57) obj3;
                ec2 ec2Var = (ec2) obj2;
                tu0 tu0Var = (tu0) obj;
                if (str.startsWith("video?")) {
                    cv1Var.l6(characterStyle, false, y57Var, ec2Var);
                    return;
                } else if (z3 && !z2) {
                    tu0Var.run();
                    cv1Var.getParentActivity();
                    n01.p(str);
                    return;
                } else {
                    cv1Var.Y9(y57Var, false, false);
                    tu0Var.run();
                    cv1Var.oa(characterStyle, str, false, ec2Var, y57Var);
                    return;
                }
        }
    }
}
