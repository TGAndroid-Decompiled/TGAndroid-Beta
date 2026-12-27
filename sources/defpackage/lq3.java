package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lq3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public lq3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                an.h3(new mq3((rq3) obj2, this.b, (sad) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                an.h3(new mq3((tq3) obj2, this.b, (sad) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                an.h3(new mq3((wpa) obj2, tLObject, (ipa) obj, this.d, this.b));
                return;
            case 3:
                an.h3(new mq3((jgb) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public lq3(wpa wpaVar, ipa ipaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = wpaVar;
        this.c = ipaVar;
        this.d = z;
        this.b = i;
    }

    public lq3(jgb jgbVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = jgbVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public lq3(wde wdeVar, int i, sad sadVar, boolean z, byte b) {
        this.a = b;
        this.e = wdeVar;
        this.b = i;
        this.c = sadVar;
        this.d = z;
    }
}
