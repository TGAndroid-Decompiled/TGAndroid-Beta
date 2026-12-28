package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class lrc extends TLObject {
    public static final int a = 0;
    public int invitations;
    public long user_id;

    @Override
    public final String getName() {
        return "statsGroupTopInviter";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.invitations = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1398765469);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.invitations);
    }
}
