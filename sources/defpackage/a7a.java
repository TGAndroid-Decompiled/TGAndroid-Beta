package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;
public final class a7a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final e7a a;

    public a7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        e7a e7aVar = this.a;
        if (e7aVar.S == null) {
            return;
        }
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = e7aVar.f;
        tLMethod_phone_getGroupParticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = jz6.f(iArr[i], i, 1, tLMethod_phone_getGroupParticipants.sources);
        }
        ConnectionsManager.getInstance(e7aVar.e).sendRequest(tLMethod_phone_getGroupParticipants, new rl7(e7aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
