package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class aub extends esb {
    public boolean new_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionToggleInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_value = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(460916654);
        outputSerializedData.writeBool(this.new_value);
    }
}
