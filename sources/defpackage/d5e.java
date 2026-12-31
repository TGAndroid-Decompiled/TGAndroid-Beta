package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class d5e extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        cid cidVar;
        if (i != -1219778094) {
            if (i != -353862078) {
                cidVar = null;
            } else {
                cidVar = new cid();
            }
        } else {
            cidVar = new cid();
        }
        return (cid) TLObject.TLdeserialize("contacts.Contacts", cidVar, inputSerializedData, i, z);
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
