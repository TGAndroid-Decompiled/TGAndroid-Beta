package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class s4c extends q4c {
    public int shortcut_id;

    @Override
    public final String getName() {
        return "inputQuickReplyShortcutId";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(18418929);
        outputSerializedData.writeInt32(this.shortcut_id);
    }
}
