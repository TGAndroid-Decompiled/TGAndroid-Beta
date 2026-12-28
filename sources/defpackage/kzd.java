package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class kzd extends TLMethod {
    public int folder_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        vcd vcdVar;
        if (-1488325659 != i) {
            vcdVar = null;
        } else {
            vcdVar = new vcd();
        }
        return (vcd) TLObject.TLdeserialize("messages.peerDialogs", vcdVar, inputSerializedData, i, z);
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
