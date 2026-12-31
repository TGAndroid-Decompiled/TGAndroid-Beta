package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ayd extends TLMethod {
    public long secure_secret_id;
    public f6c value;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return guc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.saveSecureValue";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1986010339);
        this.value.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }
}
