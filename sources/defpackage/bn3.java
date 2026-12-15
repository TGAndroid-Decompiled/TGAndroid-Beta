package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bn3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public bn3(int i, String str, VoIPService voIPService, boolean z) {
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
                bm.f3(new zm3((fn3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                bm.f3(new zm3((hn3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                bm.f3(new zm3((qga) obj2, tLObject, (cga) obj, this.d, this.b));
                return;
            case 3:
                bm.f3(new zm3((u6b) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public bn3(qga qgaVar, cga cgaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = qgaVar;
        this.c = cgaVar;
        this.d = z;
        this.b = i;
    }

    public bn3(u6b u6bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = u6bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public bn3(rjc rjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = rjcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }
}
