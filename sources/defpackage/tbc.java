package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class tbc extends x9c {
    public TL_ephemeral.EphemeralMessage message;

    @Override
    public final String getName() {
        return "updateEditEphemeralMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1270583041);
        this.message.serializeToStream(outputSerializedData);
    }
}
