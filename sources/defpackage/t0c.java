package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class t0c extends r0c {
    public byte[] A;
    public byte[] M1;
    public long srp_id;

    @Override
    public final String getName() {
        return "inputCheckPasswordSRP";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.srp_id = inputSerializedData.readInt64(z);
        this.A = inputSerializedData.readByteArray(z);
        this.M1 = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-763367294);
        outputSerializedData.writeInt64(this.srp_id);
        outputSerializedData.writeByteArray(this.A);
        outputSerializedData.writeByteArray(this.M1);
    }
}
