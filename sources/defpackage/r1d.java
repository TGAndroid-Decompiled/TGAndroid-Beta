package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class r1d extends rvc {
    public u4d state;

    @Override
    public final String getName() {
        return "updateWalletState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.state = u4d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1791226538);
        this.state.serializeToStream(outputSerializedData);
    }
}
