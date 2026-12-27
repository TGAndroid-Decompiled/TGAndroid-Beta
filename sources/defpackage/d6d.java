package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class d6d extends TLMethod {
    public int from_version;
    public String lang_code;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        y2c y2cVar;
        if (1556570557 != i) {
            y2cVar = null;
        } else {
            y2cVar = new y2c();
        }
        return (y2c) TLObject.TLdeserialize("emojiKeywordsDifference", y2cVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getEmojiKeywordsDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352892591);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }
}
