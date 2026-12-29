package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class o6d extends TLObject {
    public ArrayList<cnc> rules = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "account.privacyRules";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.rules = Vector.deserialize(inputSerializedData, new rfe((byte) 20), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1352683077);
        Vector.serialize(outputSerializedData, this.rules);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
