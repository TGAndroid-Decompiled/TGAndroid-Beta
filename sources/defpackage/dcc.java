package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dcc extends ibc {
    public long community_id;

    @Override
    public final String getName() {
        return "messageActionChatJoinedViaCommunity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.community_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1250688640);
        outputSerializedData.writeInt64(this.community_id);
    }
}
