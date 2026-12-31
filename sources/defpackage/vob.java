package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vob extends tnb {
    public String new_rank;
    public String prev_rank;
    public long user_id;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantEditRank";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.prev_rank = inputSerializedData.readString(z);
        this.new_rank = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1476834540);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.prev_rank);
        outputSerializedData.writeString(this.new_rank);
    }
}
