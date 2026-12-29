package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class h2e extends TLMethod {
    public int folder_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ofd ofdVar;
        if (-1488325659 != i) {
            ofdVar = null;
        } else {
            ofdVar = new ofd();
        }
        return (ofd) TLObject.TLdeserialize("messages.peerDialogs", ofdVar, inputSerializedData, i, z);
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
