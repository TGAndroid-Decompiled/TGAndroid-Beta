package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c3c extends TLObject {
    public long client_id;
    public String first_name;
    public int flags;
    public String last_name;
    public TLRPC.TL_textWithEntities note;
    public String phone;

    @Override
    public final String getName() {
        return "inputPhoneContact";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.client_id = inputSerializedData.readInt64(z);
        this.phone = inputSerializedData.readString(z);
        this.first_name = inputSerializedData.readString(z);
        this.last_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.note = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1780335806);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.client_id);
        outputSerializedData.writeString(this.phone);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.note.serializeToStream(outputSerializedData);
        }
    }
}
