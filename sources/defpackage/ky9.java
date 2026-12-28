package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
public final class ky9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final ny9 a;

    public ky9(ny9 ny9Var) {
        this.a = ny9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        ny9 ny9Var = this.a;
        if (ny9Var.S == null) {
            return;
        }
        e8e e8eVar = new e8e();
        e8eVar.call = ny9Var.f;
        e8eVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ss6.g(iArr[i], i, 1, e8eVar.sources);
        }
        ConnectionsManager.getInstance(ny9Var.e).sendRequest(e8eVar, new xe7(ny9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
