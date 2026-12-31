package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class a0e extends TLMethod {
    public lzb tone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return bgd.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "aicompose.getTone";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1293370877);
        this.tone.serializeToStream(outputSerializedData);
    }
}
