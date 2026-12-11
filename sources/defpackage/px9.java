package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class px9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final tx9 a;

    public px9(tx9 tx9Var) {
        this.a = tx9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        tx9 tx9Var = this.a;
        if (tx9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = tx9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ah4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(tx9Var.e).sendRequest(getgroupparticipants, new de7(tx9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
