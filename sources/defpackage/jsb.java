package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class jsb extends TLObject {
    public int onlines;

    @Override
    public final String getName() {
        return "chatOnlines";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.onlines = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-264117680);
        outputSerializedData.writeInt32(this.onlines);
    }
}
