package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ibe extends TLMethod {
    public int folder_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ynd yndVar;
        if (-1488325659 != i) {
            yndVar = null;
        } else {
            yndVar = new ynd();
        }
        return (ynd) TLObject.TLdeserialize("messages.peerDialogs", yndVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getPinnedDialogs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-692498958);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
