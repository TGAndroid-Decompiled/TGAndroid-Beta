package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class f0d extends TLMethod {
    public a4c chatlist;
    public ArrayList<TLRPC.InputPeer> peers = new ArrayList<>();
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (283567014 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (wic) TLObject.TLdeserialize("chatlists.exportedChatlistInvite", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "chatlists.exportChatlistInvite";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2072885362);
        this.chatlist.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
