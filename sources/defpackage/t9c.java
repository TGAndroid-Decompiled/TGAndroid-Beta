package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class t9c extends k9c {
    public static final int constructor = 1484862010;

    @Override
    public String getName() {
        return "inputReplyToStory";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_id = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1484862010);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.story_id);
    }
}
