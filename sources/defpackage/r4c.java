package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class r4c extends q4c {
    public String shortcut;

    @Override
    public final String getName() {
        return "inputQuickReplyShortcut";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(609840449);
        outputSerializedData.writeString(this.shortcut);
    }
}
