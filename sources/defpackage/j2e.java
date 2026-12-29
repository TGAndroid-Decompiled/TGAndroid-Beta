package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class j2e extends TLMethod {
    private int flags;
    public int id;
    public int limit;
    public String offset;
    public byte[] option;
    public g8c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        dhd dhdVar;
        if (1218005070 != i) {
            dhdVar = null;
        } else {
            dhdVar = new dhd();
        }
        return (dhd) TLObject.TLdeserialize("messages.votesList", dhdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getPollVotes";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1200736242);
        int i = this.flags;
        boolean z2 = false;
        if (this.option != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.offset != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.option);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
