package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class uge extends TLMethod {
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        bqd bqdVar;
        if (-342343793 != i) {
            bqdVar = null;
        } else {
            bqdVar = new bqd();
        }
        return (bqd) TLObject.TLdeserialize("payments.checkedGiftCode", bqdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.checkGiftCode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1907247935);
        outputSerializedData.writeString(this.slug);
    }
}
