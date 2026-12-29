package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class coc extends xnc {
    @Override
    public final String getName() {
        return "recentMeUrlUser";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1188296222);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.user_id);
    }
}
