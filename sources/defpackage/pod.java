package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class pod extends TLMethod {
    public h5c credential;
    public int flags;
    public long from_auth_key_id;
    public int from_dc_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return i5d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.finishPasskeyLogin";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1739084537);
        outputSerializedData.writeInt32(this.flags);
        this.credential.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.from_dc_id);
            outputSerializedData.writeInt64(this.from_auth_key_id);
        }
    }
}
