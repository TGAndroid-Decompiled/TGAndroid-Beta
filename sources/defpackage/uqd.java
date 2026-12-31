package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class uqd extends TLObject {
    public boolean chat_notifications_enabled;
    public ArrayList<iqb> chats;
    public int count;
    public int flags;
    public ArrayList<etc> gifts;
    public boolean inexact;
    public String next_offset;
    public ArrayList<s8d> users;

    public static uqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1779201615 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.gifts = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (uqd) TLObject.TLdeserialize("payments.savedStarGifts", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.savedStarGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 4);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_notifications_enabled = inputSerializedData.readBool(z);
        }
        this.gifts = Vector.deserialize(inputSerializedData, new ppd((byte) 9), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779201615);
        int flag = TLObject.setFlag(this.flags, 4, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.count);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.chat_notifications_enabled);
        }
        Vector.serialize(outputSerializedData, this.gifts);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
