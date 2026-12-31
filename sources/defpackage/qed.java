package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class qed extends TLObject {
    public ArrayList<ypc> rules = new ArrayList<>();
    public ArrayList<iqb> chats = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "account.privacyRules";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.rules = Vector.deserialize(inputSerializedData, new zgc((byte) 19), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1352683077);
        Vector.serialize(outputSerializedData, this.rules);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
