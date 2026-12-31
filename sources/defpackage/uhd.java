package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class uhd extends TLObject {
    public rub filter;
    public oxb invite;

    @Override
    public final String getName() {
        return "chatlists.exportedChatlistInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = rub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.invite = oxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(283567014);
        this.filter.serializeToStream(outputSerializedData);
        this.invite.serializeToStream(outputSerializedData);
    }
}
