package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h8d extends g8d {
    @Override
    public final String getName() {
        return "updateShort";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.update = a2d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2027216577);
        this.update.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
