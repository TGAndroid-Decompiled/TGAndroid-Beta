package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class j0d extends rvc {
    public int max_id;
    public ukc peer;

    @Override
    public final String getName() {
        return "updateReadStories";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.max_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-145845461);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_id);
    }
}
