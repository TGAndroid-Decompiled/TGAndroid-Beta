package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stories;
public final class alc extends ykc {
    public cic peer;
    public TL_stories.StoryItem story;

    @Override
    public final String getName() {
        return "publicForwardStory";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = TL_stories.StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-302797360);
        this.peer.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
