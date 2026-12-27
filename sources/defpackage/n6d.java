package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class n6d extends TLMethod {
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1634752813) {
            if (i != 750063767) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.packs = new ArrayList<>();
                tLObject2.stickers = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (vlc) TLObject.TLdeserialize("messages.FavedStickers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getFavedStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(82946729);
        outputSerializedData.writeInt64(this.hash);
    }
}
