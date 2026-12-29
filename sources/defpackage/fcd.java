package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class fcd extends dcd {
    public int expires;

    @Override
    public final String getName() {
        return "help.promoDataEmpty";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1728664459);
        outputSerializedData.writeInt32(this.expires);
    }
}
