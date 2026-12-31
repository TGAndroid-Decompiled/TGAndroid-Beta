package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class aed extends TLObject {
    public ArrayList<hub> connected_bots;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "account.connectedBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.connected_bots = Vector.deserialize(inputSerializedData, new ddd((byte) 6), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(400029819);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
