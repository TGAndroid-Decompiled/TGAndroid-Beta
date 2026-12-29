package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class m8c extends g8c {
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
