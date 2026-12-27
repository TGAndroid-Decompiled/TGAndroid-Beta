package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;
public final class a2d extends TLMethod {
    public int add_offset;
    public int filter_id;
    private int flags;
    public long hash;
    public int limit;
    public h3c max_position;
    public h3c min_position;
    public h3c offset_position;
    public boolean offset_to_max_read;
    public TL_feed.FeedSourcesSettings settings;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1250931436) {
            if (i != -945711390) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.messages = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (tjc) TLObject.TLdeserialize("feed.FeedMessages", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.getFeed";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(-1679650959);
        int flag = TLObject.setFlag(this.flags, 8, this.offset_to_max_read);
        this.flags = flag;
        boolean z4 = false;
        if (this.settings != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 16, z);
        this.flags = flag2;
        if (this.offset_position != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z2);
        this.flags = flag3;
        if (this.max_position != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z3);
        this.flags = flag4;
        if (this.min_position != null) {
            z4 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 4, z4);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.filter_id);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.offset_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.add_offset);
        outputSerializedData.writeInt32(this.limit);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.max_position.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.min_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }
}
