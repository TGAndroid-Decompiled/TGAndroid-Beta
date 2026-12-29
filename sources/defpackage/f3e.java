package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class f3e extends TLMethod {
    public String emoticon;
    public long hash;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -244016606) {
            if (i != 816245886) {
                tLObject = null;
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.stickers = new ArrayList<>();
                tLObject = tLObject2;
            }
        } else {
            tLObject = new TLObject();
        }
        return (xgd) TLObject.TLdeserialize("messages.Stickers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getStickers";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-710552671);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt64(this.hash);
    }
}
