package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class umb extends tmb {
    public String text;
    public String url;

    @Override
    public final String getName() {
        return "botMenuButton";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-944407322);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeString(this.url);
    }
}
