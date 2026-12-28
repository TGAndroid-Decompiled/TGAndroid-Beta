package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class txb extends TLObject {
    public static final int a = 0;
    public n0d status;
    public long user_id;

    @Override
    public final String getName() {
        return "contactStatus";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.status = n0d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(383348795);
        outputSerializedData.writeInt64(this.user_id);
        this.status.serializeToStream(outputSerializedData);
    }
}
