package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class tu9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final xu9 a;

    public tu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        xu9 xu9Var = this.a;
        if (xu9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = xu9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = nf4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(xu9Var.e).sendRequest(getgroupparticipants, new zb7(xu9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
