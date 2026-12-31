package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class vl3 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;

    public vl3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                pm.h3(new wl3((bm3) obj2, this.b, (oee) obj, this.d, tLObject, (byte) 0));
                return;
            case 1:
                pm.h3(new wl3((g1a) obj2, this.b, (oee) obj, this.d, tLObject, (byte) 1));
                return;
            case 2:
                pm.h3(new wl3((hba) obj2, tLObject, (waa) obj, this.d, this.b));
                return;
            case 3:
                pm.h3(new wl3((c0b) obj2, (int[]) obj, tLObject, this.b, this.d));
                return;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, jxbVar);
                return;
        }
    }

    public vl3(hba hbaVar, waa waaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = hbaVar;
        this.c = waaVar;
        this.d = z;
        this.b = i;
    }

    public vl3(c0b c0bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = c0bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public vl3(kgf kgfVar, int i, oee oeeVar, boolean z, byte b) {
        this.a = b;
        this.e = kgfVar;
        this.b = i;
        this.c = oeeVar;
        this.d = z;
    }
}
