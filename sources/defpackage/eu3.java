package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
public final class eu3 implements NativeLifecycleLock.NativePointerCallable, td, NativeLifecycleLock.NativeCallable {
    public final int a;
    public final int b;
    public final Object c;

    public eu3(int i, int i2, Object obj) {
        this.c = obj;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final Object call() {
        Boolean lambda$startRtcEventLog$39;
        lambda$startRtcEventLog$39 = ((PeerConnection) this.c).lambda$startRtcEventLog$39(this.a, this.b);
        return lambda$startRtcEventLog$39;
    }

    @Override
    public final void r(wd wdVar, int i) {
        p11 j = wdVar.j(-1, true, true);
        j.d();
        TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
        tL_resolveStarGiftOffer.offer_msg_id = this.a;
        int i2 = this.b;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tL_resolveStarGiftOffer, new f(i2, (e) this.c, j, wdVar));
    }

    public eu3(int i, int i2, e eVar) {
        this.a = i;
        this.b = i2;
        this.c = eVar;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$insertDtmf$1;
        lambda$insertDtmf$1 = DtmfSender.lambda$insertDtmf$1((String) this.c, this.a, this.b, j);
        return lambda$insertDtmf$1;
    }
}
