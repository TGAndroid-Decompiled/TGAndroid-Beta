package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class qsc extends urc {
    public long user_id;

    @Override
    public final String getName() {
        return "textMentionName";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(27917308);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.user_id);
    }
}
