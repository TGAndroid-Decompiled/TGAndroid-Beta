package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class olb extends nlb {
    int flags;

    @Override
    public final String getName() {
        return "botCommand";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.ephemeral = TLObject.hasFlag(readInt32, 1);
        this.command = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1739401518);
        int flag = TLObject.setFlag(this.flags, 1, this.ephemeral);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.command);
        outputSerializedData.writeString(this.description);
    }
}
