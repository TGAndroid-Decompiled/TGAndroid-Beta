package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class gsc extends urc {
    public urc new_text;
    public urc old_text;

    @Override
    public final String getName() {
        return "textDiff";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.old_text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1769551024);
        this.new_text.serializeToStream(outputSerializedData);
        this.old_text.serializeToStream(outputSerializedData);
    }
}
