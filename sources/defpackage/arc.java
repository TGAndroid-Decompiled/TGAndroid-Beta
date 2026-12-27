package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class arc extends TLObject {
    public ArrayList<TL_wallet.tonConnectRequest> requests;
    public TL_wallet.tonConnectSession session;

    @Override
    public final String getName() {
        return "wallet.tonConnectPending";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests = Vector.deserialize(inputSerializedData, new npc((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2050952924);
        this.session.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.requests);
    }
}
