package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class pmc extends TLObject {
    public int cache_time;
    public ArrayList<p3c> peer_types;
    public long query_id;
    public TLRPC.BotInlineResult result;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "messages.preparedInlineMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.query_id = inputSerializedData.readInt64(z);
        this.result = TLRPC.BotInlineResult.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.peer_types = Vector.deserializeEnum(inputSerializedData, new dld((byte) 1), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-11046771);
        outputSerializedData.writeInt64(this.query_id);
        this.result.serializeToStream(outputSerializedData);
        Vector.serializeEnum(outputSerializedData, this.peer_types);
        outputSerializedData.writeInt32(this.cache_time);
        Vector.serialize(outputSerializedData, this.users);
    }
}
