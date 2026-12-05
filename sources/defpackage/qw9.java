package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class qw9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final uw9 a;

    public qw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        uw9 uw9Var = this.a;
        if (uw9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = uw9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = tg4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(uw9Var.e).sendRequest(getgroupparticipants, new gd7(uw9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
