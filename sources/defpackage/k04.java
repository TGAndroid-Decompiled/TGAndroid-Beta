package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class k04 implements vhc {
    public final byte a;
    public final long b;
    public final Object c;

    public k04(Object obj, long j, byte b) {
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
                r0d r0dVar = (r0d) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), r0dVar));
                    return;
                }
                return;
            case 1:
                u7b u7bVar = (u7b) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    or7.f(dgc.t0).d(new ft6(u7bVar, tL_messages_emojiGroups, this.b, (byte) 29));
                    return;
                }
                return;
            case 2:
                ueb uebVar = (ueb) obj2;
                TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                hd hdVar = uebVar.H;
                if (hdVar != null) {
                    hdVar.b(350L);
                    uebVar.H = null;
                }
                if (tL_channels_channelParticipants != null && !tL_channels_channelParticipants.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = bh3.n(peer);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    uebVar.e(j2, tL_chatParticipants);
                    return;
                }
                return;
            default:
                gl.e3(new olc((btc) obj2, (String) obj, (byte) 11), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
