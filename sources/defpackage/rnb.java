package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class rnb extends TLObject {
    private int flags;
    public boolean open_now;
    public String timezone_id;
    public ArrayList<qnb> weekly_open = new ArrayList<>();

    public static rnb a(InputSerializedData inputSerializedData, int i, boolean z) {
        rnb rnbVar;
        if (-1936543592 != i) {
            rnbVar = null;
        } else {
            rnbVar = new rnb();
        }
        return (rnb) TLObject.TLdeserialize("businessWorkHours", rnbVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessWorkHours";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.open_now = TLObject.hasFlag(readInt32, 1);
        this.timezone_id = inputSerializedData.readString(z);
        this.weekly_open = Vector.deserialize(inputSerializedData, new nkb((byte) 4), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1936543592);
        int flag = TLObject.setFlag(this.flags, 1, this.open_now);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.timezone_id);
        Vector.serialize(outputSerializedData, this.weekly_open);
    }
}
