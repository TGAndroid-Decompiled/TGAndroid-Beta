package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class mlc extends wjc {
    public urc caption_text;

    @Override
    public final String getName() {
        return "pageBlockPullquote";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.caption_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1329878739);
        this.text.serializeToStream(outputSerializedData);
        this.caption_text.serializeToStream(outputSerializedData);
    }
}
