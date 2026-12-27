package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class i1d extends TLMethod {
    public ArrayList<TLRPC.TL_inputPhoneContact> contacts = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_importedContacts.TLdeserialize(inputSerializedData, i, z);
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
