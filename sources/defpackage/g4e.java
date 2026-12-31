package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class g4e extends TLMethod {
    public q0c chatlist;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1816295539 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.missing_peers = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (thd) TLObject.TLdeserialize("chatlists.chatlistUpdates", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "chatlists.getChatlistUpdates";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992190687);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
