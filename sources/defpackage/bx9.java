package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class bx9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final fx9 a;

    public bx9(fx9 fx9Var) {
        this.a = fx9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        fx9 fx9Var = this.a;
        if (fx9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = fx9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = xg4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(fx9Var.e).sendRequest(getgroupparticipants, new jd7(fx9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
