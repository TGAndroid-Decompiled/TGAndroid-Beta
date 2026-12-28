package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class tad extends rad {
    public long bot_id;
    public long query_id;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.chatInviteJoinResultWebView";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.query_id = inputSerializedData.readInt64(z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1640638931);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.query_id);
        Vector.serialize(outputSerializedData, this.users);
    }
}
