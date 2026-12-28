package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class qwc extends zsc {
    public cic peer;
    public kic settings;

    @Override
    public final String getName() {
        return "updatePeerSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.settings = kic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1786671974);
        this.peer.serializeToStream(outputSerializedData);
        this.settings.serializeToStream(outputSerializedData);
    }
}
