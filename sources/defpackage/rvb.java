package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rvb extends mub {
    private int flags;
    public o2c invite;
    public boolean via_chatlist;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoinByInvite";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_chatlist = TLObject.hasFlag(readInt32, 1);
        this.invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-23084712);
        int flag = TLObject.setFlag(this.flags, 1, this.via_chatlist);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.invite.serializeToStream(outputSerializedData);
    }
}
