package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class gtd extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        g7d g7dVar;
        if (i != -1219778094) {
            if (i != -353862078) {
                g7dVar = null;
            } else {
                g7dVar = new g7d();
            }
        } else {
            g7dVar = new g7d();
        }
        return (g7d) TLObject.TLdeserialize("contacts.Contacts", g7dVar, inputSerializedData, i, z);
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
