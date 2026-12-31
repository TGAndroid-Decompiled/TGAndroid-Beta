package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c14 implements yjf {
    public final byte a;
    public final long b;
    public final Object c;

    public c14(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                e4g e4gVar = (e4g) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), e4gVar));
                    return;
                }
                return;
            case 1:
                l5b l5bVar = (l5b) obj2;
                pmd pmdVar = (pmd) obj;
                if (pmdVar != null) {
                    ws7.f(zhf.w0).d(new nx9(l5bVar, pmdVar, this.b, (byte) 5));
                    return;
                }
                return;
            case 2:
                ncb ncbVar = (ncb) obj2;
                ihd ihdVar = (ihd) obj;
                bf bfVar = ncbVar.K;
                if (bfVar != null) {
                    bfVar.b(350L);
                    ncbVar.K = null;
                }
                if (ihdVar != null && !ihdVar.participants.isEmpty()) {
                    rsb rsbVar = new rsb();
                    for (int i = 0; i < ihdVar.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
                        ?? tLObject = new TLObject();
                        bnc bncVar = channelParticipant.peer;
                        if (bncVar != null) {
                            j = nth.n(bncVar);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tLObject.user_id = j;
                        rsbVar.participants.add(tLObject);
                    }
                    ncbVar.e(j2, rsbVar);
                    return;
                }
                return;
            default:
                pm.i3(new psf((vwf) obj2, (String) obj, (byte) 6), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
