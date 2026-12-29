package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public class a5d extends z4d {
    public static final int constructor = 475467473;

    @Override
    public String getName() {
        return "webDocument";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.size = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new nfe((byte) 7), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(475467473);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
