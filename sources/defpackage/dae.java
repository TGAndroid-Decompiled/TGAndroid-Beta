package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class dae extends TLMethod {
    private int flags;
    public boolean keep_original_details;
    public w9c stargift;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.upgradeStarGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1361648395);
        int flag = TLObject.setFlag(this.flags, 1, this.keep_original_details);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.stargift.serializeToStream(outputSerializedData);
    }
}
