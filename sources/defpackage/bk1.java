package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bk1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bk1(hz3 hz3Var, boolean z, TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = hz3Var;
        this.b = z;
        this.d = tLMethod_messages_getInlineBotResults;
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
                bm.g3(new kha((KeyEvent.Callback) ((sk1) obj3), tL_error, (Object) ((TwoStepVerificationActivity) obj), (Object) ((Activity) obj2), this.b, tLObject, (byte) 2));
                return;
            case 1:
                bm.g3(new oi7((Object) ((zv1) obj3), (Object) ((er1) obj), (Object) tLObject, (Object) ((tn1) obj2), this.b, (byte) 7));
                return;
            case 2:
                bm.g3(new kha((qb2) obj3, (TLMethod_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                return;
            case 3:
                bm.g3(new kha((y33) obj3, tLObject, (l61) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                bm.g3(new oi7((hz3) obj3, tLObject, this.b, (TLMethod_messages_getInlineBotResults) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                bm.g3(new oi7((v44) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                bm.g3(new oi7((lb4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (de) obj2, (byte) 13));
                return;
            default:
                bm.g3(new kha((KeyEvent.Callback) ((o6b) obj3), tL_error, (Object) ((hb5) obj2), (Object) ((TwoStepVerificationActivity) obj), this.b, tLObject, (byte) 14));
                return;
        }
    }

    public bk1(o6b o6bVar, hb5 hb5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = o6bVar;
        this.e = hb5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public bk1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public bk1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
