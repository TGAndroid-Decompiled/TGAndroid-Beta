package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class v24 implements d8f {
    public final byte a;
    public final long b;
    public final Object c;

    public v24(Object obj, long j, byte b) {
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
                qsf qsfVar = (qsf) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), qsfVar));
                    return;
                }
                return;
            case 1:
                tab tabVar = (tab) obj2;
                obd obdVar = (obd) obj;
                if (obdVar != null) {
                    yv7.f(b6f.w0).d(new eoa(tabVar, obdVar, this.b, (byte) 4));
                    return;
                }
                return;
            case 2:
                xhb xhbVar = (xhb) obj2;
                m6d m6dVar = (m6d) obj;
                ze zeVar = xhbVar.K;
                if (zeVar != null) {
                    zeVar.b(350L);
                    xhbVar.K = null;
                }
                if (m6dVar != null && !m6dVar.participants.isEmpty()) {
                    lwb lwbVar = new lwb();
                    for (int i = 0; i < m6dVar.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = m6dVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        cic cicVar = channelParticipant.peer;
                        if (cicVar != null) {
                            j = fj3.n(cicVar);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        lwbVar.participants.add(tL_chatParticipant);
                    }
                    xhbVar.e(j2, lwbVar);
                    return;
                }
                return;
            default:
                nm.i3(new g7f((Object) ((ykf) obj2), (String) obj, (byte) 29), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
