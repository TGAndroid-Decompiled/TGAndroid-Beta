package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ome extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public boolean just_contacts;
    public int limit;
    public boolean newest_first;
    public String offset;
    public h4c peer;
    public String q;
    public boolean reactions_first;
    public boolean unlocks_first;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ltd ltdVar;
        if (i != 1189722604) {
            if (i != 1507299269) {
                ltdVar = null;
            } else {
                ltdVar = new ltd();
            }
        } else {
            ltdVar = new ltd();
            ltdVar.views_count = 0;
            ltdVar.forwards_count = 0;
            ltdVar.chats = new ArrayList<>();
        }
        return (ltd) TLObject.TLdeserialize("stories.StoryViewsList", ltdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.getStoryViewsList";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2127707223);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.just_contacts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.reactions_first);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.forwards_first);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.unlocks_first);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.newest_first);
        this.flags = flag5;
        if (this.q == null) {
            z = false;
        }
        int flag6 = TLObject.setFlag(flag5, 2, z);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
