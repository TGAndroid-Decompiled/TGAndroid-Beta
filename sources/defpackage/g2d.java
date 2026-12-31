package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class g2d extends a2d {
    public long bot_id;
    private int flags;
    public xmb widget;

    @Override
    public final String getName() {
        return "updateBotProfileWidget";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (2082111522 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.widget = (xmb) TLObject.TLdeserialize("botProfileWidget", tLObject, inputSerializedData, readInt32, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1899234323);
        int i = this.flags;
        if (this.widget != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.bot_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.widget.serializeToStream(outputSerializedData);
        }
    }
}
