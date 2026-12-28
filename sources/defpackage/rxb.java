package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class rxb extends TLObject {
    public static final int a = 0;
    public boolean mutual;
    public long user_id;

    @Override
    public final String getName() {
        return "contact";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.mutual = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(341499403);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeBool(this.mutual);
    }
}
