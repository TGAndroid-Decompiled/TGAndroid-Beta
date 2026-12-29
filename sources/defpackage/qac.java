package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class qac extends oac {
    public static final int constructor = -427863538;
    public String emoticon;

    @Override
    public String getName() {
        return "inputStickerSetDice";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-427863538);
        outputSerializedData.writeString(this.emoticon);
    }
}
