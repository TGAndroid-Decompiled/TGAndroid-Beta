package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e2d extends TLMethod {
    private int flags;
    public boolean for_you;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SponsoredMessages.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "feed.getSponsoredMessages";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2018568492);
        int flag = TLObject.setFlag(this.flags, 1, this.for_you);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
