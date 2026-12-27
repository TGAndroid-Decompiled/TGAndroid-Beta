package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class b3c extends TLObject {
    public String link;

    @Override
    public final String getName() {
        return "exportedStoryLink";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.link = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1070138683);
        outputSerializedData.writeString(this.link);
    }
}
