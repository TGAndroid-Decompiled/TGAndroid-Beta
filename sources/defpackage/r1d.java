package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r1d extends TLMethod {
    private int flags;
    public TLRPC.InputPeer id;
    public boolean my_stories_from;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.unblock";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1252994264);
        int flag = TLObject.setFlag(this.flags, 1, this.my_stories_from);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.id.serializeToStream(outputSerializedData);
    }
}
