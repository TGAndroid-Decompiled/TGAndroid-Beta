package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class a24 implements qmc {
    public final byte a;
    public final long b;
    public final Object c;

    public a24(Object obj, long j, byte b) {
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
                n5d n5dVar = (n5d) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), n5dVar));
                    return;
                }
                return;
            case 1:
                ncb ncbVar = (ncb) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    ov7.f(wkc.t0).d(new ew6(ncbVar, tL_messages_emojiGroups, this.b, (byte) 29));
                    return;
                }
                return;
            case 2:
                ljb ljbVar = (ljb) obj2;
                TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                de deVar = ljbVar.H;
                if (deVar != null) {
                    deVar.b(350L);
                    ljbVar.H = null;
                }
                if (tL_channels_channelParticipants != null && !tL_channels_channelParticipants.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    for (int i = 0; i < tL_channels_channelParticipants.participants.size(); i++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = ri3.n(peer);
                            if (j < 0) {
                            }
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    ljbVar.e(j2, tL_chatParticipants);
                    return;
                }
                return;
            default:
                bm.g3(new qxc((wxc) obj2, (String) obj, (byte) 2), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                return;
        }
    }
}
