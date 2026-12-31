package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class msb extends ksb {
    int flags;

    @Override
    public final String getName() {
        return "chatParticipantAdmin";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.inviter_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.rank = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(56677842);
        int i = this.flags;
        if (this.rank != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt64(this.inviter_id);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.rank);
        }
    }
}
