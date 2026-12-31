package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class c5d extends a2d {
    public int date;
    public String device;
    private int flags;
    public long hash;
    public String location;
    public boolean unconfirmed;

    @Override
    public final String getName() {
        return "updateNewAuthorization";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.unconfirmed = TLObject.hasFlag(readInt32, 1);
        this.hash = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.date = inputSerializedData.readInt32(z);
            this.device = inputSerializedData.readString(z);
            this.location = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1991136273);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.date);
            outputSerializedData.writeString(this.device);
            outputSerializedData.writeString(this.location);
        }
    }
}
