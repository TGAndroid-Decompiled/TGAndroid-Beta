package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class qgc extends mfc {
    public static final int constructor = 574157332;
    public boolean background_query;
    public boolean can_query;
    public String chat_data;
    public int height;
    public boolean is_copy;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public long widget_id;
    public int width;

    @Override
    public String getName() {
        return "messageMediaWidget";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.is_copy = TLObject.hasFlag(readInt32, 1);
        this.can_query = TLObject.hasFlag(this.flags, 2);
        this.background_query = TLObject.hasFlag(this.flags, 4);
        this.width = inputSerializedData.readInt32(z);
        this.height = inputSerializedData.readInt32(z);
        this.payload = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.public_data = inputSerializedData.readString(z);
            this.public_data_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.chat_data = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.widget_id = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(574157332);
        boolean z3 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.is_copy);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.can_query);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.background_query);
        this.flags = flag3;
        if (this.public_data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z);
        this.flags = flag4;
        if (this.chat_data != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z2);
        this.flags = flag5;
        if (this.widget_id == 0) {
            z3 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z3);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.width);
        outputSerializedData.writeInt32(this.height);
        outputSerializedData.writeByteArray(this.payload);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.public_data);
            outputSerializedData.writeInt64(this.public_data_hash);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.chat_data);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.widget_id);
        }
    }
}
