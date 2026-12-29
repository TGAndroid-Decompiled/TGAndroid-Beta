package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class vjd extends TLObject {
    public ArrayList<fjc> my_boosts = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "premium.myBoosts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.my_boosts = Vector.deserialize(inputSerializedData, new bgd((byte) 25), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1696454430);
        Vector.serialize(outputSerializedData, this.my_boosts);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
