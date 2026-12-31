package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class dkc extends wjc {
    public urc caption_text;
    public boolean collapsed;
    int flags;

    @Override
    public final String getName() {
        return "pageBlockBlockquote";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.collapsed = TLObject.hasFlag(readInt32, 1);
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.caption_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1724999435);
        int flag = TLObject.setFlag(this.flags, 1, this.collapsed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.text.serializeToStream(outputSerializedData);
        this.caption_text.serializeToStream(outputSerializedData);
    }
}
