package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class rpd extends TLObject {
    public int count;
    private int flags;
    public String next_offset;
    public ArrayList<ugc> votes = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "messages.votesList";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.votes = Vector.deserialize(inputSerializedData, new ppd((byte) 1), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1218005070);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.votes);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
    }
}
