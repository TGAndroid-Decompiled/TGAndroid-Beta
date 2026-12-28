package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gqb extends TLObject {
    public int day;
    public int flags;
    public int month;
    public int year;

    public static gqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1821253126 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (gqb) TLObject.TLdeserialize("birthday", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "birthday";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.day = inputSerializedData.readInt32(z);
        this.month = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.year = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1821253126);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.day);
        outputSerializedData.writeInt32(this.month);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.year);
        }
    }
}
