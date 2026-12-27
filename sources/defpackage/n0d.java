package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n0d extends TLMethod {
    public String about;
    private int flags;
    public boolean hidden;
    public TLRPC.InputPeer peer;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "communities.create";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1506256404);
        int flag = TLObject.setFlag(this.flags, 2, this.hidden);
        this.flags = flag;
        if (this.about != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.about);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
