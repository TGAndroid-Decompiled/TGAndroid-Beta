package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class jv9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final nv9 a;

    public jv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        nv9 nv9Var = this.a;
        if (nv9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = nv9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = jg4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(nv9Var.e).sendRequest(getgroupparticipants, new sc7(nv9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
