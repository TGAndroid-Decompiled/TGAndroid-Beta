package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ssc extends urc {
    public String text_plain;

    @Override
    public final String getName() {
        return "textPlain";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text_plain = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1950782688);
        outputSerializedData.writeString(this.text_plain);
    }
}
