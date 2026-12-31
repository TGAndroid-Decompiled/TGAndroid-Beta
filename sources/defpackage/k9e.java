package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class k9e extends TLMethod {
    public int hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return cld.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getAvailableEffects";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-559805895);
        outputSerializedData.writeInt32(this.hash);
    }
}
