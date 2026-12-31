package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
public final class fu9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final iu9 a;

    public fu9(iu9 iu9Var) {
        this.a = iu9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        iu9 iu9Var = this.a;
        if (iu9Var.S == null) {
            return;
        }
        cke ckeVar = new cke();
        ckeVar.call = iu9Var.f;
        ckeVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = zo6.h(iArr[i], i, 1, ckeVar.sources);
        }
        ConnectionsManager.getInstance(iu9Var.e).sendRequest(ckeVar, new ec7(iu9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
