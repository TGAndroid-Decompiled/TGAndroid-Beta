package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class oie extends TLMethod {
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1362093126 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (yrd) TLObject.TLdeserialize("payments.uniqueStarGiftValueInfo", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getUniqueStarGiftValueInfo";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1130737515);
        outputSerializedData.writeString(this.slug);
    }
}
