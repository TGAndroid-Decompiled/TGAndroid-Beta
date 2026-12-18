package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class m6a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final q6a a;

    public m6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        q6a q6aVar = this.a;
        if (q6aVar.S == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = q6aVar.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ny6.e(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(q6aVar.e).sendRequest(getgroupparticipants, new vk7(q6aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
