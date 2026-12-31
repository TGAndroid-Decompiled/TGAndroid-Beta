package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class fid extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<bnc> my_results;
    public ArrayList<bnc> results;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "contacts.found";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.my_results = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.results = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1290580579);
        Vector.serialize(outputSerializedData, this.my_results);
        Vector.serialize(outputSerializedData, this.results);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
