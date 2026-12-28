package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mpc extends lpc {
    public int permille;

    @Override
    public final String getName() {
        return "starGiftAttributeRarity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.permille = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(910391095);
        outputSerializedData.writeInt32(this.permille);
    }
}
