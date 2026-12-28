package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
public abstract class t6d extends TLObject {
    public static t6d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TL_chatlists.TL_chatlists_chatlistInvite_layer195 tL_chatlists_chatlistInvite_layer195;
        if (i != -250687953) {
            if (i != -91752871) {
                if (i != 500007837) {
                    tL_chatlists_chatlistInvite_layer195 = null;
                } else {
                    tL_chatlists_chatlistInvite_layer195 = new TL_chatlists.TL_chatlists_chatlistInvite_layer195();
                }
            } else {
                ?? tLObject = new TLObject();
                tLObject.missing_peers = new ArrayList<>();
                tLObject.already_peers = new ArrayList<>();
                tLObject.chats = new ArrayList<>();
                tLObject.users = new ArrayList<>();
                tL_chatlists_chatlistInvite_layer195 = tLObject;
            }
        } else {
            tL_chatlists_chatlistInvite_layer195 = new u6d();
        }
        return (t6d) TLObject.TLdeserialize("chatlists.ChatlistInvite", tL_chatlists_chatlistInvite_layer195, inputSerializedData, i, z);
    }
}
