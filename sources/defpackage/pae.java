package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pae extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public int limit;
    public String offset;
    public p5c peer;
    public TLRPC.Reaction reaction;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1436583780 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.reactions = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (vhd) TLObject.TLdeserialize("stories.storyReactionsList", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.getStoryReactionsList";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1179482081);
        int flag = TLObject.setFlag(this.flags, 4, this.forwards_first);
        this.flags = flag;
        boolean z2 = false;
        if (this.reaction != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.offset != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
