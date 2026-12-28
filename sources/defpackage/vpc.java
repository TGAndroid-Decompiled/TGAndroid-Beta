package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class vpc extends fpc {
    public int date;
    public int flags;
    public TLRPC.TL_textWithEntities message;
    public cic recipient_id;
    public cic sender_id;

    @Override
    public final String getName() {
        return "starGiftAttributeOriginalDetails";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.sender_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.recipient_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-524291476);
        int i = this.flags;
        boolean z2 = false;
        if (this.sender_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.message != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sender_id.serializeToStream(outputSerializedData);
        }
        this.recipient_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
    }
}
