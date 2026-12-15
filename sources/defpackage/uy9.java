package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class uy9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final yy9 a;

    public uy9(yy9 yy9Var) {
        this.a = yy9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        yy9 yy9Var = this.a;
        if (yy9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = yy9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = go4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(yy9Var.e).sendRequest(getgroupparticipants, new af7(yy9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
