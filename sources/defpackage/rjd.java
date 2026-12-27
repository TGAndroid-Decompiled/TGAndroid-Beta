package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rjd extends TLMethod {
    public TLRPC.InputUser id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (997004590 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (mqc) TLObject.TLdeserialize("users.userFull", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "users.getFullUser";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1240508136);
        this.id.serializeToStream(outputSerializedData);
    }
}
