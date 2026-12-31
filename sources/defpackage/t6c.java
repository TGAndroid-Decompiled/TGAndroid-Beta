package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class t6c extends q6c {
    public String emoticon;

    @Override
    public final String getName() {
        return "inputStickerSetDice";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-427863538);
        outputSerializedData.writeString(this.emoticon);
    }
}
