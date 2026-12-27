package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public final class lid extends TLMethod {
    private int flags;
    public boolean hidden;
    public boolean next;
    public String state;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.stories_AllStories.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.getAllStories";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-290400731);
        int flag = TLObject.setFlag(this.flags, 2, this.next);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.hidden);
        this.flags = flag2;
        if (this.state != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.state);
        }
    }
}
