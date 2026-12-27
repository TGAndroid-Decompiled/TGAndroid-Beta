package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class sdc extends x9c {
    public byte[] data;
    public long phone_call_id;

    @Override
    public final String getName() {
        return "updatePhoneCallSignalingData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call_id = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(643940105);
        outputSerializedData.writeInt64(this.phone_call_id);
        outputSerializedData.writeByteArray(this.data);
    }
}
