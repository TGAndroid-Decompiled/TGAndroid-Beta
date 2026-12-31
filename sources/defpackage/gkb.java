package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public abstract class gkb {
    public static void a(ksb ksbVar, long j, String str) {
        String str2;
        TLRPC.ChannelParticipant channelParticipant;
        if (ksbVar.user_id == j) {
            if (TextUtils.isEmpty(str)) {
                str2 = null;
            } else {
                str2 = str;
            }
            ksbVar.rank = str2;
            if ((ksbVar instanceof TLRPC.TL_chatChannelParticipant) && (channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant) != null) {
                channelParticipant.rank = str;
            }
        }
    }
}
