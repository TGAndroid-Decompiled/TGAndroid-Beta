package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class sxb extends rxb {
    public static final int constructor = 1767755842;

    @Override
    public String getName() {
        return "exportedNoPaidMessagesToken";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.token = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.expires = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1767755842);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.expires);
        }
    }
}
