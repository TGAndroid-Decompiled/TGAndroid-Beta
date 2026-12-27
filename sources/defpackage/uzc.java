package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uzc extends TLMethod {
    public TLRPC.InputChannel channel;
    private int flags;
    public boolean profiles_enabled;
    public boolean signatures_enabled;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.toggleSignatures";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1099781276);
        int flag = TLObject.setFlag(this.flags, 1, this.signatures_enabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.profiles_enabled);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
    }
}
