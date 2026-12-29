package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class esb extends csb {
    public long hash;
    public ArrayList<wrb> bots = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "attachMenuBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.bots = Vector.deserialize(inputSerializedData, new xrb((byte) 1), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1011024320);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
