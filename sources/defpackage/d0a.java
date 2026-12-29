package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
public final class d0a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final g0a a;

    public d0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override
    public final void run(long j, int[] iArr) {
        g0a g0aVar = this.a;
        if (g0aVar.S == null) {
            return;
        }
        bbe bbeVar = new bbe();
        bbeVar.call = g0aVar.f;
        bbeVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = zt6.g(iArr[i], i, 1, bbeVar.sources);
        }
        ConnectionsManager.getInstance(g0aVar.e).sendRequest(bbeVar, new eg7(g0aVar, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
