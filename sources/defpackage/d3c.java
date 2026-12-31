package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class d3c extends v2c {
    public ArrayList<v2c> extended_media = new ArrayList<>();
    public String payload;
    public long stars_amount;

    @Override
    public final String getName() {
        return "inputMediaPaidMedia";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.stars_amount = inputSerializedData.readInt64(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new nkb((byte) 14), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.payload = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1005571194);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.stars_amount);
        Vector.serialize(outputSerializedData, this.extended_media);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.payload);
        }
    }
}
