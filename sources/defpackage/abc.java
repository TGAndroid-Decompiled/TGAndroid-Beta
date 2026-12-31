package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class abc extends gac {
    public long inviter_id;

    @Override
    public final String getName() {
        return "messageActionChatJoinedByLink";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.inviter_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(51520707);
        outputSerializedData.writeInt64(this.inviter_id);
    }
}
