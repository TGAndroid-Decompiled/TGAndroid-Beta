package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class anb extends zmb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.icon = inputSerializedData.readInt64(z);
        this.description = toe.a(inputSerializedData.readString(z));
    }
}
