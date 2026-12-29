package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class tmc extends rmc {
    public int forwards;
    public int reactions;
    public int story_id;
    public int views;

    @Override
    public final String getName() {
        return "postInteractionCountersStory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.story_id = inputSerializedData.readInt32(z);
        this.views = inputSerializedData.readInt32(z);
        this.forwards = inputSerializedData.readInt32(z);
        this.reactions = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1974989273);
        outputSerializedData.writeInt32(this.story_id);
        outputSerializedData.writeInt32(this.views);
        outputSerializedData.writeInt32(this.forwards);
        outputSerializedData.writeInt32(this.reactions);
    }
}
