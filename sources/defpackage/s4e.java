package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class s4e extends TLMethod {
    public c0c community;
    private int flags;
    public h4c participant;
    public boolean unban;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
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
