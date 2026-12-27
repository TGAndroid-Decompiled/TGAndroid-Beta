package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class e7d extends TLMethod {
    public ArrayList<Integer> id;
    public boolean increment;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1228606141 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.views = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (mmc) TLObject.TLdeserialize("messages.messageViews", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getMessagesViews";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1468322785);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        outputSerializedData.writeBool(this.increment);
    }
}
