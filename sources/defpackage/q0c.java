package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class q0c extends TLObject {
    public int filter_id;

    @Override
    public final String getName() {
        return "inputChatlistDialogFilter";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-203367885);
        outputSerializedData.writeInt32(this.filter_id);
    }
}
