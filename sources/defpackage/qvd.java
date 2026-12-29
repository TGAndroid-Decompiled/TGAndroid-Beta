package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class qvd extends TLMethod {
    public y4c community;
    private int flags;
    public g8c participant;
    public boolean unban;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new akd((byte) 13));
    }

    @Override
    public final String getName() {
        return "communities.toggleParticipantBanned";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1721258737);
        int flag = TLObject.setFlag(this.flags, 1, this.unban);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.community.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }
}
