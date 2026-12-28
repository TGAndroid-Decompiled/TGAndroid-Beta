package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class sdd extends TLObject {
    public ArrayList<tub> chats;
    public int count;
    private int flags;
    public boolean inexact;
    public ArrayList<TLRPC.Message> messages;
    public int min_date;
    public int min_msg_id;
    public int offset_id_offset;
    public ArrayList<mmc> periods;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.searchResultsCalendar";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 1);
        this.count = inputSerializedData.readInt32(z);
        this.min_date = inputSerializedData.readInt32(z);
        this.min_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.offset_id_offset = inputSerializedData.readInt32(z);
        }
        this.periods = Vector.deserialize(inputSerializedData, new ncd((byte) 3), z);
        this.messages = Vector.deserialize(inputSerializedData, new wbe((byte) 23), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(343859772);
        int flag = TLObject.setFlag(this.flags, 1, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.count);
        outputSerializedData.writeInt32(this.min_date);
        outputSerializedData.writeInt32(this.min_msg_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.offset_id_offset);
        }
        Vector.serialize(outputSerializedData, this.periods);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
