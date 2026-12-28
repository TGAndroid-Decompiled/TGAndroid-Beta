package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class krc extends TLObject {
    public static final int a = 0;
    public int banned;
    public int deleted;
    public int kicked;
    public long user_id;

    @Override
    public final String getName() {
        return "statsGroupTopAdmin";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.deleted = inputSerializedData.readInt32(z);
        this.kicked = inputSerializedData.readInt32(z);
        this.banned = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-682079097);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.deleted);
        outputSerializedData.writeInt32(this.kicked);
        outputSerializedData.writeInt32(this.banned);
    }
}
