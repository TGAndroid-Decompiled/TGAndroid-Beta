package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class mrc extends TLObject {
    public static final int a = 0;
    public int avg_chars;
    public int messages;
    public long user_id;

    @Override
    public final String getName() {
        return "statsGroupTopPoster";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.messages = inputSerializedData.readInt32(z);
        this.avg_chars = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1660637285);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.messages);
        outputSerializedData.writeInt32(this.avg_chars);
    }
}
