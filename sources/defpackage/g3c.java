package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class g3c extends v2c {
    public String url;

    @Override
    public final String getName() {
        return "inputMediaPhotoExternal";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 2);
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-440664550);
        int flag = TLObject.setFlag(this.flags, 2, this.spoiler);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }
}
