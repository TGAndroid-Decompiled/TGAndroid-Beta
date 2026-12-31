package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class qdd extends pdd {
    private int flags;
    public boolean with_wallet;

    @Override
    public final String getName() {
        return "widgetQueryTypeData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.with_wallet = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(383307531);
        int flag = TLObject.setFlag(this.flags, 1, this.with_wallet);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
