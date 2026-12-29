package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class a1c extends u0c {
    public static final int constructor = 1662637586;

    @Override
    public String getName() {
        return "documentAttributeSticker";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.mask = TLObject.hasFlag(readInt32, 2);
        this.alt = inputSerializedData.readString(z);
        this.stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            if (-1361650766 != readInt322) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.mask_coords = (ldc) TLObject.TLdeserialize("maskCoords", tLObject, inputSerializedData, readInt322, z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1662637586);
        int flag = TLObject.setFlag(this.flags, 2, this.mask);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.alt);
        this.stickerset.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.mask_coords.serializeToStream(outputSerializedData);
        }
    }
}
