package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class m7d extends a2d {
    public bnc peer;
    public e0d story;

    @Override
    public final String getName() {
        return "updateStory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1974712216);
        this.peer.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
