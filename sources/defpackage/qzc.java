package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qzc extends TLMethod {
    public boolean apply_to_invites;
    public TLRPC.InputChannel channel;
    public boolean enabled;
    private int flags;
    public TLRPC.InputUser guard_bot;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.toggleJoinRequest";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(248260120);
        int flag = TLObject.setFlag(this.flags, 2, this.apply_to_invites);
        this.flags = flag;
        if (this.guard_bot != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.guard_bot.serializeToStream(outputSerializedData);
        }
    }
}
