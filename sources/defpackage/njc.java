package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class njc extends kjc {
    public long community_id;

    @Override
    public final String getName() {
        return "notifyCommunity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.community_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1103664743);
        outputSerializedData.writeInt64(this.community_id);
    }
}
