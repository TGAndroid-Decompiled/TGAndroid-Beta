package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class r6c extends TLObject {
    public c1c document;
    public String emoji;
    public int flags;
    public String keywords;
    public q9c mask_coords;

    @Override
    public final String getName() {
        return "inputStickerSetItem";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.document = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.emoji = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-1361650766 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.mask_coords = (q9c) TLObject.TLdeserialize("maskCoords", tLObject, inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.keywords = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(853188252);
        int i = this.flags;
        if (this.keywords != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.document.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.emoji);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.mask_coords.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.keywords);
        }
    }
}
