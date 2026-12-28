package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class opc extends lpc {
    @Override
    public final String getName() {
        return "starGiftAttributeRarityLegendary";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-822614104);
    }
}
