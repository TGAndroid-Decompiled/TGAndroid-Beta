package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
public final class fjd extends TLMethod {
    public ArrayList<Integer> add_stories;
    public int album_id;
    public ArrayList<Integer> delete_stories;
    private int flags;
    public ArrayList<Integer> order;
    public TLRPC.InputPeer peer;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.updateAlbum";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(1582455222);
        int i = this.flags;
        boolean z4 = false;
        if (this.title != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.delete_stories != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        if (this.add_stories != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z3);
        this.flags = flag3;
        if (this.order != null) {
            z4 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z4);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.delete_stories);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serializeInt(outputSerializedData, this.add_stories);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeInt(outputSerializedData, this.order);
        }
    }
}
