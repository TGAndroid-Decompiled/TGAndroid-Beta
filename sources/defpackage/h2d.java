package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class h2d extends a2d {
    public long bot_id;
    public String chat_data;

    @Override
    public final String getName() {
        return "updateBotProfileWidgetData";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.chat_data = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-389670232);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.chat_data);
    }
}
