package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class dxc extends rvc {
    public int shortcut_id;

    @Override
    public final String getName() {
        return "updateDeleteQuickReply";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1407644140);
        outputSerializedData.writeInt32(this.shortcut_id);
    }
}
