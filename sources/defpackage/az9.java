package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class az9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final ez9 a;

    public az9(ez9 ez9Var) {
        this.a = ez9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        ez9 ez9Var = this.a;
        if (ez9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = ez9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = jo4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(ez9Var.e).sendRequest(getgroupparticipants, new gf7(ez9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
