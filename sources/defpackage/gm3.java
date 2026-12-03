package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gm3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public gm3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 3;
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
                pl.e3(new em3((km3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                pl.e3(new em3((mm3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                pl.e3(new em3((dda) obj2, tLObject, (pca) obj, this.d, this.b));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public gm3(dda ddaVar, pca pcaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = ddaVar;
        this.c = pcaVar;
        this.d = z;
        this.b = i;
    }

    public gm3(lfc lfcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = lfcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }
}
