package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class pu9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final tu9 a;

    public pu9(tu9 tu9Var) {
        this.a = tu9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        tu9 tu9Var = this.a;
        if (tu9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = tu9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = nf4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(tu9Var.e).sendRequest(getgroupparticipants, new zb7(tu9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
