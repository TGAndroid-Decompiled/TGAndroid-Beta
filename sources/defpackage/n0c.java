package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n0c extends m0c {
    public ukc peer;

    @Override
    public final String getName() {
        return "dialogPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-445792507);
        this.peer.serializeToStream(outputSerializedData);
    }
}
