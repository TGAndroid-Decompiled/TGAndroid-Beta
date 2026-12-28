package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public class khc extends hhc {
    int flags;
    public TL_iv.RichText text;

    @Override
    public final String getName() {
        return "pageListItemText";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.checkbox = TLObject.hasFlag(readInt32, 1);
        this.checked = TLObject.hasFlag(this.flags, 2);
        this.text = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(794323004);
        int flag = TLObject.setFlag(this.flags, 1, this.checkbox);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.checked);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.text.serializeToStream(outputSerializedData);
    }
}
