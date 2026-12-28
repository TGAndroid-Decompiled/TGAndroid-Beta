package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class e3d extends TLObject {
    public ArrayList<pxb> connected_bots;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "account.connectedBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.connected_bots = Vector.deserialize(inputSerializedData, new vsc((byte) 14), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(400029819);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
