package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q2e extends TLMethod {
    public boolean broadcasts_only;
    public h2c community;
    public agc filter;
    public int flags;
    public int folder_id;
    public boolean groups_only;
    public int limit;
    public int max_date;
    public int min_date;
    public int offset_id;
    public p5c offset_peer;
    public int offset_rate;
    public String q;
    public boolean users_only;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return pcd.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.searchGlobal";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1629922364);
        int flag = TLObject.setFlag(this.flags, 2, this.broadcasts_only);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.groups_only);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.users_only);
        this.flags = flag3;
        if (this.community != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16, z);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.community.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.q);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.min_date);
        outputSerializedData.writeInt32(this.max_date);
        outputSerializedData.writeInt32(this.offset_rate);
        this.offset_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
