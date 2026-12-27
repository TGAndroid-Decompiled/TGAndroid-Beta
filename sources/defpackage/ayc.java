package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ayc extends TLMethod {
    public String about;
    public String address;
    public boolean broadcast;
    public int flags;
    public boolean for_import;
    public boolean forum;
    public TLRPC.InputGeoPoint geo_point;
    public boolean megagroup;
    public String title;
    public int ttl_period;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.createChannel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1862244601);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcast);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.megagroup);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.for_import);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.forum);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.about);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.geo_point.serializeToStream(outputSerializedData);
            outputSerializedData.writeString(this.address);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
