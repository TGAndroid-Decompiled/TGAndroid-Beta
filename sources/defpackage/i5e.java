package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class i5e extends TLMethod {
    public ArrayList<x0c> contacts = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (2010127419 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.imported = new ArrayList<>();
            tLObject2.popular_invites = new ArrayList<>();
            tLObject2.retry_contacts = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (gid) TLObject.TLdeserialize("contacts.importedContacts", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.importContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(746589157);
        Vector.serialize(outputSerializedData, this.contacts);
    }
}
