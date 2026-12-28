package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class t9c extends r9c {
    public long access_hash;
    public String url;

    @Override
    public final String getName() {
        return "inputWebFileLocation";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.access_hash = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1036396922);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.access_hash);
    }
}
