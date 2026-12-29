package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class ikc extends TLObject {
    public static final int a = 0;
    public boolean align_center;
    public boolean align_right;
    public int colspan;
    public int flags;
    public boolean header;
    public int rowspan;
    public TL_iv.RichText text;
    public boolean valign_bottom;
    public boolean valign_middle;

    @Override
    public final String getName() {
        return "pageTableCell";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.header = TLObject.hasFlag(readInt32, 1);
        this.align_center = TLObject.hasFlag(this.flags, 8);
        this.align_right = TLObject.hasFlag(this.flags, 16);
        this.valign_middle = TLObject.hasFlag(this.flags, 32);
        this.valign_bottom = TLObject.hasFlag(this.flags, 64);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.text = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.colspan = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.rowspan = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878078826);
        int flag = TLObject.setFlag(this.flags, 1, this.header);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.align_center);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.align_right);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.valign_middle);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.valign_bottom);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.text.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.colspan);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.rowspan);
        }
    }
}
