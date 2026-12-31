package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class gid extends TLObject {
    public ArrayList<gzb> imported;
    public ArrayList<lpc> popular_invites;
    public ArrayList<Long> retry_contacts;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "contacts.importedContacts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.imported = Vector.deserialize(inputSerializedData, new ddd((byte) 27), z);
        this.popular_invites = Vector.deserialize(inputSerializedData, new ddd((byte) 28), z);
        this.retry_contacts = Vector.deserializeLong(inputSerializedData, z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2010127419);
        Vector.serialize(outputSerializedData, this.imported);
        Vector.serialize(outputSerializedData, this.popular_invites);
        Vector.serializeLong(outputSerializedData, this.retry_contacts);
        Vector.serialize(outputSerializedData, this.users);
    }
}
