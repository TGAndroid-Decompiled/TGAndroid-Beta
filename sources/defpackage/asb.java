package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class asb extends wrb {
    public static final int constructor = -653423106;

    @Override
    public String getName() {
        return "attachMenuBot";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inactive = TLObject.hasFlag(readInt32, 1);
        this.has_settings = TLObject.hasFlag(this.flags, 2);
        this.request_write_access = TLObject.hasFlag(this.flags, 4);
        this.show_in_attach_menu = TLObject.hasFlag(this.flags, 8);
        this.show_in_side_menu = TLObject.hasFlag(this.flags, 16);
        this.side_menu_disclaimer_needed = TLObject.hasFlag(this.flags, 32);
        this.bot_id = inputSerializedData.readInt64(z);
        this.short_name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_types = Vector.deserializeEnum(inputSerializedData, new nfe((byte) 0), z);
        }
        this.icons = Vector.deserialize(inputSerializedData, new nfe((byte) 1), z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-653423106);
        int flag = TLObject.setFlag(this.flags, 1, this.inactive);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.has_settings);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.request_write_access);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.show_in_attach_menu);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.show_in_side_menu);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.side_menu_disclaimer_needed);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.short_name);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeEnum(outputSerializedData, this.peer_types);
        }
        Vector.serialize(outputSerializedData, this.icons);
    }
}
