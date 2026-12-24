package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class sq3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public sq3(int i, String str, VoIPService voIPService, boolean z) {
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
                cn.g3(new tq3((yq3) obj2, this.b, (TLMethod_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                cn.g3(new tq3((ar3) obj2, this.b, (TLMethod_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                cn.g3(new tq3((eqa) obj2, tLObject, (qpa) obj, this.d, this.b));
                return;
            case 3:
                cn.g3(new tq3((pgb) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public sq3(eqa eqaVar, qpa qpaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = eqaVar;
        this.c = qpaVar;
        this.d = z;
        this.b = i;
    }

    public sq3(pgb pgbVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = pgbVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public sq3(suc sucVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = sucVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
    }
}
