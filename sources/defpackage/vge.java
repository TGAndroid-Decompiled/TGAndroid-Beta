package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vge extends TLMethod {
    public boolean credentials;
    private int flags;
    public boolean info;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "payments.clearSavedInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-667062079);
        int flag = TLObject.setFlag(this.flags, 1, this.credentials);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.info);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
