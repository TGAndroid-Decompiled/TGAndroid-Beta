package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h2c extends g2c {
    public String hash;

    @Override
    public final String getName() {
        return "inputInvoiceChatInviteSubscription";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(887591921);
        outputSerializedData.writeString(this.hash);
    }
}
