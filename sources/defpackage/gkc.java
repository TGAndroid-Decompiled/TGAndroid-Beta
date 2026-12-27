package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gkc extends fkc {
    public l2c countries_langs;
    public int hash;

    @Override
    public final String getName() {
        return "help.passportConfig";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.countries_langs = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1600596305);
        outputSerializedData.writeInt32(this.hash);
        this.countries_langs.serializeToStream(outputSerializedData);
    }
}
