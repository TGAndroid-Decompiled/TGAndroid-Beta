package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
public final class t4f implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public t4f(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new cva((Object) ((u4f) this.b), (Object) tLObject, (String) this.c, (Object) ((bf) this.d), (byte) 17));
                return;
            case 1:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (jxbVar == null) {
                    Utilities.e.b(new cva((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 21));
                    return;
                } else {
                    pm.h3(new mwe(twoStepVerificationActivity, jxbVar, (byte) 20));
                    return;
                }
            case 2:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((znc) this.c, (vje) this.d, tLObject, jxbVar);
                return;
            case 3:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (ruf) this.d, tLObject, jxbVar);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (ruf) this.d, tLObject, jxbVar);
                return;
        }
    }
}
