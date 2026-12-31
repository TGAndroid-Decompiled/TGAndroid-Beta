package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class f2d extends a2d {
    public long bot_id;
    public tmb button;

    @Override
    public final String getName() {
        return "updateBotMenuButton";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.button = tmb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(347625491);
        outputSerializedData.writeInt64(this.bot_id);
        this.button.serializeToStream(outputSerializedData);
    }
}
