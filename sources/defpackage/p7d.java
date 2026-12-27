package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p7d extends TLMethod {
    public TLRPC.InputUser bot;
    public String id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-11046771 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.peer_types = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (pmc) TLObject.TLdeserialize("messages.preparedInlineMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getPreparedInlineMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055291464);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.id);
    }
}
