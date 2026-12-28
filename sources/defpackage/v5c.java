package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class v5c extends p5c {
    @Override
    public final String getName() {
        return "inputPeerChat";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(900291769);
        outputSerializedData.writeInt64(this.chat_id);
    }
}
