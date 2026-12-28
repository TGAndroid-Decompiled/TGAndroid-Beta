package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class kfd extends jfd {
    public ArrayList<epc> auctions;
    public ArrayList<tub> chats;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new ncd((byte) 15), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
