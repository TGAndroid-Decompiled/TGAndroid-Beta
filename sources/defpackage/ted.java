package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ted extends TLObject {
    public ArrayList<qxb> connected_bots;
    public int count;
    public ArrayList<qzc> users;

    public static ted a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1730811363 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.connected_bots = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (ted) TLObject.TLdeserialize("payments.connectedStarRefBots", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.connectedStarRefBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.connected_bots = Vector.deserialize(inputSerializedData, new ncd((byte) 10), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730811363);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
