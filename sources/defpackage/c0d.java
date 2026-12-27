package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
public final class c0d extends TLMethod {
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.chatlist_ChatlistInvite.TLdeserialize(inputSerializedData, i, z);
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
