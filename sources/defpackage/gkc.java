package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public class gkc extends ekc {
    public static final int constructor = 352522633;
    public TL_iv.RichText text;
    public String type;

    @Override
    public String getName() {
        return "pageListOrderedItemText";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.checkbox = TLObject.hasFlag(readInt32, 1);
        this.checked = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.num = inputSerializedData.readString(z);
        }
        this.text = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.value = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.type = inputSerializedData.readString(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(352522633);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.checkbox);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.checked);
        this.flags = flag2;
        if (this.num != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.type == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 16, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.num);
        }
        this.text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.value);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.type);
        }
    }
}
