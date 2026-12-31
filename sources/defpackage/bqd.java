package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class bqd extends TLObject {
    public glb boost;
    public int date;
    public int days;
    public int flags;
    public bnc from_id;
    public int giveaway_msg_id;
    public int months;
    public int used_date;
    public boolean via_giveaway;
    public long to_id = -1;
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "payments.checkedGiftCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_giveaway = TLObject.hasFlag(readInt32, 4);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.giveaway_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.to_id = inputSerializedData.readInt64(z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.days = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.used_date = inputSerializedData.readInt32(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.months = Math.round(this.days / 30.0f);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-342343793);
        int flag = TLObject.setFlag(this.flags, 4, this.via_giveaway);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.giveaway_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.to_id);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.days);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.used_date);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
