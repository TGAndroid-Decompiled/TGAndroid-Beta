package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jtc implements RequestDelegate {
    public final byte a;
    public final ArrayList b;
    public final ArrayList c;
    public final Runnable d;

    public jtc(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, byte b) {
        this.a = b;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.d;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = this.b;
        itc itcVar = (itc) runnable;
        switch (b) {
            case 0:
                VoIPService.lambda$startConferenceGroupCall$52(arrayList2, arrayList, itcVar, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44(arrayList2, arrayList, itcVar, tLObject, tL_error);
                return;
        }
    }
}
