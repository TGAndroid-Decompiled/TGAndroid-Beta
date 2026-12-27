package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class boc extends TLObject {
    public ArrayList<j2c> connected_bots;
    public int count;
    public ArrayList<TLRPC.User> users;

    public static boc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1730811363 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.connected_bots = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (boc) TLObject.TLdeserialize("payments.connectedStarRefBots", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.connectedStarRefBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.connected_bots = Vector.deserialize(inputSerializedData, new fjc((byte) 20), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730811363);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
