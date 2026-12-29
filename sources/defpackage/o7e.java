package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class o7e extends TLMethod {
    public dbc purpose;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "payments.canPurchaseStore";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1339842215);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
