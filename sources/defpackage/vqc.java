package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vqc extends qqc {
    public String emoticon;

    @Override
    public final String getName() {
        return "reactionEmoji";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(455247544);
        outputSerializedData.writeString(this.emoticon);
    }
}
