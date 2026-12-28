package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class elc extends TLObject {
    public static final int a = 0;
    public int date;
    public long user_id;

    @Override
    public final String getName() {
        return "readParticipantDate";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1246753138);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.date);
    }
}
