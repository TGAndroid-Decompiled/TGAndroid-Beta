package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class occ extends x9c {
    public String lang_code;

    @Override
    public final String getName() {
        return "updateLangPackTooLong";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.lang_code = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1180041828);
        outputSerializedData.writeString(this.lang_code);
    }
}
