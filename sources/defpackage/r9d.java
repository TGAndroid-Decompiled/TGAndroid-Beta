package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
public final class r9d extends TLObject {
    public h0c filter;
    public TL_chatlists.TL_exportedChatlistInvite invite;

    @Override
    public final String getName() {
        return "chatlists.exportedChatlistInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = h0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.invite = TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(283567014);
        this.filter.serializeToStream(outputSerializedData);
        this.invite.serializeToStream(outputSerializedData);
    }
}
