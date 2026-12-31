package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class cnb extends bnb {
    int flags;

    @Override
    public final String getName() {
        return "botVerifierSettings";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_modify_custom_description = TLObject.hasFlag(readInt32, 2);
        this.icon = inputSerializedData.readInt64(z);
        this.company = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1591021569);
        int flag = TLObject.setFlag(this.flags, 2, this.can_modify_custom_description);
        this.flags = flag;
        if (this.custom_description != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.icon);
        outputSerializedData.writeString(this.company);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.custom_description.serializeToStream(outputSerializedData);
        }
    }
}
