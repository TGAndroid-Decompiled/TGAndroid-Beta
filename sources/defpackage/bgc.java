package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class bgc extends x9c {
    public long query_id;

    @Override
    public final String getName() {
        return "updateWebViewResultSent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.query_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(361936797);
        outputSerializedData.writeInt64(this.query_id);
    }
}
