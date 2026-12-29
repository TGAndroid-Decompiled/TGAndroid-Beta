package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mwb extends mub {
    public boolean new_value;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionToggleSignatures";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_value = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(648939889);
        outputSerializedData.writeBool(this.new_value);
    }
}
