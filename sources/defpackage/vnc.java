package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vnc extends unc {
    public String data;
    public long hash;

    @Override
    public final String getName() {
        return "messages.widgetPublicData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readString(z);
        this.period = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(71908351);
        outputSerializedData.writeInt64(this.hash);
        outputSerializedData.writeString(this.data);
        outputSerializedData.writeInt32(this.period);
    }
}
