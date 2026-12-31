package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class c4e extends TLMethod {
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qhd qhdVar;
        if (i != -250687953) {
            if (i != -91752871) {
                if (i != 500007837) {
                    qhdVar = null;
                } else {
                    qhdVar = new qhd();
                }
            } else {
                ?? tLObject = new TLObject();
                tLObject.missing_peers = new ArrayList<>();
                tLObject.already_peers = new ArrayList<>();
                tLObject.chats = new ArrayList<>();
                tLObject.users = new ArrayList<>();
                qhdVar = tLObject;
            }
        } else {
            qhdVar = new qhd();
        }
        return (phd) TLObject.TLdeserialize("chatlists.ChatlistInvite", qhdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "chatlists.checkChatlistInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1103171583);
        outputSerializedData.writeString(this.slug);
    }
}
