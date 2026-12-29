package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class auc extends ytc {
    public String token;

    @Override
    public final String getName() {
        return "statsGraphAsync";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.token = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1244130093);
        outputSerializedData.writeString(this.token);
    }
}
