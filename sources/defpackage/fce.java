package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fce extends TLMethod {
    public int hash;
    public q6c stickerset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return dpd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getStickerSet";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-928977804);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hash);
    }
}
