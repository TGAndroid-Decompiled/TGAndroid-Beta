package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class cwd extends TLMethod {
    public String q;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -365775695) {
            if (i != -352114556) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.peers = new ArrayList<>();
                tLObject2.chats = new ArrayList<>();
                tLObject2.users = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (gad) TLObject.TLdeserialize("contacts.SponsoredPeers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.getSponsoredPeers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228356717);
        outputSerializedData.writeString(this.q);
    }
}
