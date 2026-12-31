package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class itd extends TLObject {
    public ArrayList<iqb> chats;
    public int count;
    private int flags;
    public ArrayList<Integer> pinned_to_top;
    public ArrayList<e0d> stories;
    public ArrayList<s8d> users;

    public static itd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1673780490 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.stories = new ArrayList<>();
            tLObject2.pinned_to_top = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (itd) TLObject.TLdeserialize("stories.stories", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.stories";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.stories = Vector.deserialize(inputSerializedData, new une((byte) 21), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.pinned_to_top = Vector.deserializeInt(inputSerializedData, z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1673780490);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.stories);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.pinned_to_top);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
