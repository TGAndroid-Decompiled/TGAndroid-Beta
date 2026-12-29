package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q3e extends TLMethod {
    public boolean approved;
    private int flags;
    public g8c peer;
    public sbc user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.hideChatJoinRequest";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2145904661);
        int flag = TLObject.setFlag(this.flags, 1, this.approved);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        this.user_id.serializeToStream(outputSerializedData);
    }
}
