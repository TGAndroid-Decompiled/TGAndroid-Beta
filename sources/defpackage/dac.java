package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_bots;
public final class dac extends x9c {
    public long bot_id;
    private int flags;
    public TL_bots.TL_botProfileWidget widget;

    @Override
    public final String getName() {
        return "updateBotProfileWidget";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.widget = TL_bots.TL_botProfileWidget.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
