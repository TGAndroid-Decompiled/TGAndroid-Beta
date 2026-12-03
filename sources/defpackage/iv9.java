package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class iv9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final mv9 a;

    public iv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        mv9 mv9Var = this.a;
        if (mv9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = mv9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ig4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(mv9Var.e).sendRequest(getgroupparticipants, new rc7(mv9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
