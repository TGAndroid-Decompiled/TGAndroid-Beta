package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getEmojiGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiProfilePhotoGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiStatusGroups;
import org.telegram.tlgen.TLMethod_messages_getEmojiStickerGroups;
public final class leb extends k81 {
    @Override
    public final void e(int i, Object obj, vpc vpcVar) {
        en7.a0(i).a.b(new b29(i, (Integer) obj, (f) vpcVar, (byte) 19));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        TLMethod_messages_getEmojiGroups tLMethod_messages_getEmojiGroups;
        Integer num = (Integer) obj;
        if (num.intValue() == 1) {
            TLMethod_messages_getEmojiStatusGroups tLMethod_messages_getEmojiStatusGroups = new TLMethod_messages_getEmojiStatusGroups();
            tLMethod_messages_getEmojiStatusGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiStatusGroups;
        } else if (num.intValue() == 2) {
            TLMethod_messages_getEmojiProfilePhotoGroups tLMethod_messages_getEmojiProfilePhotoGroups = new TLMethod_messages_getEmojiProfilePhotoGroups();
            tLMethod_messages_getEmojiProfilePhotoGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiProfilePhotoGroups;
        } else if (num.intValue() == 3) {
            TLMethod_messages_getEmojiStickerGroups tLMethod_messages_getEmojiStickerGroups = new TLMethod_messages_getEmojiStickerGroups();
            tLMethod_messages_getEmojiStickerGroups.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiStickerGroups;
        } else {
            TLMethod_messages_getEmojiGroups tLMethod_messages_getEmojiGroups2 = new TLMethod_messages_getEmojiGroups();
            tLMethod_messages_getEmojiGroups2.hash = (int) j;
            tLMethod_messages_getEmojiGroups = tLMethod_messages_getEmojiGroups2;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getEmojiGroups, new lj7(j81Var, (byte) 2));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        en7.a0(i).a.b(new b29(i, (TLRPC.TL_messages_emojiGroups) obj2, (Integer) obj, (byte) 20));
    }
}
