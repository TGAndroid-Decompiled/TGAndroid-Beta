package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class sqd extends TLMethod {
    public boolean by_location;
    public boolean check_limit;
    private int flags;
    public boolean for_community_peer;
    public boolean for_personal;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return uad.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getAdminedPublicChannels";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-122669393);
        int flag = TLObject.setFlag(this.flags, 1, this.by_location);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.check_limit);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.for_personal);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.for_community_peer);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
    }
}
