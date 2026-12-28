package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class c7e extends TLMethod {
    public f7c stargift;
    public p5c to_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.transferStarGift";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2132285290);
        this.stargift.serializeToStream(outputSerializedData);
        this.to_id.serializeToStream(outputSerializedData);
    }
}
