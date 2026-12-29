package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class emd extends TLObject {
    public ArrayList<lvc> sessions;

    @Override
    public final String getName() {
        return "wallet.tonConnectSessions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sessions = Vector.deserialize(inputSerializedData, new akd((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(236939414);
        Vector.serialize(outputSerializedData, this.sessions);
    }
}
