package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class efd extends TLObject {
    public ArrayList<ejc> missing_invitees = new ArrayList<>();
    public y1d updates;

    public static efd a(InputSerializedData inputSerializedData, int i, boolean z) {
        efd efdVar;
        if (2136862630 != i) {
            efdVar = null;
        } else {
            efdVar = new efd();
        }
        return (efd) TLObject.TLdeserialize("messages.invitedUsers", efdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = y1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new u9d((byte) 28), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
