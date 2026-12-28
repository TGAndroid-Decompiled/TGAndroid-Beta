package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class kcd extends TLObject {
    public ArrayList<mgc> missing_invitees = new ArrayList<>();
    public ezc updates;

    public static kcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        kcd kcdVar;
        if (2136862630 != i) {
            kcdVar = null;
        } else {
            kcdVar = new kcd();
        }
        return (kcd) TLObject.TLdeserialize("messages.invitedUsers", kcdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = ezc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new y6d((byte) 29), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
