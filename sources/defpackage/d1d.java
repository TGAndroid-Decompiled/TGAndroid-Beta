package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class d1d extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ejc ejcVar;
        if (i != -1219778094) {
            if (i != -353862078) {
                ejcVar = null;
            } else {
                ejcVar = new ejc();
            }
        } else {
            ejcVar = new ejc();
        }
        return (ejc) TLObject.TLdeserialize("contacts.Contacts", ejcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.getContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1574346258);
        outputSerializedData.writeInt64(this.hash);
    }
}
