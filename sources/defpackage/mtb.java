package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class mtb extends btb {
    public String chat_data;
    private int flags;
    public int height;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public long widget_id;
    public int width;

    @Override
    public final String getName() {
        return "botInlineMessageWidget";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.invert_media = TLObject.hasFlag(readInt32, 32);
        this.width = inputSerializedData.readInt32(z);
        this.height = inputSerializedData.readInt32(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_data = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.entities = Vector.deserialize(inputSerializedData, new r67((byte) 28), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(-1163823052);
        int flag = TLObject.setFlag(this.flags, 32, this.invert_media);
        this.flags = flag;
        boolean z4 = false;
        if (this.public_data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.chat_data != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z2);
        this.flags = flag3;
        if (this.reply_markup != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z3);
        this.flags = flag4;
        if (this.widget_id != 0) {
            z4 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z4);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.width);
        outputSerializedData.writeInt32(this.height);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.chat_data);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
