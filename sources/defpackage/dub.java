package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dub extends esb {
    public boolean value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionToggleSignatureProfiles";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.value = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1621597305);
        outputSerializedData.writeBool(this.value);
    }
}
