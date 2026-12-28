package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class f0e extends TLMethod {
    public int hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return roc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getShareThemeBackdrops";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-195453198);
        outputSerializedData.writeInt32(this.hash);
    }
}
