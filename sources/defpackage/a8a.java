package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
public final class a8a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final e8a a;

    public a8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        e8a e8aVar = this.a;
        if (e8aVar.S == null) {
            return;
        }
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = e8aVar.f;
        tLMethod_phone_getGroupParticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = yz6.e(iArr[i], i, 1, tLMethod_phone_getGroupParticipants.sources);
        }
        ConnectionsManager.getInstance(e8aVar.e).sendRequest(tLMethod_phone_getGroupParticipants, new im7(e8aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
