package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class a9e extends TLMethod {
    private int flags;
    public w9c stargift;
    public byte[] tmp_password;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2069218660 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (tid) TLObject.TLdeserialize("payments.starGiftWithdrawalUrl", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.getStarGiftWithdrawalUrl";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-926252677);
        outputSerializedData.writeInt32(this.flags);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }
}
