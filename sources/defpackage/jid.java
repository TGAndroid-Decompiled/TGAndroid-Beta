package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jid extends fid {
    @Override
    public final String getName() {
        return "updates.differenceTooLong";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1258196845);
        outputSerializedData.writeInt32(this.pts);
    }
}
