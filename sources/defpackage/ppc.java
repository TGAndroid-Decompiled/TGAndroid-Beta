package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
public final class ppc extends TLObject {
    public ArrayList<TL_stories.TL_myBoost> my_boosts = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "premium.myBoosts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.my_boosts = Vector.deserialize(inputSerializedData, new npc((byte) 1), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1696454430);
        Vector.serialize(outputSerializedData, this.my_boosts);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
