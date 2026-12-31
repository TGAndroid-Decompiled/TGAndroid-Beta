package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gzb extends TLObject {
    public static final int a = 0;
    public long client_id;
    public long user_id;

    @Override
    public final String getName() {
        return "importedContact";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.client_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1052885936);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.client_id);
    }
}
