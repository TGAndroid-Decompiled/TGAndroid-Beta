package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ngd extends TLObject {
    public String link;

    @Override
    public final String getName() {
        return "phone.exportedGroupCallInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.link = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(541839704);
        outputSerializedData.writeString(this.link);
    }
}
