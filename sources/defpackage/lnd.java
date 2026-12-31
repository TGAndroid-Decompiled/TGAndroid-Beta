package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class lnd extends TLObject {
    public ArrayList<cjc> missing_invitees = new ArrayList<>();
    public g8d updates;

    public static lnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        lnd lndVar;
        if (2136862630 != i) {
            lndVar = null;
        } else {
            lndVar = new lnd();
        }
        return (lnd) TLObject.TLdeserialize("messages.invitedUsers", lndVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = g8d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new mid((byte) 22), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
