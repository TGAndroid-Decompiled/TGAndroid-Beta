package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class rs9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final vs9 a;

    public rs9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        vs9 vs9Var = this.a;
        if (vs9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = vs9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = te4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(vs9Var.e).sendRequest(getgroupparticipants, new ta7(vs9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
