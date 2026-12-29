package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rpc extends qpc {
    public String email;

    @Override
    public final String getName() {
        return "securePlainEmail";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(569137759);
        outputSerializedData.writeString(this.email);
    }
}
