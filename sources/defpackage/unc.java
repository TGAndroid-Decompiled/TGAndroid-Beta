package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class unc extends bnc {
    @Override
    public final String getName() {
        return "peerChat";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(918946202);
        outputSerializedData.writeInt64(this.chat_id);
    }
}
