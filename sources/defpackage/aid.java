package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class aid extends TLMethod {
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-2046910401 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (upc) TLObject.TLdeserialize("stickers.suggestedShortName", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.suggestShortName";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1303364867);
        outputSerializedData.writeString(this.title);
    }
}
