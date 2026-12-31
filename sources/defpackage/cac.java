package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class cac extends r9c {
    public String url;

    @Override
    public final String getName() {
        return "mediaAreaUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(926421125);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.url);
    }
}
