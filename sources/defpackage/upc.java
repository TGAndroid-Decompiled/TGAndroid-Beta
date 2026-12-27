package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class upc extends TLObject {
    public String short_name;

    @Override
    public final String getName() {
        return "stickers.suggestedShortName";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.short_name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2046910401);
        outputSerializedData.writeString(this.short_name);
    }
}
