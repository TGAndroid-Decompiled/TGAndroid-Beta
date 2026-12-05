package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tj1(ly3 ly3Var, boolean z, TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults, String str) {
        this.a = (byte) 4;
        this.c = ly3Var;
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
                pl.e3(new rda((KeyEvent.Callback) ((jk1) obj3), tL_error, (Object) ((TwoStepVerificationActivity) obj), (Object) ((Activity) obj2), this.b, tLObject, (byte) 2));
                return;
            case 1:
                pl.e3(new kf7((Object) ((bw1) obj3), (Object) ((dr1) obj), (Object) tLObject, (Object) ((qn1) obj2), this.b, (byte) 7));
                return;
            case 2:
                pl.e3(new rda((gb2) obj3, (TLRPC.TL_channels_toggleUsername) obj, tLObject, (TLRPC.TL_username) obj2, this.b, tL_error));
                return;
            case 3:
                pl.e3(new rda((g33) obj3, tLObject, (b61) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                pl.e3(new kf7((ly3) obj3, tLObject, this.b, (TLRPC.TL_messages_getInlineBotResults) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                pl.e3(new kf7((a44) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                pl.e3(new kf7((qa4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (qd) obj2, (byte) 13));
                return;
            default:
                pl.e3(new rda((KeyEvent.Callback) ((d2b) obj3), tL_error, (Object) ((t85) obj2), (Object) ((TwoStepVerificationActivity) obj), this.b, tLObject, (byte) 14));
                return;
        }
    }

    public tj1(d2b d2bVar, t85 t85Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = d2bVar;
        this.e = t85Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public tj1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public tj1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
