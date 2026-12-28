package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class p4e extends TLMethod {
    public m8c purpose;
    public vxb receipt;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.assignPlayMarketTransaction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-537046829);
        this.receipt.serializeToStream(outputSerializedData);
        this.purpose.serializeToStream(outputSerializedData);
    }
}
