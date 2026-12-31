package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class b8d extends a2d {
    public u1d session;

    @Override
    public final String getName() {
        return "updateWalletTonConnectSession";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = u1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1352896014);
        this.session.serializeToStream(outputSerializedData);
    }
}
