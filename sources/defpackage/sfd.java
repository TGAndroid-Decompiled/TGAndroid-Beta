package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class sfd extends TLMethod {
    public byte[] block;
    public TLRPC.InputGroupCall call;
    private int flags;
    public ArrayList<Long> ids = new ArrayList<>();
    public boolean kick;
    public boolean only_left;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "phone.deleteConferenceCallParticipants";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1935276763);
        int flag = TLObject.setFlag(this.flags, 1, this.only_left);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.kick);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.ids);
        outputSerializedData.writeByteArray(this.block);
    }
}
