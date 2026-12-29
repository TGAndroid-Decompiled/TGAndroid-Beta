package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class nde extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public boolean just_contacts;
    public int limit;
    public String offset;
    public g8c peer;
    public String q;
    public boolean reactions_first;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return rkd.TLdeserialize(inputSerializedData, i, z);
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
        if (this.q == null) {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
