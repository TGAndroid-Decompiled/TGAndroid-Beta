package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class al1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public al1(c24 c24Var, boolean z, TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = c24Var;
        this.b = z;
        this.d = tL_messages_getInlineBotResults;
        this.e = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cm.f3(new una((rl1) obj3, tL_error, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                cm.f3(new bn7((Object) ((zw1) obj3), (Object) ((es1) obj), (Object) tLObject, (Object) ((so1) obj2), this.b, (byte) 7));
                return;
            case 2:
                cm.f3(new una((uc2) obj3, (TLRPC.TL_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                return;
            case 3:
                cm.f3(new una((g53) obj3, tLObject, (f71) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                cm.f3(new bn7((c24) obj3, tLObject, this.b, (TLRPC.TL_messages_getInlineBotResults) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                cm.f3(new bn7((q74) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                cm.f3(new bn7((bf4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (ee) obj2, (byte) 13));
                return;
            default:
                cm.f3(new una((pcb) obj3, tL_error, (of5) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public al1(pcb pcbVar, of5 of5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = pcbVar;
        this.e = of5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public al1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public al1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
