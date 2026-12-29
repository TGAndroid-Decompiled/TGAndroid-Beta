package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ead extends TLObject {
    public ArrayList<d4c> imported;
    public ArrayList<pmc> popular_invites;
    public ArrayList<Long> retry_contacts;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "contacts.importedContacts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.imported = Vector.deserialize(inputSerializedData, new u9d((byte) 4), z);
        this.popular_invites = Vector.deserialize(inputSerializedData, new u9d((byte) 5), z);
        this.retry_contacts = Vector.deserializeLong(inputSerializedData, z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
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
