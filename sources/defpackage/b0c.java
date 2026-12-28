package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class b0c extends TLObject {
    public int expires;
    public String url;

    @Override
    public final String getName() {
        return "exportedContactToken";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1103040667);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.expires);
    }
}
