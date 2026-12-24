package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
public final class t0a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final x0a a;

    public t0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        x0a x0aVar = this.a;
        if (x0aVar.P == null) {
            return;
        }
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = x0aVar.f;
        tLMethod_phone_getGroupParticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ho4.g(iArr[i], i, 1, tLMethod_phone_getGroupParticipants.sources);
        }
        ConnectionsManager.getInstance(x0aVar.e).sendRequest(tLMethod_phone_getGroupParticipants, new ig7(x0aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
