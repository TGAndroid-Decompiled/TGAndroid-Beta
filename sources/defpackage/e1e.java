package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e1e extends TLMethod {
    public String lang_code;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1519029347 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (c2c) TLObject.TLdeserialize("emojiURL", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getEmojiURL";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-709817306);
        outputSerializedData.writeString(this.lang_code);
    }
}
