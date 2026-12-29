package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class pqc extends lqc {
    public String emoticon;
    public d0c interaction;
    public int msg_id;

    @Override
    public final String getName() {
        return "sendMessageEmojiInteraction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.interaction = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(630664139);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt32(this.msg_id);
        this.interaction.serializeToStream(outputSerializedData);
    }
}
