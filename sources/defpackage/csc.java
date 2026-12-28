package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class csc extends zrc {
    private int flags;

    @Override
    public final String getName() {
        return "storyViewPublicRepost";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, 2);
        this.peer_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = TL_stories.StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1116418231);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.blocked_my_stories_from);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer_id.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
