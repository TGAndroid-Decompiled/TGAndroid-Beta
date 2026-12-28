package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class scc extends ibc {
    public boolean stars;
    public int unclaimed_count;
    public int winners_count;

    @Override
    public final String getName() {
        return "messageActionGiveawayResults";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.stars = TLObject.hasFlag(readInt32, 1);
        this.winners_count = inputSerializedData.readInt32(z);
        this.unclaimed_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2015170219);
        int flag = TLObject.setFlag(this.flags, 1, this.stars);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.winners_count);
        outputSerializedData.writeInt32(this.unclaimed_count);
    }
}
