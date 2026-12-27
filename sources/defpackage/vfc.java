package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_wallet;
public final class vfc extends x9c {
    public TL_wallet.WalletState state;

    @Override
    public final String getName() {
        return "updateWalletState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.state = TL_wallet.WalletState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1791226538);
        this.state.serializeToStream(outputSerializedData);
    }
}
