package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vpb extends tnb {
    public fac message;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionUpdatePinned";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = fac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-370660328);
        this.message.serializeToStream(outputSerializedData);
    }
}
