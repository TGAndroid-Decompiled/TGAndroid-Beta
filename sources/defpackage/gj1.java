package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gj1(qx3 qx3Var, boolean z, TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = qx3Var;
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
                gl.d3(new tba((KeyEvent.Callback) ((wj1) obj3), tL_error, (Object) ((TwoStepVerificationActivity) obj), (Object) ((Activity) obj2), this.b, tLObject, (byte) 2));
                return;
            case 1:
                gl.d3(new ge7((Object) ((ov1) obj3), (Object) ((qq1) obj), (Object) tLObject, (Object) ((dn1) obj2), this.b, (byte) 7));
                return;
            case 2:
                gl.d3(new tba((ta2) obj3, (TLRPC.TL_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                return;
            case 3:
                gl.d3(new tba((n23) obj3, tLObject, (o51) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                gl.d3(new ge7((qx3) obj3, tLObject, this.b, (TLRPC.TL_messages_getInlineBotResults) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                gl.d3(new ge7((f34) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                gl.d3(new ge7((x94) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (hd) obj2, (byte) 13));
                return;
            default:
                gl.d3(new tba((KeyEvent.Callback) ((wza) obj3), tL_error, (Object) ((q75) obj2), (Object) ((TwoStepVerificationActivity) obj), this.b, tLObject, (byte) 13));
                return;
        }
    }

    public gj1(wza wzaVar, q75 q75Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = wzaVar;
        this.e = q75Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public gj1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public gj1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
