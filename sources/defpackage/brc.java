package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class brc extends TLObject {
    public ArrayList<TL_wallet.tonConnectSession> sessions;

    @Override
    public final String getName() {
        return "wallet.tonConnectSessions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sessions = Vector.deserialize(inputSerializedData, new npc((byte) 12), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(236939414);
        Vector.serialize(outputSerializedData, this.sessions);
    }
}
