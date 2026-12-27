package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_bots;
public final class cac extends x9c {
    public long bot_id;
    public TL_bots.BotMenuButton button;

    @Override
    public final String getName() {
        return "updateBotMenuButton";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.button = TL_bots.BotMenuButton.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(347625491);
        outputSerializedData.writeInt64(this.bot_id);
        this.button.serializeToStream(outputSerializedData);
    }
}
