package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class kmc extends TLObject {
    public ArrayList<a6c> missing_invitees = new ArrayList<>();
    public TLRPC.Updates updates;

    public static kmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kmc kmcVar;
        if (2136862630 != i) {
            kmcVar = null;
        } else {
            kmcVar = new kmc();
        }
        return (kmc) TLObject.TLdeserialize("messages.invitedUsers", kmcVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.invitedUsers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.updates = TLRPC.Updates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.missing_invitees = Vector.deserialize(inputSerializedData, new fjc((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2136862630);
        this.updates.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.missing_invitees);
    }
}
