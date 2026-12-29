package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class i3c extends TLObject {
    public static final int a = 0;
    public ukc peer;
    public TL_stories.StoryItem storyItem;

    @Override
    public final String getName() {
        return "foundStory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.storyItem = TL_stories.StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-394605632);
        this.peer.serializeToStream(outputSerializedData);
        this.storyItem.serializeToStream(outputSerializedData);
    }
}
