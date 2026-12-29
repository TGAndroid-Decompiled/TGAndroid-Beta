package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vae extends TLMethod {
    public y6c call;
    public int limit;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1636664659 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.participants = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (ijd) TLObject.TLdeserialize("phone.groupCall", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.getGroupCall";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(68699611);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }
}
