package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class js9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final ns9 a;

    public js9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        ns9 ns9Var = this.a;
        if (ns9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = ns9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = me4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(ns9Var.e).sendRequest(getgroupparticipants, new w97(ns9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
