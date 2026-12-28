package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class dyd extends TLMethod {
    public String lang_code;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hzb hzbVar;
        if (1556570557 != i) {
            hzbVar = null;
        } else {
            hzbVar = new hzb();
        }
        return (hzb) TLObject.TLdeserialize("emojiKeywordsDifference", hzbVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getEmojiKeywords";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(899735650);
        outputSerializedData.writeString(this.lang_code);
    }
}
