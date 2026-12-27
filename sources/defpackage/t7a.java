package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
public final class t7a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final x7a a;

    public t7a(x7a x7aVar) {
        this.a = x7aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        x7a x7aVar = this.a;
        if (x7aVar.S == null) {
            return;
        }
        ggd ggdVar = new ggd();
        ggdVar.call = x7aVar.f;
        ggdVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = qz6.f(iArr[i], i, 1, ggdVar.sources);
        }
        ConnectionsManager.getInstance(x7aVar.e).sendRequest(ggdVar, new zl7(x7aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
