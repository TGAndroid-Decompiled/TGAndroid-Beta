package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class su9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final wu9 a;

    public su9(wu9 wu9Var) {
        this.a = wu9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        wu9 wu9Var = this.a;
        if (wu9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = wu9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = of4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(wu9Var.e).sendRequest(getgroupparticipants, new zb7(wu9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
