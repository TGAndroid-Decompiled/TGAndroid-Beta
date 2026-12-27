package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nac extends x9c {
    public long actor_id;
    public long channel_id;
    public int date;
    private int flags;
    public TLRPC.TL_chatInviteExported invite;
    public TLRPC.ChannelParticipant new_participant;
    public TLRPC.ChannelParticipant prev_participant;
    public int qts;
    public long user_id;
    public boolean via_chatlist;

    @Override
    public final String getName() {
        return "updateChannelParticipant";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.via_chatlist = TLObject.hasFlag(readInt32, 8);
        this.channel_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        this.actor_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.prev_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.new_participant = TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.invite = TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-1738720581);
        int flag = TLObject.setFlag(this.flags, 8, this.via_chatlist);
        this.flags = flag;
        boolean z3 = false;
        if (this.prev_participant != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.new_participant != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z2);
        this.flags = flag3;
        if (this.invite != null) {
            z3 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z3);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.actor_id);
        outputSerializedData.writeInt64(this.user_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.prev_participant.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.new_participant.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.invite.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.qts);
    }
}
