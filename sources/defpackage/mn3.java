package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mn3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public mn3(int i, String str, VoIPService voIPService, boolean z) {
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
                nm.h3(new nn3((sn3) obj2, this.b, (n5e) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                nm.h3(new nn3((un3) obj2, this.b, (n5e) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                nm.h3(new nn3((oha) obj2, tLObject, (aha) obj, this.d, this.b));
                return;
            case 3:
                nm.h3(new nn3((y6b) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public mn3(oha ohaVar, aha ahaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = ohaVar;
        this.c = ahaVar;
        this.d = z;
        this.b = i;
    }

    public mn3(y6b y6bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = y6bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public mn3(f8f f8fVar, int i, n5e n5eVar, boolean z, byte b) {
        this.a = b;
        this.e = f8fVar;
        this.b = i;
        this.c = n5eVar;
        this.d = z;
    }
}
