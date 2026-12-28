package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ln3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public ln3(int i, String str, VoIPService voIPService, boolean z) {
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
                nm.h3(new mn3((rn3) obj2, this.b, (q2e) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                nm.h3(new mn3((tn3) obj2, this.b, (q2e) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                nm.h3(new mn3((vfa) obj2, tLObject, (hfa) obj, this.d, this.b));
                return;
            case 3:
                nm.h3(new mn3((f5b) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public ln3(vfa vfaVar, hfa hfaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = vfaVar;
        this.c = hfaVar;
        this.d = z;
        this.b = i;
    }

    public ln3(f5b f5bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = f5bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public ln3(o4f o4fVar, int i, q2e q2eVar, boolean z, byte b) {
        this.a = b;
        this.e = o4fVar;
        this.b = i;
        this.c = q2eVar;
        this.d = z;
    }
}
