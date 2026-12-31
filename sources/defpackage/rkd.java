package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class rkd extends pkd {
    public int expires;

    @Override
    public final String getName() {
        return "help.termsOfServiceUpdateEmpty";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-483352705);
        outputSerializedData.writeInt32(this.expires);
    }
}
