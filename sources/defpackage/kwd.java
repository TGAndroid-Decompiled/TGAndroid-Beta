package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class kwd extends TLMethod {
    private int flags;
    public boolean revoke;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-275956116 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.messages = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (v9d) TLObject.TLdeserialize("messages.affectedFoundMessages", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.deletePhoneCallHistory";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-104078327);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
